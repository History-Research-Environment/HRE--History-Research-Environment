package hre.tmgjava;
/**********************************************************************************
 * Uses library com.linuxense.javadbf
 * Java library for reading and writing Xbase (dBase/DBF) files
 * https://github.com/albfernandez/javadbf
 * albfernandez/javadbf is licensed under the
 * GNU Lesser General Public License v3.0
 * Written by Alberto Fernï¿½ndez
 ***********************************************************************************
 * Process Exhibit table from TMG into HRE
 * *********************************************************************************
 * v0.00.0027 2022-01-20 -
 * 			  2022-01-26 - Implemented Exhibits for PERSONS (N. Tolleshaug)
 * 			  2022-01-27 - Statistics for all Exhibits  (N. Tolleshaug)
 * 			  2022-01-29 - Updating "BEST_IMAGE_RPID from T676 in T401 (N. Tolleshaug)
 * 			  2022-05-26 - Rearranged updated "BEST_IMAGE_RPID (N. Tolleshaug)
 * 			  2022-05-27 - Read I.dbf row by row (N. Tolleshaug)
 * 			  2022-06-14 - Modified counting of Exhibits (N. Tolleshaug)
 * 			  2022-08-06 - Modified return in do loop (H. Leininger)
 * 			  2022-08-08 - New processing of exhibit type (H. Leininger)
 * v0.00.0028 2023-02-15 - Implemented create new thumbs for exhibits (N. Tolleshaug)
 * 			  2023-02-19 - Implemented handle new exhibit processing (N. Tolleshaug)
 * 			  2023-02-24 - T169 implemented for setting exhibit types  (N. Tolleshaug)
 * 			  2023-03-01 - Implemented TEXT for exhibit types  (N. Tolleshaug)
 * 			  2023-03-02 - New text for exhibits like .pdf .odt  (N. Tolleshaug)
 * 		      2023-03-10 - Import Caption from I.dbf  (N. Tolleshaug)
 * v0.02.0029 2023-05-01 - Implemented v22a (N. Tolleshaug)
 * v0.03.0030 2023-08-26 - Line 610 - Exception replace IOException (N. Tolleshaug)
 * 			  2023-08-28 - Added HB0711Logging.logWrite("ERROR Creating Thumb Image) (D.Ferguson)
 * 			  2023-08-28 - Removed if (EXHCHECK) control error (D.Ferguson)
 *  		  2023-08-31 - Improved (EXHCHECK) control error (D.Ferguson)
 *  		  2023-09-05 - Attempt to handle PNG files in create thumb (N. Tolleshaug)
 *  		  2023-09-05 - Eliminated debug error line 47X in console out (N. Tolleshaug)
 *  		  2023-09-06 - Modified image exception handling (N. Tolleshaug)
 * v0.04.0032 2026-01-17 - Log all catch blocks (D Ferguson)
 * 			  2026-02-16 - First test for caption text == null
 * v0.05.0033 2026-02-24 - Update JPG thumbnail code - fix CMYK/YCCK/ICC issues (D Ferguson)
 * 			  2026-03-04 - Test for existing image file - logFile report (N. Tolleshaug)
 * v0.05.0034 2026-11-30 - Fix potential error in extracting fileType > 3 chars (D Ferguson)
 *			  2026-11-30 - Handle and count audio & video media (D Ferguson)
 *			  2026-11-16 - Fix counts of image/text media (D Ferguson)
 * 			  2026-11-23 - Handle project with no thumbnails but load if they exist (D Ferguson)
 * 			  2026-11-23 - Validate all media filepaths (D Ferguson)
 * 			  2025-11-23 - Extract and save image width, height (D Ferguson)
 * 			  2026-11-26 - Correct corrupt internal media with/without PROPERTY (D Ferguson)
 **********************************************************************************/

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

import javax.imageio.ImageIO;
import javax.sql.rowset.serial.SerialBlob;

import com.linuxense.javadbf.DBFRow;

import hre.bila.HB0711Logging;
import hre.gui.HGlobal;

/**
 * class TMGpass_Exhibits
 * @author NTo
 * @since 2022.1.20
 */
class TMGpass_Exhibits {
	HREdatabaseHandler pointHREbase;

	long proOffset = 1000000000000000L;
	long null_RPID  = 1999999999999999L;
	boolean EXHCHECK = false;

	int tmgPersonExh = 0;
	int tmgEventExh = 0;
	int tmgLocationExh = 0;
	int tmgSourceExh = 0;
	int tmgCitationExh = 0;
	int tmgReposExh = 0;
	int hreRecordsT676 = 0;
	int tmgImageExhibits = 0;
	int tmgAudioExhibits = 0;
	int tmgVideoExhibits = 0;
	int tmgTextExhibits = 0;
	int errorFilepaths = 0;
	int errorExhibits = 0;

	private static TMGtableData  tmgItable = null;

	ResultSet tableT676, tableT677;
	DBFRow tmgIrow;

	/** Meaning ofT169 BaseType/Subtype contents*****
		 BaseType: 0 PID: 1000000000000001 - Person
		 BaseType: 1 PID: 1000000000000002 - Life Form
		 BaseType: 2 PID: 1000000000000003 - Location
		 BaseType: 3 PID: 1000000000000004 - Thing
		 BaseType: 4 PID: 1000000000000005 - Digital
		 BaseType: 5 PID: 1000000000000006 - Assembly
		 BaseType: 6 PID: 1000000000000007 - Event
		 BaseType: 7 PID: 1000000000000008 - Evidence
		**********************************************
		 SubType: 1 PID: 1000000000000009 - image
		 SubType: 0 PID: 1000000000000010 - audio
		 SubType: 3 PID: 1000000000000011 - video
		 SubType: 2 PID: 1000000000000012 - text
	 ***********************************************/
	long [] baseTypePID = new long[8];
	long [] subTypePID = new long[4];
	long baseTypeExhibitRPID = null_RPID;
	long subTypeExhibitRPID = null_RPID;

	int missingNrOf_PID = 0;
	int rowsInT402 = 0;
	int eventType = 0;
	int personNr = 0;

	// Linked record to dump from Exhibit
	int exhibitLinkedRecord = 0;

	String rlType;
	int rlNum;
	int idExhibit;
	String filePath = " -- ";
	String fileType = "";
	String imageFile = "";
	String textFile = "";
	String audioFile = "";
	String videoFile = "";
	String property = "";
	String captionText;
	boolean isImageFile = false;
	boolean isInternal = false;
	byte[] textContent = null;
	byte[] imageContent = null;
	int imageWidth = 0;
	int imageHeight = 0;

	// HashMap for best image PID in T401
	HashMap<Long,Long> bestImagePersonMap;
	HashMap<Long,Long> bestImageEventMap;
	HashMap<Long,Long> bestImageLocationMap;

/**
 * Constructor 	TMGPassEvent(TMGDatabaseHREhandler pointHREbase)
 * @param pointHREbase
 */
	public TMGpass_Exhibits(HREdatabaseHandler pointHREbase) {
		this.pointHREbase = pointHREbase;
		tmgItable = TMGglobal.tmg_I_table;
		tableT676 = TMGglobal.T676;
		tableT677 = TMGglobal.T677;
		EXHCHECK = TMGglobal.EXHCHECK;
		if (EXHCHECK) System.out.println(" TMGpass_Exhibits release: " + TMGglobal.releaseDate);
		findBaseSubTypePID(4);
	}

/**
 * returnByteContent(byte[] content)
 * @param content
 * @return
 */
	private byte[] returnByteContent(byte[] content) {
		if (content.length == 64) {
		    if (content[0] == 0 && content[63] == 0) {
		    	return null;
		    }
		}
		return content;
	}

/**
 * returnStringContent(String content)
 * @param content
 * @return
 */
	private String returnStringContent(String content) {
		if (content.length() == 64) {
		   if (content.trim().length() == 0) return "";
		}
		return content;
	}

/**
 * findSubTypePID()
 * @return
 */
	private void findBaseSubTypePID(int select) {
		boolean dumpExhibitTypes = false;
		int subType, baseType;
		try {
			ResultSet researchTypeRPID = pointHREbase.requestSQLdata("T169_ENTY_TYPE_DEFN");
			researchTypeRPID.beforeFirst();
			if (dumpExhibitTypes) System.out.println("************************");
			while (researchTypeRPID.next()) {
				baseType = researchTypeRPID.getInt("BASE_TYPE");
				subType = researchTypeRPID.getInt("SUB_TYPE");
				if (subType == 0) {
					baseTypePID[baseType] = researchTypeRPID.getLong("PID");
					if (dumpExhibitTypes)
						System.out.println(" BaseType: " + baseType + " PID: " + baseTypePID[baseType]
							+ " - " + researchTypeRPID.getString("FIRST_LEVEL_DEFN_TRAN").split("\\|")[0]);
				}
			}
			researchTypeRPID.beforeFirst();
			if (dumpExhibitTypes) System.out.println("************************");
			while (researchTypeRPID.next()) {
				baseType = researchTypeRPID.getInt("BASE_TYPE");
				subType = researchTypeRPID.getInt("SUB_TYPE");
				if (baseType == select && subType != 0) {
					if (subType > 9) subType = subType - baseType*10;
					subTypePID[subType] = researchTypeRPID.getLong("PID");
					if (dumpExhibitTypes)
						System.out.println(" SubType: " + subType + " PID: " + subTypePID[subType]
								+ " - " + researchTypeRPID.getString("SECND_LEVEL_DEFN_TRAN").split("\\|")[0]);
				}
			}

		} catch (HCException | SQLException ex) {
			if (HGlobal.writeLogs)
				HB0711Logging.logWrite("ERROR: in TMGpassExhibits find baseSubTypes: " + ex.getMessage());
		}
	}

/**
 * addExhibitsToHRE(TMGHREconverter tmgHreConverter)
 * @param tmgHreConverter
 */
	public void addExhibitsToHRE(TMGHREconverter tmgHreConverter) throws HCException {
		int progress;
		int idExhibit;
		int processedRow = 0;
		int nrOftmgIRows = tmgItable.getTableRows();

		// New HashMap
		bestImagePersonMap = new HashMap<>();
		bestImageEventMap = new HashMap<>();
		bestImageLocationMap = new HashMap<>();

		if (TMGglobal.DEBUG)
			System.out.println(" tmgITable size: " + nrOftmgIRows + " rows");

		if (TMGglobal.DUMP) System.out.println("\nExhibit processing initiated");

		tmgHreConverter.setStatusProgress(0);
		for (int index_I_table = 0; index_I_table < nrOftmgIRows; index_I_table++) {
			processedRow = index_I_table + 1;

			// Read next
			tmgIrow = TMGglobal.tmg_I_table.TMGreadTableRow();

			if (tmgIrow == null) {
				if (EXHCHECK) System.out.println(" WARNING - addExhibitsToHRE - row: " + index_I_table + " no content - tmgIrow == null!");
				continue; // Nils Tolleshaug 8.8.2022
			}

			// Report progress in %
			progress = (int)Math.round(((double)processedRow / (double)nrOftmgIRows) * 100);
			tmgHreConverter.setStatusProgress(progress);

			subTypeExhibitRPID = null_RPID;

			if (TMGglobal.DEBUG)
				System.out.println(" Progress: " + index_I_table + "  %: " + progress);

			if (TMGglobal.dataSetID == tmgIrow.getInt("DSID"))	{
				rlType = tmgIrow.getString("RLTYPE").trim();
				rlNum = tmgIrow.getInt("RLNUM");
				idExhibit = tmgIrow.getInt("IDEXHIBIT");

				if (tmgIrow.getInt("ID_PERSON") != 0) {
					tmgPersonExh++;
					baseTypeExhibitRPID = baseTypePID[0];		// should be PID=1
					if (!bestImagePersonMap.containsKey(tmgIrow.getInt("ID_PERSON") + proOffset))
						bestImagePersonMap.put(tmgIrow.getInt("ID_PERSON") + proOffset, idExhibit + proOffset);
					if (tmgIrow.getBoolean("PRIMARY"))
						bestImagePersonMap.put(tmgIrow.getInt("ID_PERSON") + proOffset, idExhibit + proOffset);

				} else if (tmgIrow.getInt("ID_EVENT") != 0) {
					tmgEventExh++;
					baseTypeExhibitRPID = baseTypePID[6];		// should be PID=7
					bestImageEventMap.put(tmgIrow.getInt("ID_EVENT") + proOffset, idExhibit + proOffset);

				} else if (tmgIrow.getInt("ID_PLACE") != 0) {
					tmgLocationExh++;
					baseTypeExhibitRPID = baseTypePID[2];		// should be PID=3
					bestImageLocationMap.put(tmgIrow.getInt("ID_PLACE") + proOffset, idExhibit + proOffset);
					//System.out.println(" Location: " + tmgIrow.getInt("ID_PLACE") + "/" + idExhibit);

				} else if (tmgIrow.getInt("ID_SOURCE") != 0) {
					tmgSourceExh++;
					baseTypeExhibitRPID = null_RPID;		// should be PID=8

				} else if (tmgIrow.getInt("ID_CIT") != 0) {
					tmgCitationExh++;
					baseTypeExhibitRPID = null_RPID;		// should be PID=8

				} else if (tmgIrow.getInt("ID_REPOS") != 0) {
					tmgReposExh++;
					baseTypeExhibitRPID= null_RPID;		// should be PID=8

				} else System.out.println(" Not found Exhibit RLTYPE's : " + index_I_table + " / "
						+ rlType + " / " + rlNum);

				if (exhibitLinkedRecord > 0)
					if (rlNum == exhibitLinkedRecord)
						dumpExhibitRecordFromTMG(tmgIrow);

				idExhibit = tmgIrow.getInt("IDEXHIBIT");
				long ownerRPID = idExhibit + proOffset;

				// Adding to T676 and T677
				addToT676_DIGT(index_I_table, idExhibit, tableT676);
				addToT677_DIGT_NAME(index_I_table, ownerRPID, idExhibit, tableT677);

				// Count processed records
				hreRecordsT676++;

			} else if (TMGglobal.DEBUG) System.out.println(" Dataset DSID in ...I.dbf "
					+ " DSID: " + tmgIrow.getInt("DSID") + " not processed!");
		}

		// Print statistics at console
		if (EXHCHECK) {
			System.out.println("\n Statistics TMG Exhibits for: "
					+ TMGHREconverter.tmgProjectName + "_I.dbf:");
			System.out.println(" Person   PID's: " + tmgPersonExh);
			System.out.println(" Events   PID's: " + tmgEventExh);
			System.out.println(" Places   PID's: " + tmgLocationExh);
			System.out.println(" Sources  PID's: " + tmgSourceExh);
			System.out.println(" Citation PID's: " + tmgCitationExh);
			System.out.println(" Reposit  PID's: " + tmgReposExh);
			System.out.println(" T676 PID's nr: " + hreRecordsT676);
			System.out.println(" ImageEx   PID's: " + tmgImageExhibits);
			System.out.println(" AudioEx   PID's: " + tmgAudioExhibits);
			System.out.println(" VideoEx   PID's: " + tmgVideoExhibits);
			System.out.println(" TextEx   PID's: " + tmgTextExhibits);
			System.out.println(" *** Filepath err's: " + errorFilepaths);
			System.out.println(" *** Exhibit err's: " + errorExhibits);
			System.out.println(" Other dataset PID's: " + missingNrOf_PID);
		}

		// Statistics for converter Window
		tmgHreConverter.setStatusMessage(" - Person # exhibits: " + tmgPersonExh);
		tmgHreConverter.setStatusMessage(" - Events # exhibits: " + tmgEventExh);
		tmgHreConverter.setStatusMessage(" - Places # exhibits: " + tmgLocationExh);
		tmgHreConverter.setStatusMessage(" - Source # exhibits: " + tmgSourceExh);
		tmgHreConverter.setStatusMessage(" - Citation # exhibits: " + tmgCitationExh);
		tmgHreConverter.setStatusMessage(" - Repository # exhibits: " + tmgReposExh);
		tmgHreConverter.setStatusMessage(" - Total # Image exhibits: " + tmgImageExhibits);
		tmgHreConverter.setStatusMessage(" - Total # Audio exhibits: " + tmgAudioExhibits);
		tmgHreConverter.setStatusMessage(" - Total # Video exhibits: " + tmgVideoExhibits);
		tmgHreConverter.setStatusMessage(" - Total # Text exhibits: " + tmgTextExhibits);
		tmgHreConverter.setStatusMessage(" - Total # Exhibits processed: " + hreRecordsT676);
		tmgHreConverter.setStatusMessage(" *** Total # Error filepaths: " + errorFilepaths);
		tmgHreConverter.setStatusMessage(" *** Total # Error exhibits: " + errorExhibits);

		if (TMGglobal.DEBUG)
			System.out.println(" Exhibit processing ended!\n");

		if (tmgItable != null) {
			tmgItable.closeTMGtable();
			tmgItable = null;
		}
	} // end EXHIBIT


/**
 * addToT676_DIGT(int rowIdbfTable, int idExhibit, ResultSet hreTable)
 * @param rowIdbfTable
 * @param idExhibit
 * @param hreTable
 * @throws HCException
 */
	private void addToT676_DIGT(int rowIdbfTable, int idExhibit, ResultSet hreTable) throws HCException {
		// INITIALIZE
		isImageFile = false;
		isInternal = false;
		textContent = null;
		imageContent = null;
		imageWidth = 0;
		imageHeight = 0;
		filePath = "";
		fileType = "";
		imageFile = "";
		textFile = "";
		audioFile = "";
		videoFile = "";
		property = "";
		byte[] testArray = null;

		// EXTERNAL FILE PROCESSING
		// We nned to know if this media item is image, text, audio or video.
		// The only way to find out is to check the TMG xFILENAME fields for content.
		// Note that only ONE of the first 4 fields should contain data (for External files) and
		// Audio and Video files can ONLY be external.
		// PROPERTY should contain original filepath of an internal file.
		imageFile = tmgIrow.getString("IFILENAME").trim();
		textFile = tmgIrow.getString("TFILENAME").trim();
		audioFile = tmgIrow.getString("AFILENAME").trim();
		videoFile = tmgIrow.getString("VFILENAME").trim();
		property = tmgIrow.getString("PROPERTY").trim();

		if (imageFile.length() > 0) {
			isImageFile = true;
			filePath = imageFile;
			tmgImageExhibits++;
			subTypeExhibitRPID = subTypePID[1];		// is PID=9 for Image
			// Get tumbnail (might be null) and create a 'clean' version
			// Note we assume this thumb correctly represents the file version
			testArray = returnByteContent(tmgIrow.getBytes("THUMB"));
			if (testArray != null)
				imageContent = createNewThumb(idExhibit, testArray);
			if (imageContent != null)
				getImageSize(imageContent);
		}
		if (textFile.length() > 0) {
			filePath = textFile;
			tmgTextExhibits++;
			subTypeExhibitRPID = subTypePID[2];		// is PID=12 for Text
		}
		if (audioFile.length() > 0) {
			filePath = audioFile;
			tmgAudioExhibits++;
			subTypeExhibitRPID = subTypePID[0];		// PID=10 for audio
		}
		if (videoFile.length() > 0) {
			filePath = videoFile;
			tmgVideoExhibits++;
			subTypeExhibitRPID = subTypePID[3];		// PID=11 for video
		}
		// still have no filePath (so is Internal); try PROPERTY value; will start with "External="
		if (filePath.length() == 0) {
			isInternal = true;
			filePath = property;
			if (filePath.length() > 9) {
				filePath = filePath.substring(9); // strip off 'External='
			}
		}
		// Setup fileType
		if (filePath.length() > 5) fileType = filePath.substring(filePath.lastIndexOf('.') + 1); // get fileExtn regardless of length
		else fileType = "xxx";

		// VALIDATE FILEPATH
		// Check if the filePath points to a valid file and that image files are not corrupt
		if (filePath.length() > 0) {
			File extFile = new File(filePath);
			// Check file exists
			if (!extFile.exists() || !extFile.isFile()) {
				errorFilepaths++;
				if (HGlobal.writeLogs)
					HB0711Logging.logWrite("ERROR: no media file exists at " + filePath);
			}
			// If this is a good Image filepath, try to read and check file isn't corrupt
			// but don't replace existing thumbnail from TMG
			else if (isImageFile)
				testImageFile(extFile);
		}

		// INTERNAL media processing (store thumbnails for TMG INTERNAL image media)
		// As internal text has no filename, only process where filePath is still blank
		if (isInternal) {
			// Get internal Text data (if any). Has to be > 5 chars to be valid
			textContent = returnByteContent(tmgIrow.getString("TEXT").getBytes());
			if (textContent != null && textContent.length > 5) {
				tmgTextExhibits++;
				subTypeExhibitRPID = subTypePID[2];		// is PID=12 for Text
			}
			// Not text so must be image - Get internal Image thumbnail and 'clean' it
			else {
				tmgImageExhibits++;
				subTypeExhibitRPID = subTypePID[1];		// is PID=9 for Image
				// try and build from thumbaail - if empty, use the Image.content
				testArray = returnByteContent(tmgIrow.getBytes("THUMB"));
				if (testArray == null)
					testArray = returnByteContent(tmgIrow.getBytes("IMAGE"));
				if (testArray != null)
					imageContent = createNewThumb(idExhibit, testArray);
				if (imageContent != null)
					getImageSize(imageContent);
			}
		}

		// Check Caption text size and truncate at 150
		captionText = returnStringContent(tmgIrow.getString("CAPTION"));
		if (captionText != null)
			if (captionText.length() > 150)	captionText = captionText.substring(0,150);

	// Now populate the T676 record and write it out
		try {
		// moves cursor to the insert row
			hreTable.moveToInsertRow();
		// Update new row in H2 database
			hreTable.updateLong("PID", proOffset + idExhibit);		// value from parameter
			hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
			hreTable.updateBoolean("HAS_CITATIONS", false);
			hreTable.updateLong("VISIBLE_ID", tmgIrow.getInt("IDREF"));
			hreTable.updateLong("OWNER_RPID", tmgIrow.getInt("RLNUM") + proOffset);
			hreTable.updateLong("ENTITY_TYPE_RPID", baseTypeExhibitRPID);	// value already found
			hreTable.updateLong("SUB_TYPE_RPID", subTypeExhibitRPID);		// value already found
			hreTable.updateString("SURETY", "3");
			hreTable.updateLong("BEST_NAME_RPID", null_RPID);

		// Initially we set IS_INTERNAL/BINARY=false and BIN/CHAR_CONTENT=0
		// But if media was Internal in TMG we need to store it internally in HRE as well
			hreTable.updateBoolean("IS_INTERNAL", false);
			hreTable.updateBoolean("IS_BINARY", false);
			hreTable.updateBlob("BIN_CONTENT", new SerialBlob(new byte[0]));
			hreTable.updateObject("CHAR_CONTENT", new byte[0]);
			// If media was Internal in TMG we need to store it in HRE
			if (fileType.equals("xxx")) 		// this implies internal media (which cannot be audio or video)
				hreTable.updateBoolean("IS_INTERNAL", true);
			// Now store all the Binary or Char content
			if (imageContent != null) {
				hreTable.updateBoolean("IS_INTERNAL", true);
				hreTable.updateBoolean("IS_BINARY", true);
				hreTable.updateBlob("BIN_CONTENT", new SerialBlob(imageContent));
			}  else hreTable.updateBlob("BIN_CONTENT", new SerialBlob(new byte[0]));
			if (textContent != null)
				hreTable.updateObject("CHAR_CONTENT", textContent);
			else hreTable.updateObject("CHAR_CONTENT", new byte[0]);

		// Set file info as found above
			hreTable.updateString("FILE_PATH", filePath);
			hreTable.updateString("FILE_EXTN", fileType);
		// Set encoding info, best guess
			if (subTypeExhibitRPID == subTypePID[0])  // this was Audio
				hreTable.updateString("AUDIO_ENCODING", fileType);
			else hreTable.updateString("AUDIO_ENCODING", "");
			if (subTypeExhibitRPID == subTypePID[3])  // this was Video
				hreTable.updateString("VIDEO_ENCODING", fileType);
			else hreTable.updateString("VIDEO_ENCODING", "");
			if (fileType.equals("txt")) hreTable.updateString("TEXT_ENCODING","Plain-txt");
			else hreTable.updateString("TEXT_ENCODING","");

			hreTable.updateInt("IMAGE_WIDTH", imageWidth);
			hreTable.updateInt("IMAGE_HEIGHT", imageHeight);

		// Insert row
			hreTable.insertRow();
		} catch (SQLException sqle) {
			if (HGlobal.writeLogs)
				HB0711Logging.logWrite("ERROR: in TMGpassExhibits adding to T676: " + sqle.getMessage());
			throw new HCException("TMGpass_Exhibits - addToT676_DIGT - error: " + sqle.getMessage());
		}
	}

/**
 * addToT677_DIGT_NAME(int rowIdbfTable, ResultSet hreTable)
 * @param rowIdbfTable
 * @param hreTable
 * @throws HCException
 */
	private void addToT677_DIGT_NAME(int rowIdbfTable, long ownerRPID, int idExhibit, ResultSet hreTable) throws HCException {

		String reference = tmgIrow.getString("REFERENCE");
	// reference too long:
		if (reference.length() > 30) {
			if (TMGglobal.DEBUG) System.out.println(" Long T677_DIGT_NAME - REFERENCE - Length: "
					+ reference.length() + "/30");
			reference = reference.substring(0,30);
		}
	// no caption in TMG
		if (captionText == null) captionText = "";

		String description = tmgIrow.getString("XNAME");
		try {
		// moves cursor to the insert row
			hreTable.moveToInsertRow();
		// Update new row in H2 database
			hreTable.updateLong("PID", proOffset + idExhibit);
			hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
			hreTable.updateBoolean("HAS_CITATIONS", false);
			hreTable.updateLong("OWNER_RPID", ownerRPID);
			hreTable.updateLong("START_HDATE_RPID", null_RPID);
			hreTable.updateLong("END_HDATE_RPID", null_RPID);
			hreTable.updateLong("THEME_RPID", null_RPID);
			hreTable.updateLong("MEMO_RPID", null_RPID);
			hreTable.updateString("SURETY", "3");
			hreTable.updateString("LANG_CODE", "");
			hreTable.updateString("REFERENCE", reference);
			hreTable.updateString("DESCRIPTION", description); // Temp - substituted by DESCRIP_RPID
			hreTable.updateString("CAPTION", captionText); // Temp - substituted by CAPTION_RPID
			hreTable.updateLong("DESCRIP_RPID", null_RPID);
			hreTable.updateLong("CAPTION_RPID", null_RPID);
		//Insert row
			hreTable.insertRow();
		} catch (SQLException sqle) {
			if (HGlobal.writeLogs)
				HB0711Logging.logWrite("ERROR: in TMGpassExhibits adding to T677: " + sqle.getMessage());
			throw new HCException("TMGpass_Exhibits - addToT677_DIGT_NAME - error: " + sqle.getMessage());
		}
	}

/**
 * bestImageProcessing() - called from TMGHREconverter
 * @throws HCException
 */
	public void bestImageProcessing() throws HCException {
		String tableName;
	// Update BRST_IMAGEP_ID in T401.452 and 551
		tableName = "T401_PERS";
		ResultSet personTable401 = pointHREbase.requestSQLdata(tableName);
		if (bestImagePersonMap.size() > 0 ) updateBestImageRPID(personTable401, bestImagePersonMap);
		tableName = "T450_EVNT";
		ResultSet eventTable452 = pointHREbase.requestSQLdata(tableName);
		if (bestImageEventMap.size() > 0 ) updateBestImageRPID(eventTable452,bestImageEventMap);
		tableName = "T551_LOCN";
		ResultSet locationTable551 = pointHREbase.requestSQLdata(tableName);
		if (bestImageLocationMap.size() > 0 ) updateBestImageRPID(locationTable551,bestImageLocationMap);
	}

/**
 * updateBestImageRPID(ResultSet personTable401)
 * @param personTable401
 * @throws HCException
 */
	private void updateBestImageRPID(ResultSet hreTable,
								     HashMap<Long,Long> bestImageMap)
								    		 throws HCException {
		try {
			hreTable.beforeFirst();
			while (hreTable.next()) {
				long tablePID = hreTable.getLong("PID");
				if (bestImageMap.containsKey(tablePID)) {
					if (TMGglobal.DEBUG)
						System.out.println(" Found PID registered: " + tablePID);
					hreTable.updateLong("BEST_IMAGE_RPID", bestImageMap.get(tablePID));
					hreTable.updateRow();
				}
			}
			hreTable.close();
		} catch (SQLException sqle) {
			if (HGlobal.writeLogs)
				HB0711Logging.logWrite("ERROR: in TMGpassExhibits updating bestImage: " + sqle.getMessage());
			throw new HCException("updateBestImageRPID - error:" + sqle.getMessage() + "\n");
		}
	}

	/*  THUMBNAIL VALIDATION METHODS see following routines
		Following simple code was replaced to avoid problems with CMYK/YCCK/ICC issues.

	BufferedImage thumbnail = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
	Graphics2D g = thumbnail.createGraphics();
	g.drawImage(originalImage, 0, 0, WIDTH, HEIGHT, null);
	g.dispose();

	*** OR we could use a bit more sophisticated bilinear interpolation (little bit slower):
	g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
	g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	*** OR even bicubic interpolation (little bit slower):
	g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
 */

/**
 * testImageFile(File extFile) - test an external file for validity
 * @param extFile
 */
	private void testImageFile(File extFile) {
	    try {
	     // Read original
	        BufferedImage src = ImageIO.read(extFile);
	     // Normalize to RGB to avoid CMYK/YCCK/ICC issues
	        BufferedImage originalImage = new BufferedImage(
	                src.getWidth(),
	                src.getHeight(),
	                BufferedImage.TYPE_INT_RGB
	        );
	        Graphics2D g0 = originalImage.createGraphics();
	        g0.drawImage(src, 0, 0, null);
	        g0.dispose();
	     // Create test thumbnail
	        BufferedImage thumbnail = new BufferedImage(src.getWidth(),  src.getHeight(), BufferedImage.TYPE_INT_RGB);
	        Graphics2D g = thumbnail.createGraphics();
	        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        g.drawImage(originalImage, 0, 0, src.getWidth(),  src.getHeight(), null);
	        g.dispose();
	    } catch (Exception all) {
	        errorExhibits++;
	        if (HGlobal.writeLogs) {
	            HB0711Logging.logWrite("ERROR: in TMGpassExhibits corrupt image file "
	                      + extFile + " " + all.getMessage());
	        }
	    }
	}

/**
 * createNewThumb(String filePath)
 * @param filePath
 * @return byte[] image
 */
	private byte[] createNewThumb(int idExhibit, byte[] imageBytes) {
	    try {
	        // Read image from supplied byte array (existing thumb)
	        BufferedImage src;
	        try (ByteArrayInputStream input = new ByteArrayInputStream(imageBytes)) {
	            src = ImageIO.read(input);
	        }
	        if (src == null) throw new IOException("SRC is null, unable to decode image data");
	        // Normalise to standard RGB
	        BufferedImage rgbImage = new BufferedImage(
	                src.getWidth(), src.getHeight(),
	                BufferedImage.TYPE_INT_RGB);
	        Graphics2D g0 = rgbImage.createGraphics();
	        g0.drawImage(src, 0, 0, null);
	        g0.dispose();
	        // Create new thumbnail
	        BufferedImage thumbnail = new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_RGB);
	        Graphics2D g = thumbnail.createGraphics();
	        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        g.drawImage(rgbImage, 0, 0, src.getWidth(), src.getHeight(), null);
	        g.dispose();
	        ByteArrayOutputStream byteOutStream = new ByteArrayOutputStream();
	        ImageIO.write(thumbnail, "jpg", byteOutStream);
	        return byteOutStream.toByteArray();
	    } catch (Exception all) {
	        errorExhibits++;
	        if (HGlobal.writeLogs)
	            HB0711Logging.logWrite("ERROR: in TMGpassExhibits creating thumbnail for exhibitID=" + idExhibit + "  "+ all.getMessage());
	        return null;
	    }
	}

/**
 * getImageSize(byte[] imageBytes) - calculates image width, height
 * @param imageBytes
 */
	private void getImageSize(byte[] imageBytes) {
		try (ByteArrayInputStream bis = new ByteArrayInputStream(imageBytes))
		  {
			BufferedImage image = ImageIO.read(bis);
			if (image != null) {
				imageWidth = image.getWidth();
				imageHeight = image.getHeight();
			}
		} catch (Exception e) {
	        if (HGlobal.writeLogs)
	            HB0711Logging.logWrite("ERROR: in TMGpassExhibits image sizing " +  e.getMessage());
		}
	}

/**
 * dumpExhibitRecordFromTMG(DBFRow tmgIrow)
 * @param personNr
 */
	private void dumpExhibitRecordFromTMG(DBFRow tmgIrow) {
		System.out.println(" IDEXHIBIT: " + tmgIrow.getInt("IDEXHIBIT"));
		System.out.println(" RLNUM: " + tmgIrow.getInt("RLNUM"));
		System.out.println(" XNAME: " + tmgIrow.getString("XNAME"));
		System.out.println(" DESCRIPT: " + tmgIrow.getString("DESCRIPT").trim());
		System.out.println(" PRIMARY: " + tmgIrow.getBoolean("PRIMARY"));
		System.out.println(" IFILENAME: " + tmgIrow.getString("IFILENAME"));
		System.out.println(" PROPERTY: " + tmgIrow.getString("PROPERTY"));
		String textString = tmgIrow.getString("TEXT");
		System.out.println(" TEXTEXHIBIT: \n" + textString);
		System.out.println();
	}

} // ********* End class
