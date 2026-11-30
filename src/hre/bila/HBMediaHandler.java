package hre.bila;

/**************************************************************************************
 * Class HBMediaHandler extends BusinessLayer
 * Processes data for Media in User GUI
 * Receives requests from User GUI over Business Layer API
 * Sends requests over Database Layer API
 * **************************************************************************************
 * v0.01.0027 2022-03-25 - Processing thumb imaged for exhibit table (N. Tolleshaug)
 * 			  2022-03-28 - Corrected minor error - rest image table (N. Tolleshaug)
 *            2022-08-02 - Implemented HG0508ManageLocation + HG0506ManagePerson
 *            2022-08-02 - Select person, event and location images form T676
 * v0.01.0028 2023-02-22 - All exhibit image processing now in HBMediaHandler (N. Tolleshaug)
 * 			  2023-02-24 - T169 implemented for exhibit types in HBMediaHandler (N. Tolleshaug)
 * 			  2023-03-02 - exhibit text presented as String (N. Tolleshaug)
 * 			  2023-03-03 - exhibit text length > 100 truncated to length = 100 (N. Tolleshaug)
 * 			  2023-03-10 - Add Caption handling into media images (N. Tolleshaug)
 * v0.05.0033 2026-06-23 - Fix to handle ownerTablePID == null_RPID (N. Tolleshaug)
 * v0.05.0034 2026-07-03 - Removed method selectDataBase(String dBversion) (N. Tolleshaug)
 * 			  2026-07-18 - Fix 33.78 - getAall exhibits error (N. Tolleshaug)
 * 			  2026-11-22 - Handle load of media from files when no thumbnail exists (D Ferguson)
 * 			  2026-11-22 - Handle read of corrupt/missing external Image files (D Ferguson)
 * 			  2026-11-22 - If file corrupt/missing replace Caption with filePath (D Ferguson)
 * 			  2026-11-22 - Add List of Captions for text/audio/video (D Ferguson)
 * 			  2026-11-23 - NLS error msgs to HGlobal (D Ferguson)
 * ******************************************************************************************
 * Note content from T169 controlling exhibits
 * ******************************************************************************************
	 BaseType: 0 PID: 1000000000000001 - Person
	 BaseType: 1 PID: 1000000000000002 - Life Form
	 BaseType: 2 PID: 1000000000000003 - Location
	 BaseType: 3 PID: 1000000000000004 - Thing
	 BaseType: 4 PID: 1000000000000005 - Digital
	 BaseType: 5 PID: 1000000000000006 - Assembly
	 BaseType: 6 PID: 1000000000000007 - Event
	 BaseType: 7 PID: 1000000000000008 - Evidence
	***************************************************************************************
	 SubType: 1 PID: 1000000000000009 - image
	 SubType: 0 PID: 1000000000000010 - audio
	 SubType: 3 PID: 1000000000000011 - video
	 SubType: 2 PID: 1000000000000012 - text
 ****************************************************************************************/

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import hre.gui.HGlobal;
import hre.nls.HGlobalMsgs;

/**
 * class HBMediaHandler
 * @author Nils Tolleshaug
 * @version v0.05.0034
 * @since 2022-03-25
 */
public class HBMediaHandler extends HBBusinessLayer {
	String dBbuild = HGlobal.databaseVersion;
	long proOffset = 1000000000000000L;
	long null_RPID  = 1999999999999999L;

	ArrayList<String> listOfTexts;
	ArrayList<ImageIcon> listOfImages;
	ArrayList<String> listOfAudios;
	ArrayList<String> listOfVideos;
	ArrayList<String> listOfImageCaptions;
	ArrayList<String> listOfTextCaptions;
	ArrayList<String> listOfAudioCaptions;
	ArrayList<String> listOfVideoCaptions;
    boolean badMedia = false;
    String itemCaption;
    String[] corruptImage = {HGlobalMsgs.Text_120, HGlobalMsgs.Text_121};			// Corrupt  Image
    String[] fileNotFound = {HGlobalMsgs.Text_121, HGlobalMsgs.Text_122, HGlobalMsgs.Text_123};		// Image  not  found
    String[] unknownError = {HGlobalMsgs.Text_124, HGlobalMsgs.Text_125};			// Unknown  Error

	ImageIcon image;
	ImageIcon newImage;

	long [] baseTypePID = new long[8];
	long [] subTypePID = new long[4];
	long baseTypeExhibitRPID = null_RPID;
	long subTypeExhibitRPID = null_RPID;
	long charCount, binaryCount;
	String filePath;
	String textContent;

/**
 * HBMediaManager constructor
 */
	public HBMediaHandler(HBProjectOpenData pointOpenProject) {
		super();
		if (HGlobal.DEBUG)
			System.out.println("Media Handler initiated!!");
	}

/**
 * findSubTypePID()
 * @return
 * @throws HBException
 */
	private void findBaseSubTypePID(int select, int dataBaseIndex) throws HBException {
		boolean dump = false;
		int subType, baseType;
		String selectSQL = setSelectSQL("*", entityTypeDefinition, "");

	// Find the slected project database index
		try {
			ResultSet researchTypeRPID = requestTableData(selectSQL, dataBaseIndex);
			researchTypeRPID.beforeFirst();
			if (dump)
				System.out.println("************************");

			while (researchTypeRPID.next()) {
				baseType = researchTypeRPID.getInt("BASE_TYPE");
				subType = researchTypeRPID.getInt("SUB_TYPE");
				if (subType == 0) {
					baseTypePID[baseType] = researchTypeRPID.getLong("PID");
					if (dump) {
						System.out.println(" BaseType: " + baseType + " PID: " + baseTypePID[baseType]
								+ " - " + researchTypeRPID.getString("FIRST_LEVEL_DEFN_TRAN").split("\\|")[0]);
					}
				}
			}
			researchTypeRPID.beforeFirst();
			if (dump)
				System.out.println("************************");

			while (researchTypeRPID.next()) {
				baseType = researchTypeRPID.getInt("BASE_TYPE");
				subType = researchTypeRPID.getInt("SUB_TYPE");
				if (baseType == select && subType != 0) {
					if (subType > 9)
						subType = subType - baseType*10;
					subTypePID[subType] = researchTypeRPID.getLong("PID");
					if (dump)
						System.out.println(" SubType: " + subType + " PID: " + subTypePID[subType]
									+ " - " + researchTypeRPID.getString("SECND_LEVEL_DEFN_TRAN").split("\\|")[0]);
				}
			}

		} catch (SQLException sqle) {
			System.out.println(" HBMediaHandler - findBaseSubTypePID " + sqle.getMessage());
			sqle.printStackTrace();
		}
	}

/**
 * getAllExhibitImage(long ownerTablePID, int imageType, int dataBaseIndex)
 * @param ownerTablePID
 * @param imageType  1 for person, 2 for event, 3 for location
 * @param dataBaseIndex
 * @return
 * @throws HBException
 *
 */
	protected int getAllExhibitImage(long ownerTablePID, int imageType, int dataBaseIndex) throws HBException {
		long exhibitT676PID = proOffset, bestImagePID = null_RPID;
		ResultSet allExhibitsSelected, ownerSelected;
		String allImageSQLString, bestImageOwnerSQLString, ownerTable = null;

	// Set up T169 media parameters
		findBaseSubTypePID(4, dataBaseIndex);

		listOfImages = new ArrayList<>();
		listOfImageCaptions = new ArrayList<>();
		listOfTexts = new ArrayList<>();
		listOfTextCaptions = new ArrayList<>();
		listOfAudios = new ArrayList<>();
		listOfAudioCaptions = new ArrayList<>();
		listOfVideos = new ArrayList<>();
		listOfVideoCaptions = new ArrayList<>();
		allImageSQLString = setSelectSQL("*", digtalExhibitTable, "OWNER_RPID = " + ownerTablePID
											+ " AND ENTITY_TYPE_RPID = " + baseTypePID[imageType]);

		if (imageType == 0) {
			ownerTable = personTable;
		} else if (imageType == 6) {
			ownerTable = eventTable;
		} else if (imageType == 2) {
			ownerTable = locationTable;
		} else {
			System.out.println(" getAllExhibitImage - Unknown image type: " + imageType);
		}

		try {
			if (ownerTablePID != null_RPID) {
				bestImageOwnerSQLString = setSelectSQL("*", ownerTable, "PID = " + ownerTablePID);
				ownerSelected = requestTableData(bestImageOwnerSQLString, dataBaseIndex);
				if (isResultSetEmpty(ownerSelected)) return 1; // Mod 18.7.20126 Fix 33.78
				ownerSelected.first();
				if (HGlobal.DEBUG) System.out.println(" getAllExhibitImage - Image type: " + imageType + "  PID = " + ownerTablePID);
				bestImagePID = ownerSelected.getLong("BEST_IMAGE_RPID");
			}

			allExhibitsSelected = requestTableData(allImageSQLString, dataBaseIndex);

		// Test if the selected imageType has images in T676_DIGT
			allExhibitsSelected.last();
			if (allExhibitsSelected.getRow() == 0) {
				image = null;
				return 1;
			}
			if (HGlobal.DEBUG)
				System.out.println(" Number of images for person: " + allExhibitsSelected.getRow());

	// Extract all images for person / event / location
			allExhibitsSelected.beforeFirst();
			image = null;
			while (allExhibitsSelected.next()) {
				exhibitT676PID = allExhibitsSelected.getLong("PID");
				long exhibitType = allExhibitsSelected.getLong("SUB_TYPE_RPID");
				filePath = allExhibitsSelected.getString("FILE_PATH");
				if (HGlobal.DEBUG)
					System.out.println(" Image PID: " + exhibitT676PID + " Ent sub type: " + exhibitType);
				// IMAGE handling
				if (exhibitType == subTypePID[1]) {			// Images
					badMedia = false;
					if (HGlobal.DEBUG)
						System.out.println(" Image PID: " + exhibitT676PID);

					// If BIN_CONTENT size < 5 and FILE_PATH not null, then read from File
						Blob binBlob = allExhibitsSelected.getBlob("BIN_CONTENT");
						binaryCount = 0;
						if (binBlob != null) binaryCount = binBlob.length(); // Returns size in bytes
						if (binaryCount < 5 && filePath.length() > 0)    // read from file
							try {
								badMedia = false;
								newImage = null;
								File imageFile = new File(filePath);
								// Check file exists first as a corrupt image throws same Exception as missing file
								if (!imageFile.exists() || !imageFile.isFile()) {
									badMedia = true;
									if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR no file exists at " + filePath);
									newImage = createMediaErrorDisplay(fileNotFound);
								} else {
									BufferedImage src = ImageIO.read(imageFile);
									newImage = new ImageIcon(src);
								}
							} catch (javax.imageio.IIOException e) {
								badMedia = true;
								if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR corrupt image at " + filePath + " " + e.getMessage());
								newImage = createMediaErrorDisplay(corruptImage);
							} catch (Exception e) {
								badMedia = true;
								if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR (unknown) reading " + filePath + " " + e.getMessage());
								newImage = createMediaErrorDisplay(unknownError);
							}
						else
							newImage = getImageFromBlob(binBlob);

					String selectSQL = setSelectSQL("CAPTION", digtalNameTable, "OWNER_RPID = " + exhibitT676PID);
					ResultSet nameExhibitsSelected = requestTableData(selectSQL, dataBaseIndex);
					nameExhibitsSelected.first();
					if (badMedia) itemCaption = filePath;
					else itemCaption = nameExhibitsSelected.getString("CAPTION");
					if (exhibitT676PID == bestImagePID) {
						image = newImage;
					}
					if (newImage != null) {
						listOfImages.add(newImage);
						listOfImageCaptions.add(itemCaption);
					}
					else {
						if (imageType == 0) {
							listOfImages.add(new ImageIcon(getClass().getResource("/hre/images/missing-person-100.png")));
						} else if (imageType == 6) {
							listOfImages.add(new ImageIcon(getClass().getResource("/hre/images/missing-event-100.png")));
						} else if (imageType == 2) {
							listOfImages.add(new ImageIcon(getClass().getResource("/hre/images/missing-locn-100.png")));
						} else {
							if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR Unknown image type: " + imageType + " at " + filePath);
						}
					}
				}

				// TEXT handling
				if (exhibitType == subTypePID[2]) {		// Text media
					if (HGlobal.DEBUG)
						System.out.println(" Text Exhibit: "+  exhibitT676PID + " File: "
								+ allExhibitsSelected.getString("FILE_PATH"));

					// If CHAR_CONTENT size is 0 and FILE_PATH not empty, then try to read data from File
					Clob textClob = allExhibitsSelected.getClob("CHAR_CONTENT");
					charCount = 0;
					badMedia = false;
					if (textClob != null) charCount = textClob.length(); // Returns size in characters

					if (charCount == 0 && filePath.length() > 0)	// no Internal text but there is a file (maybe)
						try {
							textContent = Files.readString(Path.of(filePath));  // get external file content
						} catch (IOException e) {	// file not found
							badMedia = true;
							textContent = "";
						}
					else			// must be Internal
						textContent = textClob.getSubString(1,(int) charCount);

					if (textContent.length() > 30) textContent = textContent.substring(0,30) + "....";
					textContent = "\"" + textContent + "\"";		// add quotes each end
					if (badMedia) textContent = "FNF: " + filePath;		// FNF: will be NLS'd in ManagePerson
					listOfTexts.add(textContent);

					String selectSQL = setSelectSQL("CAPTION", digtalNameTable, "OWNER_RPID = " + exhibitT676PID);
					ResultSet nameExhibitsSelected = requestTableData(selectSQL, dataBaseIndex);
					nameExhibitsSelected.first();
					if (badMedia) itemCaption = textContent;
					else itemCaption = nameExhibitsSelected.getString("CAPTION") + "\n" + textContent;
					listOfTextCaptions.add(itemCaption);
				}

				// AUDIO handling - can only be external
				if (exhibitType == subTypePID[0]) {		// audio media
					if (HGlobal.DEBUG)
						System.out.println(" Audio Exhibit: "+  exhibitT676PID + " File: "
								+ allExhibitsSelected.getString("FILE_PATH"));

					if (filePath.length() > 0) {
						File audioFile = new File(filePath);
						// Check file exists
						if (!audioFile.exists() || !audioFile.isFile()) {
							itemCaption = "FNF: " + filePath;		// FNF: will be NLS'd in ManagePerson
							if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR no file exists at " + filePath);
						}
						else {
							String selectSQL = setSelectSQL("CAPTION", digtalNameTable, "OWNER_RPID = " + exhibitT676PID);
							ResultSet nameExhibitsSelected = requestTableData(selectSQL, dataBaseIndex);
							nameExhibitsSelected.first();
							itemCaption = nameExhibitsSelected.getString("CAPTION");
						}
						listOfAudioCaptions.add(itemCaption);
					}
				}

				// VIDEO handling- can only be external
				if (exhibitType == subTypePID[3]) {		// video media
					if (HGlobal.DEBUG)
						System.out.println(" Video Exhibit: "+  exhibitT676PID + " File: "
								+ allExhibitsSelected.getString("FILE_PATH"));

					if (filePath.length() > 0) {
						File videoFile = new File(filePath);
						// Check file exists
						if (!videoFile.exists() || !videoFile.isFile()) {
							itemCaption = "FNF: " + filePath;		// FNF: will be NLS'd in ManagePerson
							if (HGlobal.writeLogs) HB0711Logging.logWrite("ERROR no file exists at " + filePath);
						}
						else {
							String selectSQL = setSelectSQL("CAPTION", digtalNameTable, "OWNER_RPID = " + exhibitT676PID);
							ResultSet nameExhibitsSelected = requestTableData(selectSQL, dataBaseIndex);
							nameExhibitsSelected.first();
							itemCaption = nameExhibitsSelected.getString("CAPTION");
						}
						listOfVideoCaptions.add(itemCaption);
					}
				}
			}
			return 0;
		} catch (SQLException hbe ) {
			hbe.printStackTrace();
			throw new HBException(" HBMediaHandler - ExhibitImage create - error " + hbe.getMessage());
		}
	}

/**
 * ImageIcon getImageFromBlob(Blob imageData)
 * @param imageData
 * @return
 */
	private ImageIcon getImageFromBlob(Object imageData) {
		byte[] imageBytes = null;
		try {
			imageBytes = ((Blob) imageData).getBytes(0,(int)((Blob) imageData).length());
			if (HGlobal.DEBUG)
				System.out.println(" Image bytes length: " + imageBytes.length);
			if (imageBytes.length > 0)
				return new ImageIcon(imageBytes);
			return null;
		} catch (NullPointerException | SQLException ime) {
			System.out.println(" HB MediaHandler - NullPointerException bytes length: " + imageBytes.length);
			return null;
		}
	}

/**
 * getExhibitImage()
 * @return
 */
	public ImageIcon getExhibitImage() {
		return image;
	}
/**
 * ArrayList<ImageIcon> getImageList()
 * @return
 */
	public ArrayList<ImageIcon> getImageList() {
		return listOfImages;
	}
/**
 * ArrayList<String> getImageCaptionList()
 * @return istOfImageCaptions
 */
	public ArrayList<String> getImageCaptionList() {
		return listOfImageCaptions;
	}
/**
 * int getNumberOfImages()
 * @return
 */
	public int getNumberOfImages() {
		if (listOfImages == null)
			return 0;
		return listOfImages.size();
	}

/**
 * ArrayList<String> getTextList()
 * @return
 */
	public ArrayList<String> getTextList() {
		return listOfTexts;
	}
/**
 * ArrayList<String> getTextCaptionList()
 * @return istOfTextCaptions
 */
	public ArrayList<String> getTextCaptionList() {
		return listOfTextCaptions;
	}
/**
 * int getNumberOfTexts()
 * @return
 */
	public int getNumberOfTexts() {
		if (listOfTexts == null)
			return 0;
		return listOfTexts.size();
	}

/**
 * ArrayList<String> getAudioList()
 * @return
 */
	public ArrayList<String> getAudioList() {
		return listOfAudios;
	}
/**
 * ArrayList<String> getAudioCaptionList()
 * @return istOfAudioCaptions
 */
	public ArrayList<String> getAudioCaptionList() {
		return listOfAudioCaptions;
	}
/**
 * int getNumberOfAudios()
 * @return
 */
	public int getNumberOfAudios() {
		if (listOfAudios == null)
			return 0;
		return listOfAudios.size();
	}

/**
 * ArrayList<String> getVideoList()
 * @return
 */
	public ArrayList<String> getVideoList() {
		return listOfVideos;
	}
/**
 * ArrayList<String> getVideoCaptionList()
 * @return istOfVideotCaptions
 */
	public ArrayList<String> getVideoCaptionList() {
		return listOfVideoCaptions;
	}
/**
 * int getNumberOfVideos()
 * @return
 */
	public int getNumberOfVideos() {
		if (listOfVideos == null)
			return 0;
		return listOfVideos.size();
	}

/**
 * createMediaErrorDisplay
 * @param errorLText- error description
 * @return newImage = error display
 */
	  public ImageIcon createMediaErrorDisplay(String[] errorText) {
	    // Create an error msg inside the returned media dispaly
	    BufferedImage fallback = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
	    int w = 100, h = 100;
	    Graphics2D g = fallback.createGraphics();
	    g.setColor(Color.YELLOW);
	    g.fillRect(0, 0, w, h);
	    g.setColor(Color.RED);
	    g.drawRect(0, 0, w - 1, h - 1);
	    FontMetrics fm = g.getFontMetrics();
	    g.setFont(g.getFont().deriveFont(Font.BOLD));
	    fm = g.getFontMetrics();
	    // String[] lines built in TMGpass_Exhibits as error msg
	    int y = (h - errorText.length * fm.getHeight()) / 2 + fm.getAscent();
	    for (String line : errorText) {
	        g.drawString(line, (w - fm.stringWidth(line)) / 2, y);
	        y += fm.getHeight();
	    }
	    g.dispose();
	    return new ImageIcon(fallback);
	  }

/**
 * Scale an ImageIcon to required size
 * @param maxHeight - max height of rescaled image
 * @param maxWidth - max width of rescaled image
 * @param imageToScale - image to be rescaled
 * @return newImage - rescaled image
 */
    public ImageIcon scaleImage(int maxHeight, int maxWidth, ImageIcon imageToScale) {
    	ImageIcon newImage;
       	int newHeight, newWidth = 0;
    	int currentHeight = imageToScale.getIconHeight();
    	int currentWidth = imageToScale.getIconWidth();
    	// Calculate new height and width
    	if((float)currentHeight/(float)currentWidth > (float)maxHeight/(float)maxWidth)  {
            newHeight = maxHeight;
            newWidth = (int)(((float)currentWidth/(float)currentHeight)*newHeight);
        	}
        else {
            newWidth = maxWidth;
            newHeight = (int)(((float)currentHeight/(float)currentWidth)*newWidth);
        	}
    	// Re-scale image and return
 		Image scaledImage = imageToScale.getImage().getScaledInstance(newWidth, newHeight, java.awt.Image.SCALE_SMOOTH);
		newImage=new ImageIcon(scaledImage);
    	return newImage;
       }	// End scaleImage

}