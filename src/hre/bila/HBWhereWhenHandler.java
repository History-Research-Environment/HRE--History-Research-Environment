package hre.bila;
/*****************************************************************************************
  * Class HBWhereWhenHandler extends BusinessLayer
  * Processes data for Where When Menu in User GUI
  * Receives requests from User GUI to action methods
  * Sends requests to database over Database Layer API
  ****************************************************************************************
  * v0.00.0016 2019-12-20 - First version (N. Tolleshaug)
  * v0.00.0023 2020-09-13 -	Initiate open window for HG0507LocationSelect (N. Tolleshaug)
  * 		   2020-09-14 -	Initiate registration of open window (N. Tolleshaug)
  * v0.00.0025 2020-11-02 - Implemented location table with place data
  * 					  - and list of event ID for each location (N. Tolleshaug)
  * 		   2020-12-02 - Exception handling improved
  *   		   2020-12-29 - Changed to T552_LOCATION_NAMES for location data (N. Tolleshaug)
  * 		   2021-01-02 - Correct initial position empty database (N. Tolleshaug)
  * v0.01.0025 2021-01-28 - removed use of HGlobal.selectedProject (N. Tolleshaug)
  * 		   2021-02-08 - Implemented column control HG0581ConfigureTable (N. Tolleshaug)
  *  		   2021-02-27 - Implemented list of events table in Location VP (N. Tolleshaug)
  *            2021-03-06 - Implemented handling of 5 Location VP (N. Tolleshaug)
  * v0.01.0026 2021-05-16 - Included both DDL20a and DDL21a (N. Tolleshaug)
  * 		   2021-06-04 - Removed empty line with no placedata (N. Tolleshaug)
  * 		   2021-07-05 - Preloading ResultSet for location name element (N. Tolleshaug)
  * v0.01.0027 2021-11-09 - Indexed T_553 loction name elements (N. Tolleshaug)
  *			   2021-12-02 - Method getLocationEvents returns null if no data (N. Tolleshaug)
  *			   2021-12-11 - Included DDL20a, DDL21a and DDL21c(N. Tolleshaug)
  *			   2021-12-15 - New processing of DDL21c location ViewPoint (N. Tolleshaug)
  *			   2022-01-01 - Progress Bar update for LocationSelect (N. Tolleshaug)
  * 		   2022-02-26 - Modified to use the NLS version of HGlobal (D Ferguson)
  * 		   2022-08-02 - Handling of HG0508ManageLocation (N. Tolleshaug)
  * 		   2022-08-03 - Change location name style (N. Tolleshaug)
  * 	   	   2022-08-20 - Fix open Manage Location from main new database (N. Tolleshaug)
  * 		   2022-08-28 - Location name style handling (N. Tolleshaug)
  *v0.01.0028  2022-09-07 - Activated HG0526ManageLocationNameStyles (N. Tolleshaug)
  *  		   2022-10-01 - Changed date translation to v21h tables (N. Tolleshaug)
  *  		   2022-10-13 - Modified T160, T162 and T163 (N. Tolleshaug)
  *   		   2022-10-25 - Name style description default "null|" in v21i database (N. Tolleshaug)
  *   	       2022-12-10 - Location Name style controls table setup (N. Tolleshaug)
  *   		   2023-01-19 - New processing of Location Select table data (N. Tolleshaug)
  *   		   2023-01-26 - Final update of T302 to Done after processing (N. Tolleshaug)
  *   		   2023-01-26 - Added name elements for Location in LS table (N. Tolleshaug)
  *   		   2023-02-08 - Implemented show and store location name style (N. Tolleshaug)
  *   		   2023-02-22 - Moved all exhibit image processing to HBMediaHandler (N. Tolleshaug)
  *   		   2023-02-28 - ID is now Visible ID from Location table (N. Tolleshaug)
  *   		   2023-03-20 - Location name element T553 update table (N. Tolleshaug)
  *   		   2023-04-10 - Support for 3 open projects (N. Tolleshaug)
  *v0.03.0030  2023-08-19 - Updated to V22a for Location Name Manager (N. Tolleshaug)
  *			   2023-08-24 - Updated for start/end date in location Manager (N. Tolleshaug)
  *			   2023-09-16 - Added class AddEventRecord for creating events (N. Tolleshaug)
  *v0.03.0031  2023-11-11 - Updated to V22b for add person (N. Tolleshaug)
  *			   2023-11-21 - Updated for add person and add parent (N. Tolleshaug)
  *			   2024-01-06 - Updated for add sibling and add partner (N. Tolleshaug)
  *			   2024-03-01 - Add alphabetic sort of Event Lists by event name (D Ferguson)
  *			   2024-03-01 - Updated for handling no role for event (N. Tolleshaug)
  *			   2024-03-08 - Fix for enpty location name data - line 1651 (N. Tolleshaug)
  *			   2024-03-21 - New handling of date, location and memo (N. Tolleshaug)
  *			   2024-03-22 - Fix of updateElementData() - update owner (N. Tolleshaug)
  *			   2024-03-22 - New handling of date, location and memo (N. Tolleshaug)
  *			   2024-03-25 - Fix for dbindex problem new project (N. Tolleshaug)
  *			   2024-04-04 - Add collection of roleName, Num, Seq to roleData (D Ferguson)
  *			   2024-05-20 - Implemented add, delete and edit assocites (N. Tolleshaug)
  *			   2024-05-26 - New add/edit event handling (N. Tolleshaug)
  *			   2024-07-14 - New handling og event Hdates (N. Tolleshaug)
  *			   2024-07-24 - Updated for use of HG0590EditDate (N Tolleshaug)
  *			   2024-07-28 - Updated for use of G0547TypeEvent (N Tolleshaug)
  *			   2024-08-04 - Updated event create new location if not exist (N Tolleshaug)
  *			   2024-08-17 - Fix for add partner event from main add partner (N Tolleshaug)
  *			   2024-10-05 - Fix for add partner event - double PS (N Tolleshaug)
  *			   2024-10-19 - Added updateParentTableEvnt() to update parent relation (N Tolleshaug)
  *			   2024-11-08 - Remove duplicate assocs in Edit Event (N. Tolleshaug)
  *			   2024-11-19 - Updated location style handling (N. Tolleshaug)
  *			   2024-11-19 - Updated location name element handling (N. Tolleshaug)
  *			   2024-11-20 - Updated findLocationNameTablePID to return null_RPID (N. Tolleshaug)
  *			   2024-11-23 - Updated event update for witnessed events (N. Tolleshaug)
  *			   2024-11-28 - Updated event location style handling (N. Tolleshaug)
  * v0.04.0032 2025-01-11 - Rearranged processing of event and roles (N. Tolleshaug)
  * 		   2025-01-30 - Updated setting of language code for role/event (N. Tolleshaug)
  * 		   2025-02-18 - Fixed warning unused code (N. Tolleshaug)
  * 		   2025-04-27 - Added activation code for activateAddEvent (N. Tolleshaug)
  * 		   2025-05-08 - Updated for save data for new event (N.Tolleshaug)
  * 		   2025-05-09 - Reload associate and citation event add/edit(N.Tolleshaug)
  * 		   2025-05-11 - Update event close remove only added assocs and citations (N. Tolleshaug)
  *			   2025-05-24 - Change activateUpdateEvent for EditEvent key person display (D Ferguson)
  *			   2025-06-02 - Correct over-pruning of assocs in prepareAssocTable (D Ferguson)
  *			   2025-06-15 - Changed from string sep with "/" to String[] (N. Tolleshaug)
  *			   2025-07-02 - Added set language to HBEventRoleManager (N. Tolleshaug)
  *			   2025-07-13 - Handle passing of sexCode through to all HG0547s (D Ferguson)
  *			   2015-11-01 - Modified and splitted code for createLocation record (N. Tolleshaug)
  *			   2026-01-01 - Updated code for pointer to HBEventRoleManager (N. Tolleshaug)
  *			   2026-01-27 - Updated code for constructor (N. Tolleshaug)
  *			   2026-02-21	Line 3230 - removed memo text "no memo found"
  *	v0.05.0033 2026-04-03 - Read and update T552 Memo record (comment) (N. Tolleshaug)
  * 		   2026-05-11 - Handling duplicate associate roles (N. Tolleshaug)
  * 		   2026-05-24 - Fix for HRE-33 33.22 editing of a father recording (N. Tolleshaug)
  * 		   2026-06-22 - Initiated image list in EditEventRecord (N. Tolleshaug)
  * v0.05.0034 2026-07-01 - Removed ASSOC_SENTENCE references for T450/T451, LANG_CODE for T403 (D Ferguson)
  * 		   2026-07-18 - Adjusted Primary marker format to be   [Pn]  (D Ferguson)
  * 		   2026-07-18 - Fix 33.78 - getAall exhibits error (N. Tolleshaug)
  * 		   2026-07-25 - Add sexID to assoc data passed back to SelectAssoc (D Ferguson)
  * 		   2026-07-28 - Setting role sentense - Fix for pri/sec role select (N. Tolleshaug)
  * 		   2026-07-31 - Added assocRelationData[4] = eventTablePID; (N. Tolleshaug)
  * 		   2026-08-19 - Modified for handling preferred name (N.Tolleshaug)
  * 		   2026-08-28 - Updated for save preferred event/assoc name (N.Tolleshaug)
  *			   2026-09-11 - Updated addToT451_EVNT_ASSOC according to V23 (N.Tolleshaug)
  *			   2026-10-15 - Fix to set selected role number for partner event (N.Tolleshaug)
  *			   2026-11-03 - Handling of primary assoc nad primary number (N. Tolleshaug)
  *			   2026-11-04 - Handling of sorting assoc according to sequence number (N. Tolleshaug)
  *			   2026-11-16 - Update of sequence number for associates (N. Tolleshaug)
  *			   2026-11-27 - Claude report 2026-11-21 - C1. Autocommit not reset to ON (N. Tolleshaug)
  *****************************************************************************************/
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

import hre.dbla.HDDatabaseLayer;
import hre.gui.HG0401HREMain;
import hre.gui.HG0507LocationSelect;
import hre.gui.HG0508ManageLocation;
import hre.gui.HG0526ManageLocationNameStyles;
import hre.gui.HG0547AddEvent;
import hre.gui.HG0547EditEvent;
import hre.gui.HG0547PartnerEvent;
import hre.gui.HG0547UpdateEvent;
import hre.gui.HG0551DefineEvent;
import hre.gui.HG0552ManageEvent;
import hre.gui.HGlobal;
//import hre.tmgjava.HCException;
import hre.tmgjava.HCException;

/**
  * WhereWhenHandler constructor
  * @author Nils Tolleshaug
  * @version v0.05.0034
  * @since 2019-12-20
  */

public class HBWhereWhenHandler extends HBBusinessLayer {

	public ManageLocationNameData pointManageLocationData;
	private HBProjectOpenData pointOpenProject;
	public HBNameStyleManager pointNameStyleManager;
	public HG0507LocationSelect locationScreen = null;
	private HBPersonHandler pointPersonMannager;
	public EditEventRecord pointEditEventRecord = null;
	public CreateEventRecord pointCreateEventRecord;
	HG0552ManageEvent pointManageEvent = null;
	HG0547EditEvent pointEditEvent = null;
	HG0551DefineEvent pointDefineEvent = null;

	ArrayList<LocationEventList> locationEventList;
	ArrayList<LocationTableData> locationDataList;

	HashMap<Integer,LocationEventList> hashCodeMap20;
	HashMap<Long,LocationEventList> locationPIDhashMap;
	JProgressBar progBar;

	long null_RPID  = 1999999999999999L;
	long proOffset = 1000000000000000L;
	int dateFormatIndex = 0;
	int dataBaseIndex = -1;
	String langCode;

/**
 * Location data table for LocationSelect
 */
	Object[][] locationData = null;
	private String[] locationNameStyle;
	private String[] personNameStyle;
	boolean locationStyleChanged = true;
	boolean addHdate = false;

// The element codes for the location Select table
	String locationTableCodes;

	protected ResultSet eventsT452data;
	protected ResultSet locationNamesT552data, locationsT551data;
	protected ResultSet hdateT175table;
	protected ResultSet hdateT204data;

	int selectedEventTableRow;

/**
 * 	Constructor HBWhereWhenHandler
 * @throws HBException
 */
	public HBWhereWhenHandler(HBProjectOpenData pointOpenProject) {
		super();
		this.pointOpenProject = pointOpenProject;
		if (pointOpenProject != null) {
			dataBaseIndex =  pointOpenProject.getOpenDatabaseIndex();
			pointDBlayer = pointOpenProject.getPointDBlayer();
		} else
			System.out.println(" HBWhereWhenHandler() - pointOpenProject == null!");
		if (HGlobal.DEBUG) {
			System.out.println("HBWhereWhenHandler() - initiated");
		}
	}

/**
 * @throws HBException
 *
 */
	public void activateEditRespository() throws HBException {
		pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
		pointCreateEventRecord = new CreateEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject);
	}

/**
 * setlocationStyleChanged(boolean state)
 * @param state
*/
	public void setlocationStyleChanged(boolean state) {
		locationStyleChanged = state;
	}

/**
 * getEventName(int eventNumber)
 * @param eventNumber
 * @return
 * @throws HBException
 */
	public String getEventName(int eventNumber) throws HBException {
		langCode = HGlobal.dataLanguage;
		dataBaseIndex =  pointOpenProject.getOpenDatabaseIndex();
		return pointLibraryResultSet.getEventName(eventNumber, langCode, dataBaseIndex).trim();
	}

/**
 * getEventRoleName(int eventNumber, int roleNumber)
 * @param eventNumber
 * @param roleNumber
 * @return
 * @throws HBException
 */
	public String getEventRoleName(int eventNumber, int roleNumber) throws HBException {
		langCode = HGlobal.dataLanguage;
		dataBaseIndex =  pointOpenProject.getOpenDatabaseIndex();
		return pointLibraryResultSet.getRoleName(roleNumber, eventNumber, langCode, dataBaseIndex).trim();
	}

/**
 * public long createLocationAndUpdateEvent(long eventTablePID)
 * @param eventTablePID
 * @return
 * @throws HBException
 */

	public long createLocationAndUpdateEvent(long eventTablePID) throws HBException {
		return pointCreateEventRecord.createLocationAndUpdateEvent(eventTablePID);
	}

/**
 * public long createLocationRecord(long eventTablePID)
 * @param eventTablePID
 * @return
 * @throws HBException
 */
	public long createLocationRecord() throws HBException {
		return pointCreateEventRecord.createLocationRecord();
	}


/**
 * API Methods for Edit Event Manager
 * @throws HBException
 */
	public int getDefaultLocationStyleIndex() {
		return pointEditEventRecord.getDefaultLocationStyleIndex();
	}

	public long getLocationNameRecordPID() {
		return pointEditEventRecord.getLocationNameRecordPID();
	}

	public Object[] getAssocTableData(int indexInTable) {
		return pointEditEventRecord.getAssocTableData(indexInTable);
	}
	
	public int getNextPrimNumber() {
		return pointEditEventRecord.getNextPrimNumber();
	}
	
	public int getNexSequenceNumber() {
		return pointEditEventRecord.getNextSequenceNumber();
	}
	
	public void updateAssocGUIseq(long eventPID, Object[][] tableAssocsData) throws HBException {
		pointEditEventRecord.updateAssocGUIseq(eventPID, tableAssocsData);
	}
	
	public String[] getPartnerNames(long partnerTablePID) throws HBException {
		return pointEditEventRecord.getPartnerNames(partnerTablePID);
	}

	public Object[][] getLocationDataTable(int styleIndex) {
		return pointEditEventRecord.getLocationDataTable(styleIndex);
	}

	public String[] getEventLocationTableHeader() {
		return pointEditEventRecord.getLocationTableHeader();
	}

	public String[] getLocationStyles() {
		return pointEditEventRecord.getLocationStyles();
	}

	public void addToLocationChangeList(int selectedIndex, String nameData) {
		pointEditEventRecord.addToLocationChangeList(selectedIndex, nameData);
	}

	public void createEventDates(boolean update, long eventPID, String fieldName, Object[] sortHREDate) throws HBException {
		pointEditEventRecord.createEventDates(update, eventPID, fieldName, sortHREDate);
	}

	public String[] getDates() {
		return pointEditEventRecord.getDates();
	}

	public Object[][] getAssociateTable() {
		return pointEditEventRecord.getAssociateTable();
	}

	public void prepareAssociateTable(long eventPID) throws HBException {
		pointEditEventRecord.prepareAssociateTable(eventPID);
	}

	public long createNewEvent(int selectedEventType, int selectedRoleType) throws HBException {
		return pointEditEventRecord.createNewEvent(selectedEventType, selectedRoleType);
	}

	public void changeEventType(long eventTablePID, int selectedEventNum, int selectedRoleNum) throws HBException {
		pointEditEventRecord.changeEventType(eventTablePID, selectedEventNum, selectedRoleNum);
	}
	
	public void updateEventPrefName(long eventTablePID, long prefNamePID) throws HBException {
		pointEditEventRecord.updateEventPrefName(eventTablePID, prefNamePID);
	}
	
	public void updateAssocPrefName(long assocTablePID, long prefNamePID) throws HBException {
		pointEditEventRecord.updateAssocPrefName(assocTablePID, prefNamePID);
	}	

	public void updateEventPartnerTable(long partnerTablePID, long newEventRecordPID) throws HBException {
		pointEditEventRecord.updateEventPartnerTable(partnerTablePID, newEventRecordPID);
	}

	public void createEventMemo(long eventTablePID, String memodata) throws HBException {
		pointEditEventRecord.createEventMemo(eventTablePID, memodata);
	}

	public String readEventMemo(long memoElementPID) throws HBException {
		return pointEditEventRecord.readEventMemo(memoElementPID);
	}

	public void updateEventMemo(String memodata) throws HBException {
		pointEditEventRecord.updateEventMemo(memodata);
	}

	public long createAssocTableRow(int roleNumber, long personPID, boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		return pointEditEventRecord.createAssocTableRow(roleNumber, personPID, primAssoc, pimaryNumber, sequenceNumb);
	}

	public long updateAssocTableRow(long assocTablePID, int roleNumber, boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		return pointEditEventRecord.updateAssocTableRow(assocTablePID, roleNumber, primAssoc, pimaryNumber, sequenceNumb);
	}

/**
 * API Methods for Manage Location Manager
 */
	public boolean detectHiddenElements() {
		return pointManageLocationData.detectHiddenElements();
	}

	public String[] getAvailableStyles() {
		return pointManageLocationData.getAvailableStyles();
	}

	public void setNameStyleIndex(int index) {
		pointManageLocationData.setNameStyleIndex(index);
	}

	public int getDefaultIndex() {
		return pointManageLocationData.getDefaultIndex();
	}

	public Object[][] getLocationNameTable() {
		return pointManageLocationData.getNameElementTable();
	}

	public String[] getLocationTableHeader() {
		return pointManageLocationData.getTableHeader();
	}

	public String[] getNameData() {
		return pointManageLocationData.getNameData();
	}

	public void createLocationNameMemo(String memodata) throws HBException {
		pointManageLocationData.createLocationNameMemo(memodata);
	}

	public String readLocationNameMemo(long memoElementPID) throws HBException {
		return pointManageLocationData.readLocationNameMemo(memoElementPID);
	}

	public void updateLocationNameMemo(String memodata) throws HBException {
		pointManageLocationData.updateLocationNameMemo(memodata);
	}

	public int updateManageLocationNameTable(long locationTablePID, boolean copyRepository) throws HBException {
		return pointManageLocationData.updateManageLocationNameTable(locationTablePID, copyRepository);
	}

	public int updateManageLocationNameTable() throws HBException {
		return pointManageLocationData.updateManageLocationNameTable();
	}

	public void updateStoredNameStyle(int selectIndex, long personNamePID) throws HBException {
		pointManageLocationData.updateStoredNameStyle(selectIndex, personNamePID);
	}

	public void addToNameChangeList(int selectedIndex, String nameData) {
		pointManageLocationData.addToNameChangeList(selectedIndex, nameData);
	}

	public void updateLocationElementData(long locationNamePID) throws HBException {
		pointManageLocationData.updateLocationElementData(locationNamePID);
	}

	public void createLocationNameDates(boolean update, long locationNamePID, String dateFieldName, Object[] locationNameData) throws HBException {
		pointManageLocationData.createLocationNameDates(update, locationNamePID, dateFieldName, locationNameData);
	}

/**
 * Set pointer for program bar
 * @param progBar
 */
	public void setPointProgBar(JProgressBar progBar) {
		this.progBar = progBar;
	}

/**
 * Only for DDL v20b
 * LocationEventList getLocationEvents(int placeIndex)
 * @param placeIndex
 * @return
 */
	public LocationEventList getLocationEvents(int placeIndex) {
		try {
			return locationEventList.get(placeIndex-1);
		} catch (IndexOutOfBoundsException iobe) {
			return null;
		}
	}

/**
 * getLocationTablePID
 * @param placeIndex
 * @return
 */
	public long getLocationTablePID(int placeIndex) {
		try {
				// Mod 28.2.2023 - NTo
				return locationDataList.get(placeIndex).getLocationTablePID();
		} catch (IndexOutOfBoundsException iobe) {
			return null_RPID;
		}
	}

/**
 * ArrayList<LocationEventList> ifExistLocationEventList()
 * @return
 */
	public ArrayList<LocationEventList> ifExistLocationEventList() {
		return locationEventList;
	}

/**
 * Initiate Location Select
 * @param pointOpenProject
 * @return
 */
	public HG0507LocationSelect initiateLocationSelect(HBProjectOpenData pointOpenProject) {

		String screenID = HG0507LocationSelect.screenID;
		int index = pointOpenProject.pointGuiData.getStoreIndex(screenID);

	// Remove Location select if already there
		locationScreen = (HG0507LocationSelect) pointOpenProject.getWindowPointer(index);
		if  (locationScreen != null) {
			locationScreen.dispose();
		}
		dateFormatSelect();

		try {
			 HG0401HREMain.mainFrame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

		// Get Table Control array	for HG0507LocationSelect
			  Object [][] tableControlData = pointOpenProject.pointGuiData.getTableControl(screenID);

		// Initiate tableControl and reset if location name style changed
			  if (tableControlData == null || locationStyleChanged) {
				  pointOpenProject.pointGuiData.cloneTableControl(screenID, tableControlInitLocation(pointOpenProject));
				  tableControlData = pointOpenProject.pointGuiData.getTableControl(screenID);
			  } else {

	    // Reset language translation
				Object[][] headersTranslated = tableControlInitLocation(pointOpenProject);
				for (int i = 0; i < headersTranslated.length; i++) {
					tableControlData[i][0] = headersTranslated[i][0];
				}
			  }

			  if (HGlobal.DEBUG) {
				System.out.println(" HBWhereWhenHandler initiateLocationSelect EDT: "
						  + SwingUtilities.isEventDispatchThread());
			}

			  locationScreen = new HG0507LocationSelect(this,
														pointOpenProject,
														tableControlData);

		// Set size for frame
			  Dimension frameSize = pointOpenProject.pointGuiData.getFrameSize(screenID);
			  if (frameSize != null) {
				locationScreen.setPreferredSize(frameSize);
			}

		// Set location for frame
			  Point location = pointOpenProject.pointGuiData.getFramePosition(screenID);
			  if (location == null) {

		// Sets screen top-left corner relative to parent window
					  locationScreen.setLocation(50, 50);
			  } else {
				locationScreen.setLocation(location.x,location.y);
			}

			  locationScreen.setVisible(true);
			  locationScreen.toFront();

			  HG0401HREMain.mainFrame.setCursor(Cursor.getDefaultCursor());

			 return locationScreen;

		} catch (HBException hbe) {
			if (HGlobal.DEBUG) {
				System.out.println("HBWhereWhenHandler - initiateLocationSelect: " + hbe.getMessage());
			}
				hbe.printStackTrace();
			return locationScreen;
		}
	}

/**
 * finalActionT302(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 */
	public void finalActionT302(HBProjectOpenData pointOpenProject) {
	// Mark the window as open in the T302 table
		 String screenID = HG0507LocationSelect.screenID;
		  try {
				pointOpenProject.pointGuiData.setOpenStatus(screenID,
					pointOpenProject.pointT302_GUI_CONFIG,true);

			// Set class Name in GUI config data
				  pointOpenProject.setClassName(screenID,"HG0507LocationSelect");

			// register the open screen on HBOpenprojectData
				  pointOpenProject.registerOpenScreen(locationScreen);

			} catch (HBException hbe) {
				if (HGlobal.DEBUG) {
					System.out.println("HBWhereWhenHandler - finalActionLS: " + hbe.getMessage());
				}
					hbe.printStackTrace();
			}
	}

/**
 * resetLocationSelect() - Reset Location Select
 */
	public void resetLocationSelect(HBProjectOpenData pointOpenProject) {
		pointOpenProject.reloadLocationSelectData = true;
		if (locationScreen != null) {
			initiateLocationSelect(pointOpenProject);
		}
	}

/**
 * public void deleteAssocPerson(int assocTableRow)
 * @param assocTableRow
 * @throws HBException
 */
	public void deleteAssocPerson(int assocTableRow) throws HBException {
		long assocTablePID = pointEditEventRecord.getAssoctablePID(assocTableRow);
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", eventAssocTable, "PID = " + assocTablePID);
		try {
			ResultSet assocTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(assocTableRS)) {
				return;
			}
			assocTableRS.beforeFirst();
			while (assocTableRS.next() ) {
				assocTableRS.deleteRow();
				if (HGlobal.DEBUG) {
					System.out.println(" Deleted assoc PID: " + assocTablePID);
				}
			}
			assocTableRS.close();

		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - deleteAssocPerson : " + sqle.getMessage());
		}
	}

/**
 * public void deleteAssocPerson(int assocTableRow)
 * @param assocTableRow
 * @throws HBException
 */
	public void deleteAssocEvents(long eventTablePID) throws HBException {

		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", eventAssocTable, "EVNT_RPID = " + eventTablePID);
		try {
			ResultSet assocTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(assocTableRS)) {
				return;
			}
			assocTableRS.beforeFirst();
			while (assocTableRS.next() ) {
				assocTableRS.deleteRow();
				if (HGlobal.DEBUG) {
					System.out.println(" Deleted assoc PID: " + eventTablePID);
				}
			}
			assocTableRS.close();

		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - deleteAssocEvents : " + sqle.getMessage());
		}
	}

/**
 * public void deleteCationEvents(long eventTablePID) throws HBException
 * @param eventTablePID
 * @throws HBException
 */
	public void deleteCitationEvents(long eventTablePID, String tableName) throws HBException {

		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", citationTable, "CITED_RPID = " + eventTablePID
											+ " AND OWNER_TYPE = '" + tableName + "'");
		try {
			ResultSet citationTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(citationTableRS)) {
				return;
			}
			citationTableRS.beforeFirst();
			while (citationTableRS.next() ) {
				citationTableRS.deleteRow();
				if (HGlobal.DEBUG) {
					System.out.println(" Deleted citation PID: " + eventTablePID);
				}
			}
			citationTableRS.close();

		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - deleteCitationEvents : " + sqle.getMessage());
		}
	}

/**
 * tableControlInitLocation(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 * @return
 * @throws HBException
 */
	private Object [][] tableControlInitLocation(HBProjectOpenData pointOpenProject) throws HBException {
		HashMap<String,String> elementCodeMap = new HashMap<>();
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		Object [][] tableControl = null;
		/**
		 * First HRE default name style does not contain Temple - choose TMG style
		 */
		try {
		// Collect location style coded and set style codes for location table
			ResultSet nameStyleTable = pointLibraryResultSet.getNameStylesTable(nameStyles, "P", dataBaseIndex);
			nameStyleTable.beforeFirst();
			while (nameStyleTable.next()) {
				String nameStyleType = "IS_DEFAULT";
				if (nameStyleTable.getBoolean(nameStyleType)) {
					String[] locationStyleNames = null;
					String elementCodes = nameStyleTable.getString("ELEMNT_CODES");
					String[] locationStyleCodes = elementCodes.split("\\|");
					locationNameStyle = elementCodes.split("\\|");
					if (nameStyleTable.getBoolean("IS_TMG")) {
						String elementNames = nameStyleTable.getString("ELEMNT_NAMES");
						locationStyleNames = elementNames.split("\\|");
					} else {
						initiateElementCodeMap(pointOpenProject, elementCodeMap);
					}

				// Set up table control array
					int tableSize = locationStyleCodes.length + 2;
					tableControl = new Object[tableSize ][2];
					tableControl[0][0] = " ID";
					tableControl[0][1] = false;
					tableControl[1][0] = " Location";
					tableControl[1][1] = false;
					for (int i = 2; i < tableControl.length; i++) {
						if (nameStyleTable.getBoolean("IS_TMG")) {
							tableControl[i][0] = " " + locationStyleNames[i-2];
						} else {
							tableControl[i][0] = " " + elementCodeMap.get(locationStyleCodes[i-2]);
						}
						tableControl[i][1] = true;
					}
				}
			}
			return tableControl;
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException("HBWhereWhenHandler - tableControlInitLocation: " + sqle.getMessage());
		}
	}

/**
 * void initiateElementCodeMap(HBProjectOpenData pointOpenProject, HashMap<String,String> elementCodeMap)
 * @param pointOpenProject
 * @param elementCodeMap
 * @throws HBException
 */
	private void initiateElementCodeMap(HBProjectOpenData pointOpenProject, HashMap<String,String> elementCodeMap) throws HBException {
		String dataLanguage = HGlobal.dataLanguage; //
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		try {
		// Collect all location element descriptions
			ResultSet nameStyleDescriptions = pointLibraryResultSet.getNameStyleElements(nameElementsDefined, "P", dataLanguage, dataBaseIndex);
			nameStyleDescriptions.first();

			String elementHREcodes = nameStyleDescriptions.getString("ELEMNT_CODES");
			String elementHREdescriptions = nameStyleDescriptions.getString("ELEMNT_NAMES");
			String [] codes = elementHREcodes.split("\\|");
			String [] names = elementHREdescriptions.split("\\|");
			for (int i = 0; i < codes.length; i++) {
				if (codes[i].length() == 3) {
					codes[i] = "0" + codes[i];
				}
				elementCodeMap.put(codes[i], names[i]);
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException("HBWhereWhenHandler - initiateElementCodeMap: " + sqle.getMessage());
		}
	}

/**
 * convertHRELocationData(int nrOfColumns, HBProjectOpenData openProject)
 * @param nrOfColumns
 * @param pointOpenProject
 * @return
 */
	public Object[][] convertHRLocationData(int nrOfColumns, Object [][] tableControl,
											HBProjectOpenData pointOpenProject) throws HBException {
		int nrOfRows = 0;

	// If first call of location select, reload data
		if (pointOpenProject.locationSelectData == null) {
			pointOpenProject.reloadLocationSelectData = true;
		}
		try {
		// If data exist copy data from project open
			if (pointOpenProject.reloadLocationSelectData || locationStyleChanged) {

				nrOfRows = generateHRElocationTable(pointOpenProject, nrOfColumns, tableControl);
				if (HGlobal.DEBUG)
					System.out.println(" HBWhereWhenHandler - HRElocation22c location table initiated ");

				pointOpenProject.locationSelectData = locationData;
				pointOpenProject.reloadLocationSelectData = false;

			// Reset location style data reset
				locationStyleChanged = false;

			// Test list of eventID's
				if (HGlobal.DEBUG) {
					writeDataTable(nrOfRows, nrOfColumns, locationData);
					dumpLocationEvents();
				}
			} else {
				progBar.setValue(100);
			}
			return pointOpenProject.locationSelectData;
			//return locationData;
		} catch (HBException hbe) {
			if (HGlobal.DEBUG) {
				System.out.println("convertHREdata - SQL Exception: " + hbe.getMessage());
			}
			if (HGlobal.DEBUG) {
				hbe.printStackTrace();
			}
			return null;
		} catch (Exception exc)	{
			if (HGlobal.DEBUG) {
				System.out.println("HBWhereWhenHandler - unecpected Exception!\n Message: "
						+ exc.getMessage());
			}
			if (HGlobal.DEBUG) {
				exc.printStackTrace();
			}
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("Error: HBWhereWhenHandler - Unexpected Exception:  " + exc.getMessage());
				HB0711Logging.printStackTraceToFile(exc);
			}
			JOptionPane.showMessageDialog(null,	"HBWhereWhenHandler - unecpected Exception!\n Set DEBUG ON and"
											+ "\n See stack trace for more info!"
											+ "\nException message: " + exc.getMessage(),"TMG to HRE",JOptionPane.INFORMATION_MESSAGE);
			return null;
		}
	}

/**
 * void generateHRElocationTable for DDL21c
 * @param pointOpenProject
 * @param nrOfColumns
 * @param tableControl
 * @throws HBException
 */
	public int generateHRElocationTable(HBProjectOpenData pointOpenProject,
										 int nrOfColumns,
										 Object [][] tableControl)
										 throws HBException {

		String[] placeNamesElements = null;

		int countRow = 0;
		int nrOfRows;
		int maxNumberOfRows;
		locationDataList = new ArrayList<>();
		String locationNameSelect = setSelectSQL("*",locationNameTable,"");
		String locationSelect = setSelectSQL("*", locationTable,"");

		try {
			int openDatabaseIndex = pointOpenProject.getOpenDatabaseIndex();

	 // Request location name table data
			locationNamesT552data = requestTableData(locationNameSelect, openDatabaseIndex);
			locationsT551data = requestTableData(locationSelect, openDatabaseIndex);

			maxNumberOfRows = (int) numberOfTableRows(locationNameTable, openDatabaseIndex);

			if (HGlobal.DEBUG) {
				System.out.println(" Number of rows in location T551 table: " + maxNumberOfRows);
			}
			maxNumberOfRows = ((int) numberOfTableRows(locationNameTable, openDatabaseIndex)) * 2;

			locationNamesT552data.beforeFirst();
			locationsT551data.beforeFirst();
		   	while (locationNamesT552data.next()) {
		   		locationsT551data.next();
		   		long locationBestImage = locationsT551data.getLong(bestImage);
		   		int visibleId = locationsT551data.getInt("VISIBLE_ID");
				long locationTablePID = locationsT551data.getLong("PID");

		// set progress bar in Location Select
				progBar.setValue(calcPercent(countRow, maxNumberOfRows));

		// Count rows for percentage status bar
			   	countRow++;

    			if (locationTablePID != null_RPID) {
    				HashMap<String,String> locationElementCodemap = pointLibraryResultSet.
    								selectLocationNameElements(locationTablePID, openDatabaseIndex);
    				if (locationElementCodemap.size() == 0) {
						placeNamesElements = null;
					} else {
    					placeNamesElements = new String[locationNameStyle.length];
    	    			for (int i = 0; i < locationNameStyle.length; i++)  {
    	    				if (locationElementCodemap.containsKey(locationNameStyle[i])) {
								placeNamesElements[i] = locationElementCodemap.get(locationNameStyle[i]);
							} else {
								placeNamesElements[i] = "";
							}
        				}
    				}

	    		} else {
					System.out.println("HBWhereWhenHandler - generateHRElocationTable - locationTablePID == null: "
	    					+ locationTablePID);
				}

    			if (placeNamesElements != null) {
    				LocationTableData pointLocationData = new LocationTableData(locationTablePID, visibleId,
    																	 placeNamesElements,
    																	 locationBestImage);
    				locationDataList.add(pointLocationData);
    			}
		   	}

		// Set up location data table
		   	nrOfRows = locationDataList.size();
		   	if (nrOfRows <= 0) {
		   		locationData = null;
		   		return 0;
		   	}
			locationData = new Object[nrOfRows][nrOfColumns];
			if (HGlobal.DEBUG ) {
				System.out.println(" Location Data row/col: " + nrOfRows + "/" + nrOfColumns);
			}

		   	for (int i = 0; i < nrOfRows; i++) {

		// set progress bar in Location Select
				progBar.setValue(calcPercent(countRow, maxNumberOfRows));

		// Count rows for percentage status bar
			   	countRow++;

		// Get place name elements
		   		char imageMark = ' ';
			   	String[] eventPlace = locationDataList.get(i).getPlaceData();
		   		long bestImageRPID = locationDataList.get(i).getBestImagePID();
		   		int visibleId = locationDataList.get(i).getVisibleId();
		   		if (bestImageRPID != null_RPID) {
					imageMark = '*';
				}

		// Create row in location Table
				generateLocationDataRow(i, visibleId, eventPlace, imageMark, tableControl);
		   	}

		//  Set final value for progress bar
		   	progBar.setValue(100);

		   	return nrOfRows;

		} catch (HBException | SQLException hbe) {
			if (HGlobal.DEBUG) {
				System.out.println("convertHREdata - SQL Exception: " + hbe.getMessage());
				hbe.printStackTrace();
			}
			throw new HBException("WhereWhenHandler - generateHRElocationTable error!\n" + hbe.getMessage());
		}
	}

/**
 * Set Hash code for place data
 * @param eventPlace
 * @return
 */
	private int setPlaceHashCode(String[] eventPlace) {
		String place = "";
		for (String element : eventPlace) {
			place = place + element.trim();
		}
		return  place.hashCode();
	}

/**
 * Get eventlist for place
 * @param eventPlace
 * @return
*/
	public LocationEventList getEventList(String[] eventPlace) {
		int hashCode = setPlaceHashCode(eventPlace);
		return hashCodeMap20.get(hashCode);
	}

/**
 * Demo of identify event list for place
 * @param placeIndex
 */
	public void showEventList(int placeIndex) {
		String[] eventPlace = locationEventList.get(placeIndex-1).getPlaceData();
		LocationEventList locationDataPoint = getEventList(eventPlace);
		if (HGlobal.DEBUG) {
			System.out.print("Location: " + placeIndex + " - ");
		}
		dumpPlaceEvents(locationDataPoint);
		if (HGlobal.DEBUG) {
			System.out.println();
		}
	}

/**
 * Iterator<EventData> listOfEvents(long PID)
 * @param PID
 * @return
 */
	public Iterator<EventData> listOfEvents(long PID) {
		int index = (int) (PID - proOffset);
		return locationEventList.get(index).getEventListID();
	}

/**
 * setLocationData(int row, String[] eventPlace, Object [][] tableControl)
 * @param row
 * @param eventPlace
 * @param tableControl
 */
	public void generateLocationDataRow(int row, int visibleId, String[] eventPlace, char imageMark, Object [][] tableControl) {
		int countNameElements = 0;
		locationData[row][0] = visibleId;
		locationData[row][1] = " " + imageMark;
		for (int i = 0; i < eventPlace.length; i++) {
			if (eventPlace[i].trim().length() > 0) {
				if ((countNameElements >= 3) && (((String) locationData[row][1]).length() >= 4)) {
					locationData[row][1] = locationData[row][1] + eventPlace[i] ;
					break;
				}
				locationData[row][1] = locationData[row][1] + eventPlace[i] + ", ";
				if (eventPlace[i].equals("----")) {
					locationData[row][1] = " No location name";
					eventPlace[i] = "";
				}
				countNameElements++;
			}
		}
   		int index = 2;
   		for (int i = 2; i < tableControl.length; i++) {
	   		if ((boolean) tableControl[i][1]) {
	   			locationData[row][index] = " " + eventPlace[i-2];
	   			index++;
	   		}
   		}
	}

/**
 * writeDataTable(Object[][] locationData)
 */
	private void writeDataTable(int nrOfRows, int nrOfColumns, Object[][] locationData) {
		System.out.println(" *** writeDataTable() ***");
		if (locationData != null) {
			for (int i = 0; i < nrOfRows; i++) {
				System.out.print("" + i + " -");
				for (int j = 0; j < nrOfColumns; j++) {
					System.out.print(" / " + locationData[i][j]);
				}
				System.out.println();
			 }
			System.out.println(" *** " + nrOfRows + " rows written ***");
		} else {
			System.out.println("convertHREdata SQL Exception - no data in location table!! " );
		}
	}

/**
 * private void dumpLocationEvents()
 */
	private void dumpLocationEvents() {
		int row = 1;
		if (locationEventList != null) {
		for (LocationEventList locationDataPoint : locationEventList) {
				System.out.print(" Location: " + row + " - ");
				dumpPlaceEvents(locationDataPoint);
				System.out.println();
				row++;
			}
		} else {
			System.out.println("dumpLocationEvents, locationEventList == null");
		}
	}

/**
 * Dump event data for location
 * @param LocationEventList)locationDataPoint
 */
	public void dumpPlaceEvents(LocationEventList locationDataPoint) {
		String[] locationData = locationDataPoint.getPlaceData();
		Iterator<EventData> itrEventID = locationDataPoint.getEventListID();
		for (String element : locationData) {
			if (element.length() > 0) {
				System.out.print(element + " / ");
			}
		}
		System.out.println();
		while(itrEventID.hasNext()) {
			EventData eventData = itrEventID.next();
			System.out.println("             " + eventData.getEventID() + "-" + eventData.getEventTyoe() + "-"
						+ eventData.getEventName());
		}
	}

/**
 * activateUpdateEvent(HBProjectOpenData pointOpenProject, int tableRow, boolean updateEvent, String sexCode)
 * @param pointOpenProject
 * @param tableRow
 * @param updateEvent
 * @param sexCode
 * @return
 * @throws HBException
 */
	public HG0547EditEvent activateUpdateEvent(HBProjectOpenData pointOpenProject, int tableRow,
												boolean updateEvent, String sexCode) throws HBException {
		ResultSet selectedEventTable, partnerTableRS;
		long primAssocPID = null_RPID, locationTablePID, partnerTablePID = null_RPID, locationNamePID, 
				eventTablePID, hdateDate, hdateSort;
		String selectString, primAssocName;
		int eventGroup, eventNumber = 0, roleNumber = 0;
		dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectedEventTableRow = tableRow;
		pointPersonMannager = pointOpenProject.getPersonHandler();
	// Mod 2.12.2024
		if (updateEvent)
			eventTablePID = pointPersonMannager.getEventPID(tableRow);
		else
			eventTablePID = pointEditEventRecord.eventTablePID;
		
		dateFormatSelect();
		try {
			personNameStyle =  getNameStyleOutputCodes(nameStylesOutput, "N", dataBaseIndex);
			selectString = setSelectSQL("*", eventTable, "PID = " + eventTablePID);
			selectedEventTable = requestTableData(selectString, dataBaseIndex);

		// Fix 23.5.2026 - NTo to avoid editing of a father recoding in Person Manager even table
			if (isResultSetEmpty(selectedEventTable))
				throw new HBException(" No rexord in event table for the edited row!");

		// Collect the event record
			selectedEventTable.first();
			eventNumber = selectedEventTable.getInt("EVNT_TYPE");
			eventGroup = pointLibraryResultSet.getEventGroup(eventNumber, dataBaseIndex);

			if (eventGroup == marrGroup || eventGroup == divorceGroup) {
				selectString = setSelectSQL("*", personPartnerTable, "EVNT_RPID = " + eventTablePID);
				partnerTableRS = requestTableData(selectString, dataBaseIndex);
				partnerTableRS.first();
				partnerTablePID = partnerTableRS.getLong("PID");
				eventNumber = partnerTableRS.getInt("PARTNER_TYPE");	
				
			// Fix 14.10.2026 - to set role number for partner event
				if (pointOpenProject.getSelectedPersonPID() == partnerTableRS.getLong("PRI_PARTNER_RPID"))
					roleNumber = partnerTableRS.getInt("PRI_ROLE"); 
				else roleNumber = partnerTableRS.getInt("SEC_ROLE"); 
			// End Fix 14.10.2026
				
			} else {
				eventNumber = selectedEventTable.getInt("EVNT_TYPE");
				roleNumber = selectedEventTable.getInt("PRIM_ASSOC_ROLE_NUM");
				primAssocPID = selectedEventTable.getLong("PRIM_ASSOC_RPID");
			}
			hdateDate = selectedEventTable.getLong("START_HDATE_RPID");
			hdateSort = selectedEventTable.getLong("SORT_HDATE_RPID");

		// Location processing moddified 17.11.2024
			locationTablePID = selectedEventTable.getLong("EVNT_LOCN_RPID");
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);

		// NOTE null_RPID if no location name data
			locationNamePID = pointManageLocationData.findLocationNameTablePID(locationTablePID);
			int error = pointManageLocationData.updateManageLocationNameTable(locationNamePID, false);

		// Temp error report
			if (error > 0)
				System.out.println(" HBWhereWhenHandler - activateUpdateEvent error: " + error );

			pointCreateEventRecord = new CreateEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, eventTablePID, primAssocPID);
			pointEditEventRecord.setDatesForEdit(hdateDate, hdateSort);
			//pointEditEventRecord.setPartnerNames(personPartners);
		// Check if date and sort exist
			if (hdateDate == null_RPID || hdateSort == null_RPID) {
				addHdate = true;
			} else {
				addHdate = false;
			}

	// Start update event
			pointEditEvent = new HG0547UpdateEvent(pointOpenProject, eventNumber, roleNumber,
					eventTablePID, addHdate, locationNamePID, partnerTablePID, sexCode);

	// If witnessed event set primary assoc name for an Update event
			if (primAssocPID != null_RPID) {
				primAssocName = pointLibraryResultSet.exstractPersonName(primAssocPID, personNameStyle, dataBaseIndex);
				((HG0547UpdateEvent) pointEditEvent).setUpdateEventOwnerData(primAssocName);
			}

			return pointEditEvent;
		} catch (SQLException hbe) {
			//System.out.println(" HBWhereWhenHandler - activateEditEvent error: " + hbe.getMessage());
			throw new HBException(" HBWhereWhenHandler - activateEditEvent error: " + hbe.getMessage());
		}
	}

/**
 * activateEditEvent(HBProjectOpenData pointOpenProject, String eventName,
 * 						String roleName, String eventPerson, String sexCode)
 * @param pointOpenProject
 * @param eventName
 * @param roleName
 * @param eventPerson
 * @param sexCode
 * @return
 */
	public HG0547EditEvent activateEditEvent(HBProjectOpenData pointOpenProject, int eventNumber, int roleNumber,
											long eventPersonPID, int tableRow, String sexCode) {
		long eventPID;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		dateFormatSelect();
		try {
			pointPersonMannager = pointOpenProject.getPersonHandler();
			eventPID = pointPersonMannager.getEventPID(tableRow);
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, eventPID);
			pointEditEvent = new HG0547EditEvent(pointOpenProject, eventNumber, roleNumber, eventPID, null_RPID,sexCode);
			return pointEditEvent;
		} catch (HBException hbe) {
			System.out.println("HBWhereWhenHandler - activateEditEvent error: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * public HG0547EditEvent activateAddEvent(HBProjectOpenData pointOpenProject, int eventNumber, int roleNumber,
											 long eventPersonPID, String sexCode)
 * @param pointOpenProject
 * @param eventNumber
 * @param roleNumber
 * @param eventPersonPID
 * @param sexCode
 * @return
 */
	public HG0547EditEvent activateAddEvent(HBProjectOpenData pointOpenProject, int eventNumber, int roleNumber,
											long eventPersonPID, String sexCode) {
		long eventPID = 0;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		dateFormatSelect();
		try {
			pointPersonMannager = pointOpenProject.getPersonHandler();
			//eventPID = pointPersonMannager.getEventPID(tableRow);
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, eventPID);
			pointEditEvent = new HG0547AddEvent(pointOpenProject, eventNumber, roleNumber, sexCode);
			return pointEditEvent;
		} catch (HBException hbe) {
			System.out.println("HBWhereWhenHandler - activateEditEvent error: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * HG0552ManageEvent activateAddSelectedEvent(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 * @return
*/
	public HG0552ManageEvent activateAddSelectedEvent(HBProjectOpenData pointOpenProject, int selectedPartnerTableRow) {
		String namePerson = " No person";
		long eventPID = null_RPID;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		try {
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, eventPID);
			pointCreateEventRecord = new CreateEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointManageEvent = new HG0552ManageEvent(pointOpenProject, namePerson);
			pointManageEvent.setPartnerTableSelectedRow(selectedPartnerTableRow);
			return pointManageEvent;
		} catch (HBException hbe) {
			System.out.println("HBWhereWhenHandler - activateAddSelectedEvent error: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * HG0547EditEvent activateAddFixedEvent
 * @param pointOpenProject
 * @param eventNumber
 * @param roleNumber
 * @param eventPersonPID
 * @param sexCode
 * @return
 */
	public HG0547EditEvent activateAddFixedEvent(HBProjectOpenData pointOpenProject,
								int eventNumber, int roleNumber, long eventPersonPID, String sexCode) {

		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		pointPersonMannager = pointOpenProject.getPersonHandler();
		long eventPID = null_RPID;
		try {
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, eventPID);
			pointCreateEventRecord = new CreateEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEvent = new HG0547AddEvent(pointOpenProject, eventNumber, roleNumber, sexCode);
			return pointEditEvent;
		} catch (HBException hbe) {
			System.out.println(" HBWhereWhenHandler - activateAddDefinedEvent error: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * HG0547EditEvent activateAddPartnerEvent
 * @param pointOpenProject
 * @param eventName
 * @param roleName
 * @param eventPerson
 * @return
 * @throws HBException 
 */
	public HG0547EditEvent activateAddPartnerEvent(HBProjectOpenData pointOpenProject, int eventNumber, int roleNumber,
								long partnerTablePID, int partnerTableRow) {
		
		//System.out.println(" activateAddPartnerEventr - PID: " + partnerTablePID + "/" + eventNumber);
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		pointPersonMannager = pointOpenProject.getPersonHandler();
		int eventType = eventNumber;
		try {
			personNameStyle =  getNameStyleOutputCodes(nameStylesOutput, "N", dataBaseIndex);
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointEditEventRecord = new EditEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject, null_RPID);
			pointEditEvent = new HG0547PartnerEvent(pointOpenProject, partnerTableRow, eventType,
													roleNumber, partnerTablePID);
			return pointEditEvent;
		} catch (HBException hbe) {
			System.out.println(" HBWhereWhenHandler - activateAddPartnerEvent: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * public void deleteSingleEvent(long eventTablePID)
 * Delete event with dates
 * @param assocPersonRPID
 * @throws HBException
 */
	public void deleteSingleEvent(long eventTablePID) throws HBException {
		boolean committed = false;
		ResultSet eventTableRS;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", eventTable, "PID = " + eventTablePID);
		
	// Start transaction
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			eventTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(eventTableRS)) {
				System.out.println(" deleteSingleEvent ResultSet empty!");
				return;
			}
			eventTableRS.beforeFirst();
			while (eventTableRS.next() ) {
				long ownerPersonPID = eventTableRS.getLong("PRIM_ASSOC_RPID");
				int eventType = eventTableRS.getInt("EVNT_TYPE");
				if (eventType == birthEventType) {
					removePersonData(ownerPersonPID, true, false);
				}
				if (eventType == deathEventType) {
					removePersonData(ownerPersonPID, false, true);
				}
				eventTableRS.deleteRow();
				if (HGlobal.DEBUG) {
					System.out.println(" HBWhereWhenHandler - deleted event PID: " + eventTablePID);
				}
			}
			eventTableRS.close();

		// Delete the assoc persons for this event
			deleteAssocEvents(eventTablePID);

		// Delete the citations for this event
			deleteCitationEvents(eventTablePID, "T450");

		// End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;

		// Reload Result Set for person and names
			pointOpenProject.reloadT401Persons();
			pointOpenProject.reloadT402Names();

		// Reset Person Select
			pointOpenProject.getPersonHandler().resetPersonSelect();

		} catch (SQLException | HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - deleteSingleEvent:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException(" ERROR HBWhereWhenHandler - deleteSingleEvent: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - deleteSingleEvent:  ", committed, dataBaseIndex);
		}
	}

/**
 * 	public void deleteAssociateCitation(long eventTablePID,
							Vector<Long> associatesAddedList,
							Vector<Long> citationAddedList) throws HBException
 * @param eventTablePID
 * @param associatesAddedList
 * @param citationAddedList
 * @throws HBException
 */
	public void deleteAssociateCitation(long eventTablePID,
							Vector<Long> associatesAddedList,
							Vector<Long> citationAddedList) throws HBException {
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		boolean committed = false;
		// Start transaction
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
		// Delete the assoc persons for this event
			if (associatesAddedList.size() > 0) deleteAddedAssocs(eventTablePID, associatesAddedList);

		// Delete the citations for this event
			if (citationAddedList.size() > 0) deleteAddedCitations(eventTablePID, "T450", citationAddedList);

		// End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;

		// Reload Result Set for person and names
			pointOpenProject.reloadT401Persons();
			pointOpenProject.reloadT402Names();

		// Reset Person Select
			pointOpenProject.getPersonHandler().resetPersonSelect();

		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - deleteAssocCitation:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - deleteAssocCitation: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - deleteAssocCitation:  ", committed, dataBaseIndex);
		}
	}
	
/**
 * private void deleteAddedAssocs(long eventTablePID, Vector<Long> associatesAddedList)
 * @param eventTablePID
 * @param associatesAddedList
 * @throws HBException
 */
	private void deleteAddedAssocs(long eventTablePID, Vector<Long> associatesAddedList) throws HBException {
		ResultSet assocTableRS;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", eventAssocTable, "EVNT_RPID = " + eventTablePID);
		try {
			assocTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(assocTableRS)) {
				return;
			}
			assocTableRS.beforeFirst();
			while (assocTableRS.next() ) {
				for (int j = 0; j < associatesAddedList.size(); j++ ) {
					long addedAssociatePID = associatesAddedList.get(j);
					if (assocTableRS.getLong("PID") == associatesAddedList.get(j)) {
						if (HGlobal.DEBUG)
							System.out.print("Associate PID:  " + addedAssociatePID);
						assocTableRS.deleteRow();
					}
				}
			}
			assocTableRS.close();
		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - deleteAddedAssocs : " + sqle.getMessage());
		}
	}

/**
 * private void deleteAddedCitations(long eventTablePID, String tableName, Vector<Long> citationsAddedList)
 * @param eventTablePID
 * @param tableName
 * @param citationsAddedList
 * @throws HBException
 */
	private void deleteAddedCitations(long eventTablePID, String tableName, Vector<Long> citationsAddedList) throws HBException {
		ResultSet citationTableRS;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", citationTable, "CITED_RPID = " + eventTablePID
				+ " AND OWNER_TYPE = '" + tableName + "'");
		try {
			citationTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(citationTableRS)) {
				return;
			}
			citationTableRS.beforeFirst();
			while (citationTableRS.next() ) {
				for (int j = 0; j < citationsAddedList.size(); j++ ) {
					long addedCitationPID = citationsAddedList.get(j);
					if (citationTableRS.getLong("PID") == citationsAddedList.get(j)) {
						if (HGlobal.DEBUG)
							System.out.print("Associate PID:  " + addedCitationPID);
						citationTableRS.deleteRow();
					}
				}
			}
			citationTableRS.close();
		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - deleteAddedCitations : " + sqle.getMessage());
		}
	}

/**
 * removePersonData(long personPID, boolean deleteBirth, boolean deleteDeath)
 * @param personPID
 * @param deleteBirth
 * @param deleteDeath
 * @throws HBException
 * @throws SQLException
 */
	public void removePersonData(long personPID, boolean deleteBirth, boolean deleteDeath)
									throws SQLException, HBException {
		String selectString;
		ResultSet personTableRS;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectString = setSelectSQL("*", personTable, "PID = " + personPID);
		personTableRS = requestTableData(selectString, dataBaseIndex);
		if (isResultSetEmpty(personTableRS)) {
			return;
		}
	// Continue remove data
		personTableRS.first();
		if (deleteBirth) {
			deleteHdate(personTableRS.getLong(personHDateBirthField));
			personTableRS.updateLong(personHDateBirthField, null_RPID);
			personTableRS.updateLong(personLocnBirthField, null_RPID);
		}
		if (deleteDeath) {
			deleteHdate(personTableRS.getLong(personHdateDeathField));
			personTableRS.updateLong(personHdateDeathField, null_RPID);
			personTableRS.updateLong(personLocnDeathField, null_RPID);
		}
		personTableRS.updateRow();
		personTableRS.close();
	}

/**
 * deleteHdate(long hdatePID)
 * @param hdatePID
 * @throws HBException
 */
	public void deleteHdate(long hdatePID) throws HBException {
		String selectString;
		ResultSet hdateTableRS;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectString = setSelectSQL("*", dateTable, "PID = " + hdatePID);
		hdateTableRS = requestTableData(selectString, dataBaseIndex);
		try {
			if (isResultSetEmpty(hdateTableRS)) {
				return;
			}
		// Continue delete Hdate
			hdateTableRS.first();
			hdateTableRS.deleteRow();
			hdateTableRS.close();
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler - deleteHdate: " + sqle.getMessage());
		}
	}

/**
 * activateManageLocation called from main
 * @param pointOpenProject
 * @return int errorCode
 */
	public int activateManageLocation(HBProjectOpenData pointOpenProject) {
		if (HGlobal.DEBUG) {
			System.out.println(" Main menu initiate - activateManageLocation");
		}
		int errorCode = 0;
		try {
			String windowId = "50800";
			long locationTablePID = pointOpenProject.pointGuiData.getTableViewPointPID(windowId);
			if (locationTablePID != null_RPID) {
				errorCode = initiateManageLocation(pointOpenProject, locationTablePID, windowId);
				if (HGlobal.DEBUG)
				 {
					System.out.println(" Main activateManageLocation: "  //$NON-NLS-1$
							+ pointOpenProject.getProjectName()
								+ " ID: " + windowId);	 //$NON-NLS-1$
				}
				return errorCode;
			}
			// Find the PID for first location in table
					long firstLocationPID = firstRowPID(locationTable, pointOpenProject);
					int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();

			// Test if first location PID have location data

					if (locationNameStyle == null)
					 {
						tableControlInitLocation(pointOpenProject); // Initiate locationNameStyle
					}

					String [] locationNameElements = pointLibraryResultSet.
							selectLocationNameElements(firstLocationPID, locationNameStyle, dataBaseIndex);

					if (locationNameElements == null) {
						firstLocationPID = firstLocationPID + 1;
					}

					if (HGlobal.DEBUG) {
						System.out.println(" Main activateManageLocation - next location PID: " + firstLocationPID + " have data!");
					}

					errorCode = initiateManageLocation(pointOpenProject, firstLocationPID, windowId);

			// Set table PID for first location
					pointOpenProject.pointGuiData.setTableViewPointPID(windowId,firstLocationPID);

		} catch (HBException hbe) {
			if (HGlobal.DEBUG)
			 {
				System.out.println("Main Manage Location error:\n" + hbe.getMessage()); //$NON-NLS-1$
			}
		// Temp error message waiting for NLS implementation
			JOptionPane.showMessageDialog(null,	"Main Manage Location error:\n"
					+ hbe.getMessage(),"Manage Location",JOptionPane.INFORMATION_MESSAGE);
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("Error: Manage Location error: " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			return 1;
		}
		return 0;
	}

/**
 * initiateManageLocation(HBProjectOpenData pointOpenProject,long locationTablePID ,String screenId)
 * @param pointOpenProject
 * @param locationTablePID
 * @param screenId
 * @return int errorCode
 */
	public int initiateManageLocation(HBProjectOpenData pointOpenProject
							,long locationTablePID
							,String screenID) {

		//String screenID = HG0508ManageLocation.screenID;
		int errorCode;
		HG0508ManageLocation manageLocationScreen;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();

		if (HGlobal.DEBUG)
			System.out.println(" InitiateManageLocation - Location table PID: " + locationTablePID);

	// find pointer to Location Manager for each project
		manageLocationScreen = pointOpenProject.getManageLocationPointer();

	// Close and Dispose HG0508ManageLocation window if already created
		if (manageLocationScreen != null) {
			pointOpenProject.closeStatusScreen(screenID);

	    // Set frame size in GUI data
			Dimension frameSize = manageLocationScreen.getSize();
			pointOpenProject.setSizeScreen(screenID,frameSize);

		// Set position	in GUI data
			Point position = manageLocationScreen.getLocation();
			pointOpenProject.setPositionScreen(screenID,position);

		// Set class name in GUI configuration data
			pointOpenProject.setClassName(screenID,"HG0508ManageLocation"); //$NON-NLS-1$

		// Mark the screen as closed in T302 and remove open screeen
			pointOpenProject.closeStatusScreen(screenID);

		// Close screen
			manageLocationScreen.dispose();

		} else if (HGlobal.DEBUG) {
			System.out.println( "Location Manager exists - PID: " + locationTablePID);
		}

		try {
	    // Set up date translation
			dateFormatSelect();
			setUpDateTranslation();

		// Load data from database(dataBaseIndex) for location data
			pointManageLocationData = new ManageLocationNameData(pointDBlayer, dataBaseIndex, pointOpenProject);
			pointManageLocationData.setNameStyleIndex(getDefaultIndex());

		// Mod 17.11.2024
			long locationNamePID = pointManageLocationData.findLocationNameTablePID(locationTablePID);
			//errorCode = pointManageLocationData.updateManageLocationNameTable(locationTablePID);
			errorCode = pointManageLocationData.updateManageLocationNameTable(locationNamePID, false);
			errorCode = pointManageLocationData.initiateImageExhibits(locationTablePID);

		// Select date format
			dateFormatSelect();

			if (HGlobal.DEBUG) {
				System.out.println(" Dateformat: " + dateFormatIndex + " / " + HGlobal.dateFormat);
			}

			HG0401HREMain.mainFrame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
			manageLocationScreen = new HG0508ManageLocation(this, pointOpenProject, screenID, locationTablePID);

		// store pointer to LocationManager for each project
			pointOpenProject.setManageLocationPointer(manageLocationScreen);

		// Set size for frame
			//Dimension frameSize = pointOpenProject.pointGuiData.getFrameSize(manageLocationScreen.screenID);
			Dimension frameSize = pointOpenProject.pointGuiData.getFrameSize(screenID);
			if (frameSize != null) {
				manageLocationScreen.setSize(frameSize);
			}

		// Set location for frame
			//Point location = pointOpenProject.pointGuiData.getFramePosition(manageLocationScreen.screenID);
			Point location = pointOpenProject.pointGuiData.getFramePosition(screenID);
			if (location == null) {
		// Sets screen top-left corner relative to parent window
				manageLocationScreen.setLocation(50,50);
				  if (HGlobal.DEBUG) {
					//System.out.println(" initiateManageLocation - initiate location: " + manageLocationScreen.screenID);
				  	  System.out.println(" initiateManageLocation - initiate location: " + screenID);
				}
			} else {
				 manageLocationScreen.setLocation(location);
				 if (HGlobal.DEBUG) {
					//System.out.println(" initiateManageLocation - reset location: " + manageLocationScreen.screenID);
				    System.out.println(" initiateManageLocation - reset location: " + screenID);
				}
			}

		// Set visible PID in GUI config
			pointOpenProject.pointGuiData.setTableViewPointPID(screenID, locationTablePID);

		  	manageLocationScreen.toFront();
		  	HG0401HREMain.mainFrame.setCursor(Cursor.getDefaultCursor());

	// Mark the window as open in the T302 table
		  	pointOpenProject.pointGuiData.setOpenStatus(screenID,
		  				pointOpenProject.pointT302_GUI_CONFIG,true);

	// Set class name in GUI config data
		  	//pointOpenProject.setClassName(manageLocationScreen.screenID, manageLocationScreen.getClassName());
			pointOpenProject.setClassName(screenID, manageLocationScreen.getClassName());

	// register the open screen on HBOpenprojectData
		  	pointOpenProject.registerOpenScreen(manageLocationScreen);
		  		if (HGlobal.DEBUG) {
					System.out.println(" initiateManageLocation: " + manageLocationScreen.getClassName() + " Errorcode: " + errorCode);
				}

		  	return errorCode;

		} catch (HBException hbe) {
			if (HGlobal.DEBUG) {
				System.out.println(" Initiate ManagePerson error: \n" + hbe.getMessage());
			}

		// Temp error message waiting for NLS implementation
			JOptionPane.showMessageDialog(null,	" Initiate ManagePerson error:\n"
					+ hbe.getMessage(),"Manage Person",JOptionPane.INFORMATION_MESSAGE);
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("Error: Initiate ManagePerson error: " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			return 2;
		}
	}

/**
 * activateLocationNameStyel(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 * @return
 */
	public HG0526ManageLocationNameStyles  activateLocationNameStyle(HBProjectOpenData pointOpenProject) {
		HG0526ManageLocationNameStyles locnStyleScreen;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		pointNameStyleManager =  new HBNameStyleManager(pointDBlayer, dataBaseIndex, "Location ");
		try {
			pointNameStyleManager.updateStyleTable("P", nameStyles, nameElementsDefined);
			locnStyleScreen = new HG0526ManageLocationNameStyles(pointOpenProject, pointNameStyleManager);
			return locnStyleScreen;
		} catch (HBException hbe) {
			System.out.println("HBWhereWhen - activateLocationNameStyle: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}

/**
 * createEventManager(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 * @return
 * @throws HBException
 */
	public HG0552ManageEvent createEventManager(HBProjectOpenData pointOpenProject) throws HBException {
		//String eventName = null, roleName = null, eventPerson = null;
		//HBEventRoleManager pointEventRoleManager = null;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		CreateEventRecord  pointEventManager = new CreateEventRecord(pointDBlayer, dataBaseIndex,
																pointOpenProject);
		pointEventManager.editEventData();
		HG0552ManageEvent addEventScreen = new HG0552ManageEvent(pointOpenProject, "");
		return addEventScreen;
	}

/**
 * editEventManager(HBProjectOpenData pointOpenProject)
 * @param pointOpenProject
 * @return
 * @throws HBException
 */
	public HG0547EditEvent editEventManager(HBProjectOpenData pointOpenProject, int tableRow) throws HBException {
		int eventNumber = 1001, roleNumber = 1;
		String sexCode = "U";
		pointPersonMannager = pointOpenProject.getPersonHandler();
		long eventPID = pointPersonMannager.getEventPID(tableRow);

		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		CreateEventRecord  pointEventManager = new CreateEventRecord(pointDBlayer, dataBaseIndex,
																pointOpenProject);
		pointEventManager.editEventData();
		HG0547EditEvent editEventScreen = new HG0547EditEvent(pointOpenProject, eventNumber, roleNumber,
												eventPID, null_RPID, sexCode);
		return editEventScreen;
	}

/**
 * class LocationEventList only for DDLv20b and v21a
  * @author Nils Tolleshaug
  * @version v0.00.0025
  * @since 2020-11-01
  */
	 public class LocationEventList {

		ArrayList<EventData> eventDatalist;
		String[] placeData;
		long locationTablePID;

/**
 * Constructor GenealogyData
 */
		public LocationEventList(String[] placeData, long locationTablePID) {
			this.placeData = placeData;
			this.locationTablePID = locationTablePID;
			eventDatalist = new ArrayList<>() ;
		}

 /**
  * SET methods
  */
		public void addEventToList(EventData eventData) {
			eventDatalist.add(eventData);
		}

 /**
  * GET methods
  * @return
  */
		public Iterator<EventData> getEventListID() {
			return eventDatalist.iterator();
		}

		public int getEventRows() {
			return eventDatalist.size();
		}

	   	public String[] getPlaceData() {
			return placeData;
		}

	   	public long getLocationTablePID() {
	   		return locationTablePID;
	   	}

	} // End LocationEventList

/**
  * class EventData Only for DDLv20b and v21a
  * @author NTo
  * @version v0.00.0025
  * @since 2020-11-05
  */
	 class EventData {
		long eventPID;
		long primPersionPID;
		long secPersionPID;
		long eventDate;
		private String eventType;
		private String eventName;

/**
 * EventData(long eventPID, String[] placeData)
 * @param eventPID
 * @param PlaceData
 */
		public EventData(long eventPID) {
			this.eventPID = eventPID;
		}

 /**
  * GET methods
  * @return
  */
		public void setEventName(String evName) {
			eventName = evName;
	   	}

	   	public long getEventID() {
	   		return eventPID;
	   	}

	   	public String getEventTyoe() {
	   		return eventType;
	   	}

	   	public String getEventName() {
	   		return eventName;
	   	}

	   	public long getEventDate() {
	   		return eventDate;
	   	}

	   	public long getPrimPersonPID() {
	   		return primPersionPID;
	   	}

	   	public long getSecPersonPID() {
	   		return secPersionPID;
	   	}
	 } // End EventData

 /**
  * class EventData - Only for DDLv21c
  * @author NTo
  * @version v0.00.0027
  * @since 2022-01-05
  */
	class LocationTableData {
		long locationTablePID;
		int visibleId;
		long bestImageRPID;
		String[] nameElements;

		public LocationTableData(long locationTablePID, int visibleId, String[] nameElements, long bestImageRPID) {
			this.locationTablePID = locationTablePID;
			this.nameElements = nameElements;
			this.visibleId = visibleId;
			this.bestImageRPID = bestImageRPID;
		}

	   	public String[] getPlaceData() {
			return nameElements;
	   	}

	   	public long getLocationTablePID() {
	   		return locationTablePID;
	   	}

	   	public int getVisibleId() {
	   		return visibleId;
	   	}

	   	public long getBestImagePID() {
	   		return bestImageRPID;
	   	}
	}

} // End Class HBWhereWhenHandler


/**
 * class ManageLocationNameData
 * @author NTo
 * @version v0.01.0027
 * @since 2022-08-02
 */
class ManageLocationNameData extends HBBusinessLayer {
	int dataBaseIndex;

	long proOffset = 1000000000000000L;
	long null_RPID  = 1999999999999999L;
	protected HBMediaHandler pointMediaHandler = null;
	HREmemo pointHREmemo;

	Object[][] nameElementTable;
	String[] locationHeaderData;
	long locationNamePID = null_RPID; // Stores the current location Name PID
	String[] locnHeaderData;

	boolean allElements = true;
	boolean hiddenElements = false;
	int numberHidden = 0;
	// Type of exhibit
	int locationImage = 2;

	int nameStyleIndex = 0;
	String selectedStyle = "";
	int defaultStyleIndex = 0;

	//String[] nameStyleAndDates = new String[3];
	String[] nameStyleAndDates = {"","",""};
	long[] nameStylePID;
	ResultSet locationNameResultSet, locationNameRS;
	long memoElementPID, nextHREMemoPID;
	String memoElement;

	String[] nameStyleNames;
	String[] nameStyleText;
	String[] nameStyleCodeString;
	String[] nameStyleDescriptionString;
	boolean[] isDefaultNameStyle;
	boolean[] isTmgNameStyle;
	//-------------------------------
	String[] nameElementData;
	String[] nameElementDescription;

	String[] nameStyleElementCodes;
	String[][] personNameElementsData;

	ResultSet nameStyleTable;
	ResultSet nameElementRSet;
	HashMap<String,String> elementCodeMap = new HashMap<>();
	HashMap<String,String> tmgCodeMap = new HashMap<>();
	HashMap<String,String> locationNameChanges;

/**
 * GUI methods for interface to manager
 */
	public int getDefaultIndex() {
		return defaultStyleIndex;
	}

	public void setNameStyleIndex(int index) {
		nameStyleIndex = index;
	}

	public String[] getAvailableStyles() {
		return nameStyleNames;
	}

	public Object[][] getNameElementTable() {
		return nameElementTable;
	}

	public String[] getTableHeader() {
		return locationHeaderData;
	}

	public String[] getNameData()  {
		return nameStyleAndDates;
	}

/**
 * Constructor 	ManageLocationData
 * @param pointDBlayer
 * @param dataBaseIndex
 * @param hdataLabels
 * @throws HBException
 */
	public ManageLocationNameData(HDDatabaseLayer pointDBlayer, int dataBaseIndex,
							HBProjectOpenData pointOpenProject) throws HBException {
		super();
		this.pointDBlayer = pointDBlayer;
		this.dataBaseIndex = dataBaseIndex;
      	setUpDateTranslation();
      	dateFormatSelect();
		setNameStyleTable();
		getAllNameStyleElements(HGlobal.dataLanguage);
		locationHeaderData = setTranslatedData("50800","1", false);
		locationNameChanges = new HashMap<String,String>();
		pointMediaHandler = pointOpenProject.getMediaHandler();
		pointHREmemo = pointOpenProject.getHREmemo();
	}

/**
 * initiateImageExhibits(long selectLocationPID)
 * @param selectLocationPID
 * @return
 */
	public int initiateImageExhibits(long selectLocationPID) {
		int errorCode = 0;
		try {
			errorCode = pointMediaHandler.getAllExhibitImage(selectLocationPID,
															locationImage, dataBaseIndex);
			if (errorCode > 1) {
				System.out.println(" HBWhereWhenHandler - initiateImageExhibits, Image error PID: " + selectLocationPID);
			}
			return errorCode;
		} catch (HBException hbe) {
			System.out.println(" HBWhereWhenHandler - exhibittable, Image error PID: "
						+ selectLocationPID + "" + hbe.getMessage());
			hbe.printStackTrace();
			return errorCode;
		}
	}

/**
 * setNameStyleTable()
 */
	public void setNameStyleTable()   {
		int index = 0;
		try {
			nameStyleTable = pointLibraryResultSet.getNameStylesTable(nameStyles, "P",dataBaseIndex);
			nameStyleTable.last();
			int rows = nameStyleTable.getRow();
			nameStylePID = new long[rows];
			isDefaultNameStyle = new boolean[rows];
			isTmgNameStyle = new boolean[rows];
			nameStyleNames = new String[rows];
			nameStyleText = new String[rows];
			nameStyleCodeString = new String[rows];
			nameStyleDescriptionString = new String[rows];

			nameStyleTable.beforeFirst();
			while (nameStyleTable.next()) {
				nameStylePID[index] = nameStyleTable.getLong("PID");
				isDefaultNameStyle[index] = nameStyleTable.getBoolean("IS_DEFAULT");
				isTmgNameStyle[index] = nameStyleTable.getBoolean("IS_TMG");
				nameStyleNames[index] = nameStyleTable.getString("NAME_STYLE");
				nameStyleText[index] = nameStyleTable.getString("NAME_STYLE_DESC");
				nameStyleCodeString[index] = nameStyleTable.getString("ELEMNT_CODES");
				nameStyleDescriptionString[index] = nameStyleTable.getString("ELEMNT_NAMES");

				if (isDefaultNameStyle[index]) {
					defaultStyleIndex = index;
					selectedStyle = nameStyleNames[index];
				}

				if (HGlobal.DEBUG) {
					System.out.println(" Style descriptions " +  nameStyleNames[index]
							+ " = " + nameStyleDescriptionString[index]);
				}
				index++;
			}
		} catch (SQLException | HBException hbe) {
			if (HGlobal.DEBUG) {
				System.out.println("HBWhereWhenHandler - updateLocationStyleTable: " + hbe.getMessage());
			}
			if (HGlobal.DEBUG) {
				hbe.printStackTrace();
			}
			errorMessage("Name Mnangement \n" + hbe.getMessage());
		}
	}

/**
 * getAllNameStyleElements()
 * @throws HBException
 */
	public void getAllNameStyleElements(String dataLanguage) throws HBException {
		ResultSet nameStyleElements;
		try {
			nameStyleElements = pointLibraryResultSet.getNameStyleElements(nameElementsDefined, "P", dataLanguage, dataBaseIndex);
			nameStyleElements.first();
			String elementCodes = nameStyleElements.getString("ELEMNT_CODES");
			String elementDescription = nameStyleElements.getString("ELEMNT_NAMES");
			nameElementData = elementCodes.split("\\|");
			nameElementDescription = elementDescription.split("\\|");
			for (int i = 0; i < nameElementDescription.length; i++) {
				//Set up index to name element description with key name element code
				if (HGlobal.DEBUG) {
					System.out.println(" " + i + " element "
							   + nameElementData[i] + "/" + nameElementDescription[i]);
				}
				elementCodeMap.put(nameElementData[i],nameElementDescription[i]);
			}
		} catch (SQLException sqle) {
			if (HGlobal.DEBUG) {
				System.out.println("HBWhereWhenHandler - getAllNameStyleElements(): " + sqle.getMessage());
			}
			if (HGlobal.DEBUG) {
				sqle.printStackTrace();
			}
			throw new HBException("HBWhereWhenHandler - getAllNameStyleElements(): " + sqle.getMessage());
		}
	}

/**
 * findLocationNameTablePID(long locationTablePID)
 * @param locationTablePID
 * @return
 * @throws HBException
 */
	public long findLocationNameTablePID(long locationTablePID) throws HBException  {
		long locationNamePID;
		String selectString = setSelectSQL("*", locationNameTable, "OWNER_RPID = " + locationTablePID);
		ResultSet locationNameResultSet = requestTableData(selectString, dataBaseIndex);
		try {
			if (isResultSetEmpty(locationNameResultSet)) return null_RPID;
			locationNameResultSet.first();
			locationNamePID = locationNameResultSet.getLong("PID");
			return locationNamePID;
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler - findLocationNameTablePID: " + sqle.getMessage());
		}
	}

/**
 * updateManagePersonNameTable() called from Location Name Manager Show hidden
 * @return
 * @throws HBException
 * @throws
 */
	public int updateManageLocationNameTable() throws HBException  {
		hiddenElements = true;
		return updateManageLocationNameTable(locationNamePID, false);
	}
/**
 * updateManagePersonNameTable
 * @param locationNamePID
 * @return
 * @throws HBException
 */
	public int updateManageLocationNameTable(long locNamePID, boolean copyRepository) throws HBException  {
		this.locationNamePID = locNamePID;
		int errorCode = 0;
		String[] personNameStyleDestriptions;

		//setNameStyleTable(); // Test  31.10-2025

    	nameStyleElementCodes = nameStyleCodeString[nameStyleIndex].split("\\|");
      	personNameElementsData = updateRecordedNameData(locationNamePID, copyRepository); // Mod 5.12.2025 NTo

      	exstractStyleAndDates(locationNamePID);

		if (isTmgNameStyle[nameStyleIndex]) {
		      	personNameStyleDestriptions = nameStyleDescriptionString[nameStyleIndex].split("\\|");
		    // Set up list of descriptions for TMG US standard Name style - second style in list
		      	String [] standardUSstyleDestriptions = nameStyleDescriptionString[1].split("\\|");
		      	for (int i = 0; i < personNameStyleDestriptions.length; i++)
					tmgCodeMap.put(nameStyleElementCodes[i], standardUSstyleDestriptions[i]);

		} else {
			personNameStyleDestriptions = new String[personNameElementsData.length];
			for (int i = 0; i < personNameElementsData.length; i++) {
				personNameStyleDestriptions[i] = elementCodeMap.get(personNameElementsData[i][0]);
			}
		}
      	updateNameElementGUItable(hiddenElements, personNameStyleDestriptions, nameStyleElementCodes);
		return errorCode;
	}

/**
 * detectHiddenElements()
 * @return
 */
	protected boolean detectHiddenElements() {
		numberHidden = 0;
		hiddenElements = false; // Reset flag for show hidden elements
		boolean hidden = false;
		for (String[] element : personNameElementsData) {
			for (String nameStyleElementCode : nameStyleElementCodes) {
				if (element[0].equals(nameStyleElementCode)) {
					//System.out.println(" Hidden: " + personNameElementsData[i][0] + "/" + nameStyleElementCodes[j]);
					hidden = false;
					break;
				}
				hidden = true;
			}
			if (hidden) {
				numberHidden++;
			}
		}
		return hidden;
	}

/**
 * exstractStyleAndDates(long locationNamePID)
 * @param locationNamePID
 * @throws HBException
 */
	private void exstractStyleAndDates(long locationNamePID) throws HBException {
		long nameStyleRPID = null_RPID, startRPID, endRPID;
		//System.out.println(" exstractStyleAndDates location name PID: " + locationNamePID);
		String selectString = setSelectSQL("*", locationNameTable, "PID = " + locationNamePID);
		locationNameResultSet = requestTableData(selectString, dataBaseIndex);
		nameStyleAndDates[0] = "  No selection!"; // Name style
		nameStyleAndDates[1] = "  "; // Start HDate
		nameStyleAndDates[2] = "  "; // End Hdate
		try {
			locationNameResultSet.last();
			//System.out.println(" Location name table rows: " + locationNameResultSet.getRow());
			if (locationNameResultSet.getRow() == 0) return;
			locationNameResultSet.first();
			nameStyleRPID = locationNameResultSet.getLong("NAME_STYLE_RPID");
			nameStyleTable.last();
			//System.out.println(" Name style table rows: " + nameStyleTable.getRow());
			nameStyleTable.beforeFirst();
			while (nameStyleTable.next()) {
				if (nameStyleRPID == nameStyleTable.getLong("PID")) {
					nameStyleAndDates[0] = nameStyleTable.getString("NAME_STYLE").trim();
				}
			}
			//System.out.println(" Location name style PID: " + nameStyleRPID + "/" + nameStyleAndDates[0] + "/");
			startRPID = locationNameResultSet.getLong("START_HDATE_RPID");
			endRPID = locationNameResultSet.getLong("END_HDATE_RPID");

			if (startRPID != null_RPID) {
				nameStyleAndDates[1] = pointLibraryResultSet.exstractDate(startRPID, dataBaseIndex);
			}
			if (endRPID != null_RPID) {
				nameStyleAndDates[2] = pointLibraryResultSet.exstractDate(endRPID, dataBaseIndex);
			}

		} catch (SQLException hbe) {
			throw new HBException("ManagePersonNameData - updateStyleAndDates: " + hbe.getMessage());
		}
	}

/**
 * createNameDates(boolean update, long nameTablePID)
 * @param update
 * @param nameTablePID
 * @throws HBException
 */
	public void createLocationNameDates(boolean update, long locationNameTablePID, String dateField, Object[] locationDateData) throws HBException {
		ResultSet locationNameTableRS;
		String selectString;
		long locationNameHdatePID;
		//System.out.println(" createNameDates: " + update + "/" + dateField + "/" + nameDateData[0]);
		try {
			selectString = setSelectSQL("*", locationNameTable, " PID = " + locationNameTablePID);
			locationNameTableRS = requestTableData(selectString, dataBaseIndex);
			locationNameTableRS.first();
			locationNameHdatePID = locationNameTableRS.getLong(dateField);
			if (update) {
		// Convert to Hdate format and update record
				if (locationNameHdatePID == null_RPID) {
					locationNameHdatePID = addDateRecord(locationDateData);
				}
				else {
					updateDateRecord(locationDateData, locationNameHdatePID);
		// Convert to Hdate format and add new record
				}
			} else {
				locationNameHdatePID = addDateRecord(locationDateData);
			}

		// Update the event record hdate
			locationNameTableRS.first();
			locationNameTableRS.updateLong(dateField, locationNameHdatePID);
			locationNameTableRS.updateRow();
			locationNameTableRS.close();
		} catch (SQLException sqle) {
			System.out.println(" HBWhereWhenHandler - createLocationNameDates(): " + sqle.getMessage());
			sqle.printStackTrace();
			throw new HBException(" BWhereWhenHandler - createLocationNameDates(): " + sqle.getMessage());
		}
	}

/**
 * updateDateRecord(Object[] nameDateData, long nameHdatePID)
 * @param indexEventType
 * @param newTMGdate
 * @throws HBException
 */
	private void updateDateRecord(Object[] nameDateData, long nameHdatePID) throws HBException {
		String selectString;
		ResultSet hreDateResultSet;
		if (HGlobal.DEBUG) {
			System.out.println(" HBPersonHandler - updateDateRecord: " + nameDateData[0]);
		}

		selectString = setSelectSQL("*", dateTable, "PID = " + nameHdatePID);
		hreDateResultSet = requestTableData(selectString, dataBaseIndex);
		try {
			hreDateResultSet.first();
		} catch (SQLException sqle) {
			System.out.println(" HBPersonHandler - updateDateRecord: " + sqle.getMessage());
			sqle.printStackTrace();
			throw new HBException("  HBPersonHandler - updateDateRecord: " + sqle.getMessage());
		}
		HdateInput.updateT170_HDATES(hreDateResultSet, nameDateData);
	}

/**
 * addDateRecord(Object[] nameDateData)
 * @param indexEventType
 * @param newTMGdate
 * @throws HBException
 */
	private long addDateRecord(Object[] nameDateData) throws HBException {
		String selectString;
		long nextHdatePID;
		ResultSet hreDateResultSet;
		if (HGlobal.DEBUG) {
			System.out.println(" HBPersonHandler - addDateRecord: " + nameDateData[0]);
		}
		nextHdatePID = lastRowPID(dateTable, dataBaseIndex) + 1;
		selectString = setSelectSQL("*", dateTable, "");
		hreDateResultSet = requestTableData(selectString, dataBaseIndex);
		HdateInput.addT170_HDATES(hreDateResultSet, nextHdatePID, nameDateData);
		return nextHdatePID;
	}

/**
 * updateStoredNameStyle(int selectIndex, long personNamePID)
 * @param selectIndex
 * @param locationNamePID
 * @throws HBException
 */
	public void updateStoredNameStyle(int selectIndex, long locationNamePID) throws HBException {
		long selectedNameStylePID = nameStylePID[selectIndex];
		String selectString = setSelectSQL("*", locationNameTable, "PID = " + locationNamePID);
		ResultSet personNameTable = requestTableData(selectString, dataBaseIndex);
		try {
			personNameTable.first();
			personNameTable.updateLong("NAME_STYLE_RPID", selectedNameStylePID);
			personNameTable.updateRow();
			personNameTable.close();
		} catch (SQLException hbe) {
			throw new HBException("HBPersonHandler - updateStoredNameStyle: " + hbe.getMessage());
		}
	}

/**
 * updateRecordedNameData
 * @param locationNamePID
 * @return
 * @throws HBException
 */
	private String[][] updateRecordedNameData(long locationNamePID, boolean copyRepository) throws HBException {

		String selectString;
		//ResultSet nameElementTable;
		int rowIndex = 0;
		try {
			selectString = setSelectSQL("*", locationNameElementTable,"OWNER_RPID = " + locationNamePID);
			nameElementRSet = requestTableData(selectString, dataBaseIndex);
			nameElementRSet.last();
			int rows = nameElementRSet.getRow();
			String[][] tableData = new String[rows][2];
			nameElementRSet.beforeFirst();
			while (nameElementRSet.next()) {
				tableData[rowIndex][0] = nameElementRSet.getString("ELEMNT_CODE").trim();
				tableData[rowIndex][1] = nameElementRSet.getString("NAME_DATA").trim();
			// modified 5.12.2025 NTo
				if (copyRepository) addToNameChangeList(tableData[rowIndex][0],tableData[rowIndex][1]);
				rowIndex++;
			}

			return tableData;
		} catch (HBException | SQLException hbe) {
			errorMessage("Name Mnanagement \n" + hbe.getMessage());
			throw new HBException("Name Mnanagement error\n" + hbe.getMessage());
		}
	}

/**
 * updateNameElementGUItable
 * @param showHiddenElements
 * @param nameStyleElementsDestriptions
 * @param nameStyleElementCodes
 */
	private void updateNameElementGUItable(boolean showHiddenElements,
											String[] nameStyleElementsDestriptions,
										    String[] nameStyleElementCodes) {

		if (showHiddenElements) {
			boolean hidden = false;
			int index = 0;
			detectHiddenElements();
			nameElementTable = new Object[numberHidden][2];
			for (String[] element : personNameElementsData) {
				for (String nameStyleElementCode : nameStyleElementCodes) {
					if (element[0].equals(nameStyleElementCode)) {
						//System.out.println(" Hidden: " + personNameElementsData[i][0] + "/" + nameStyleElementCodes[j]);
						hidden = false;
						break;
					}
					hidden = true;
				}
				if (hidden) {
					if (isTmgNameStyle[nameStyleIndex]) {
						nameElementTable[index][0] = tmgCodeMap.get(element[0]);
					} else {
						nameElementTable[index][0] = elementCodeMap.get(element[0]);
					}

					nameElementTable[index][1] = element[1];
					index++;
				}
			}
		} else {
			if (!isTmgNameStyle[nameStyleIndex]) {
				nameElementTable = new Object[nameStyleElementCodes.length][2];
				for (int i = 0; i < nameStyleElementCodes.length; i++) {
					nameElementTable[i][0] = elementCodeMap.get(nameStyleElementCodes[i]);
					for (String[] element : personNameElementsData) {
						if (element[0].equals(nameStyleElementCodes[i])) {
							nameElementTable[i][1] = element[1];
						}
					}
				}
			} else {
				nameElementTable = new Object[nameStyleElementCodes.length][2];
				for (int i = 0; i < nameStyleElementCodes.length; i++) {
					nameElementTable[i][0] = nameStyleElementsDestriptions[i];
					for (String[] element : personNameElementsData) {
						if (element[0].equals(nameStyleElementCodes[i])) {
							nameElementTable[i][1] = element[1];
						}
					}
				}
			}
		}
	}

/**
 * addToNameChangList(int selectedIndex, String nameData)
 * @param selectedIndex
 * @param nameData
 */
	public void addToNameChangeList(int selectedIndex, String nameData) {
		String nameElementCode = nameStyleElementCodes[selectedIndex];
		//System.out.println(" addToLocationNameChangList(): " +  nameElementCode + "/" + nameData);
		locationNameChanges.put(nameElementCode, nameData);
	}

/**
 * public void addToNameChangeList(String nameElementCode, String nameData)
 * @param nameElementCode
 * @param nameData
 */
	public void addToNameChangeList(String nameElementCode, String nameData) {
		locationNameChanges.put(nameElementCode, nameData);
	}



/**
 * public void updateLocationElementData(long locationNamePID)
 * @param locationNamePID
 * @throws HBException
 */
	public void updateLocationElementData(long locationNamePID) throws HBException {
		String elementCode, selectString;
		long ownerRPID = 0;
		String locationNameData = "";
		boolean updated, committed = false;

		if (locationNameChanges.size() == 0) return;
		selectString = setSelectSQL("*", locationNameElementTable, "OWNER_RPID = " + locationNamePID);
	// Start transaction	
		try {	
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			nameElementRSet = requestTableData(selectString, dataBaseIndex);
			ownerRPID = locationNamePID;
			for (String styleElementCode : nameStyleElementCodes) {
				updated = false;
				if (locationNameChanges.containsKey(styleElementCode)) {
					//System.out.println(" updateLocationElementData: " + styleElementCode + "/" + locationNameChanges.get(styleElementCode));
					locationNameData = locationNameChanges.get(styleElementCode).trim();
					nameElementRSet.beforeFirst();
					while (nameElementRSet.next()) {
						elementCode = nameElementRSet.getString("ELEMNT_CODE").trim();
						if (styleElementCode.equals(elementCode)) {
						// Remove element if set to length = 0
							if (locationNameData.length() == 0) {
								nameElementRSet.deleteRow();
							} else {
								nameElementRSet.updateString("NAME_DATA", locationNameData);
								nameElementRSet.updateRow();
							}
							updated = true;
						}
					}
					if (updated || locationNameData.length() == 0) continue;

					long newPID = lastRowPID(locationNameElementTable, dataBaseIndex) + 1;
				// moves cursor to the insert row
					nameElementRSet.moveToInsertRow();
					nameElementRSet.updateLong("PID", newPID);
					nameElementRSet.updateLong("CL_COMMIT_RPID", null_RPID);
					nameElementRSet.updateLong("OWNER_RPID", ownerRPID);
					nameElementRSet.updateString("ELEMNT_CODE", styleElementCode);
					nameElementRSet.updateString("NAME_DATA", locationNameData );
					nameElementRSet.insertRow();
				}
			}
			locationNameChanges = new HashMap<>();
	// End transaction
			 updateTableData("COMMIT", dataBaseIndex);
			 committed = true;
			 
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateLocationElementData():  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("ERROR HBWhereWhenHandler - updateLocationElementData(): " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException("ERROR HBWhereWhenHandler - updateLocationElementData():  ", committed, dataBaseIndex);
		}
	}

/**
 * readLocationNameMemo(long locationNamePID)
 * @param memoElementPID
 * @return memostring
 * @throws HBException
 */
	public String readLocationNameMemo(long locationNamePID) throws HBException {

		String selectString = setSelectSQL("*", locationNameTable, " PID = " + locationNamePID);
		locationNameRS = requestTableData(selectString, dataBaseIndex);
		try {
			locationNameRS.first();
			memoElementPID = locationNameRS.getLong("MEMO_RPID");
			if (memoElementPID == null_RPID) {
				return "";
			}
			if (HGlobal.DEBUG) {
				System.out.println(" MemoPID: " + memoElementPID);
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler + readLocationNameMemo error: " + sqle.getMessage());
		}
		return pointHREmemo.readMemo(memoElementPID);
	}

/**
 * updateFromGUIMemo(String memoElement)
 * @param memoElement
 * @param memoOwnerTable
 * @param nextOwnerPID
 * @throws HBException
 */
	public void createMemoRecord(String memoElement) throws HBException {
		this.memoElement = memoElement;
		boolean committed = false;

	//	No memo element if textlength is zero
		if (memoElement.length() == 0) return;

		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			nextHREMemoPID = pointHREmemo.addMemoRecord(memoElement);

		// Now commit all updated for memo
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - createMemoRecord():  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - createMemoRecord(): " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - createMemoRecord():  ", committed, dataBaseIndex);
		}
	}

/**
 * public void createLocationNameMemo(String memoElement)
 * @param memoElement
 * @param memoOwnerTable
 * @param nextOwnerPID
 * @throws HBException
 */
	public void createLocationNameMemo(String memoElement) throws HBException {
		this.memoElement = memoElement;
		boolean committed = false;

	//	No memo element if textlength is zero
		if (memoElement.length() == 0) return;
		
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			nextHREMemoPID = pointHREmemo.addMemoRecord(memoElement);

		// Now commit all updated for memo
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - createLocationNameMemo: :  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException(" ERROR HBWhereWhenHandler - createLocationNameMemo: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - createLocationNameMemo:  ", committed, dataBaseIndex);
		}
	}

/**
 * public void updateLocationNameMemo(String memoElement)
 * @param memoElement
 * @param memoPID
 * @throws HBException
 */
	public void updateLocationNameMemo(String memoElement) throws HBException {
		HREmemo pointHREmemo = new HREmemo(pointDBlayer, dataBaseIndex);
		boolean committed = false;
		if (memoElementPID != null_RPID) {
			pointHREmemo.findT167_MEMOrecord(memoElement, memoElementPID);
		} else {
			try {
				updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
				createMemoRecord(memoElement);
			
				locationNameRS.updateLong("MEMO_RPID", nextHREMemoPID);
				locationNameRS.updateRow();
				
				updateTableData("COMMIT", dataBaseIndex);
				committed = true;
				
			} catch (HBException | SQLException hbe) {
				if (HGlobal.writeLogs) {
					HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateLocationNameMemo:  " + hbe.getMessage());
					HB0711Logging.printStackTraceToFile(hbe);
				}
				throw new HBException(" ERROR HBWhereWhenHandler - updateLocationNameMemo: " + hbe.getMessage());
			} finally {
				// Rollback and reset autocommit ON
					catchFinalException(" ERROR HBWhereWhenHandler - updateLocationNameMemo:  ", committed, dataBaseIndex);
			}
		}
	}

/**
 * errorMessage(String errorMess)
 * @param errorMess
 */
	private void errorMessage(String errorMess) {
		JOptionPane.showMessageDialog(null, errorMess, "Name Manangement", JOptionPane.ERROR_MESSAGE);
	}
} // End class ManageLocationData

/**
 * class AddEventRecordextends HBBusinessLayer
 * Adding a person to T450_EVNT etc
 * @author NTo
 * @version v0.01.0030
 * @since 2023.09.14
 */
 class CreateEventRecord extends HBBusinessLayer {
	HBNameStyleManager pointLocationStyleData;
	int  dataBaseIndex;
	HBProjectOpenData pointOpenProject;
	int nextEventVisibleId, nextLocationVisibleId;
	long nextEventRecordPID, nextEventAssocPID, assocPersonRPID, nextLocationRecordPID,
		nextLocationNameRecordPID, nextLocNameElementRecordPID, newHREMemoPID, nameStyleRPID;

	ResultSet eventTableRS, locationTableRS, locationNameTableRS, locationNameElementTableRS;

	long null_RPID  = 1999999999999999L;
	long proOffset  = 1000000000000000L;

    long nextHdatePID, sortHdatePID, memoRPID;
    int eventType;
    int roleNumber;
    String memoString = " Memo string content";
    String selectString;

    HashMap<String,String>  locationNameChanges = new HashMap<>();

/**
 * Constructor AddEventRecord
 * @param dataBaseIndex
 * @throws HBException
 */
	public CreateEventRecord(HDDatabaseLayer pointDBlayer, int dataBaseIndex,
							HBProjectOpenData pointOpenProject) throws HBException {
		super();
		//this.pointDBlayer = pointDBlayer;
		//this.dataBaseIndex = dataBaseIndex;
		this.pointOpenProject = pointOpenProject;

		if (pointOpenProject != null) {
			this.pointDBlayer = pointOpenProject.pointProjectHandler.pointDBlayer;
			this.dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		} else System.out.println(" Error! CreateEventRecord -- pointOpenProject == null");

		pointLocationStyleData =  new HBNameStyleManager(pointDBlayer, dataBaseIndex, "Location ");
		pointLocationStyleData.updateStyleTable("P", nameStyles, nameElementsDefined);

      	setUpDateTranslation();
      	dateFormatSelect();
	}

/**
 * addBirthEventToPerson()
 */
	public void initiateAddEventsToPerson(long personRPID ) throws HBException {
		this.assocPersonRPID = personRPID;
	}

	public long editEventData() {
		System.out.println("editEventData() activated");
		return 0;
	}

	public long getLocationRecordPID() {
		return nextLocationRecordPID;
	}

	public long getLocationNameRecordPID() {
		return nextLocationNameRecordPID;
	}

/**
 * createEventRecord(int eventType, int eventRole,
			HashMap<String,String> personEventChanges, long eventDate, long sortDate, long newHREMemoPID)
 * @throws HBException
 * @throws HCException
 */
	public long createEventRecord(int eventType, int eventRole,
			HashMap<String,String> personEventChanges, long eventDate, long sortDate, long newHREMemoPID) throws HBException {

		this.eventType = eventType;
		this.roleNumber = eventRole;
		this.nextHdatePID = eventDate;
		this.sortHdatePID = sortDate;
		this.newHREMemoPID = newHREMemoPID;
		this.locationNameChanges = personEventChanges;
		
		boolean committed = false;
		nextEventRecordPID = lastRowPID(eventTable, dataBaseIndex) + 1;
		nextEventAssocPID = lastRowPID(eventAssocTable, dataBaseIndex) + 1;
		nextLocationRecordPID = lastRowPID(locationTable, dataBaseIndex) + 1;
		nextLocationNameRecordPID = lastRowPID(locationNameTable, dataBaseIndex) + 1;
		nextLocNameElementRecordPID = lastRowPID(locationNameElementTable, dataBaseIndex) + 1;
		nameStyleRPID = pointLocationStyleData.
				getNameStylePID(pointLocationStyleData.getDefaultStyleIndex());
		selectString = setSelectSQL("*", eventTable, "");
		
	// Start transaction handling
		try {	
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			eventTableRS = requestTableData(selectString, dataBaseIndex);

		// Set up data data for eventTable
			nextEventVisibleId = HBLibraryBusiness.findGreatestVisibleId(eventTableRS) + 1;

			memoRPID = addToT167_Memo(memoString);
			addToT450_EVNT(eventTableRS);

		// Data for locationTable
			selectString = setSelectSQL("*", locationTable, "");
			locationTableRS = requestTableData(selectString, dataBaseIndex);
			nextLocationVisibleId = HBLibraryBusiness.findGreatestVisibleId(locationTableRS) + 1;
			addToT551_LOCATIONS(locationTableRS);

		// Data for locationNameTable
			selectString = setSelectSQL("*", locationNameTable, "");
			locationNameTableRS = requestTableData(selectString, dataBaseIndex);
			addToT552_LOCATION_NAMES(locationNameTableRS);

		// Data for locationNameElementTable
			selectString = setSelectSQL("*", locationNameElementTable, "");
			locationNameElementTableRS = requestTableData(selectString, dataBaseIndex);

		// Iterating HashMap locationNameChanges for all entries
	        long elementNamePID = nextLocNameElementRecordPID;
			for (HashMap.Entry<String, String> mapset : locationNameChanges.entrySet()) {
				if (HGlobal.DEBUG)
					System.out.println( " Name elements code: " + mapset.getKey()
																+ " = " + mapset.getValue());
				if (mapset.getValue().length() != 0)
					addToT553_LOCATION_NAME_ELEMENTS(locationNameElementTableRS, elementNamePID,
												mapset.getKey(),
												mapset.getValue());
	            elementNamePID++;
	        }

			// Update person table data
			if (eventType == birthEventType) {
				updatePersonData( true, false);
			}
			if (eventType == deathEventType) {
				updatePersonData(false, true);
			}

			eventTableRS.close();
			locationTableRS.close();
			locationNameTableRS.close();
			locationNameElementTableRS.close();
			
		// End transaction and COMMIT
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			return nextEventRecordPID;

		} catch (SQLException sqle) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - createEventRecord: " + sqle.getMessage());
				HB0711Logging.printStackTraceToFile(sqle);
			}
			throw new HBException(" ERROR HBWhereWhenHandler - createEventRecord: " + sqle.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - createEventRecord:  ", committed, dataBaseIndex);
		}
	}

/**
 * createLocationAndUpdateEvent(long eventTablePID)
 * @param eventTablePID
 * @return
 * @throws HBException
 */
	public long createLocationAndUpdateEvent(long eventTablePID) throws HBException {
		createLocationRecord();
		updateEventWithLocation(eventTablePID);
		return nextLocationRecordPID;
	}
	
/**
 * public void createLocationRecord()
 * @throws HBException
 */
	public long createLocationRecord() throws HBException {
		boolean committed = false;
		nextLocationRecordPID = lastRowPID(locationTable, dataBaseIndex) + 1;
		nextLocationNameRecordPID = lastRowPID(locationNameTable, dataBaseIndex) + 1;
		nextLocNameElementRecordPID = lastRowPID(locationNameElementTable, dataBaseIndex) + 1;
		nameStyleRPID = pointLocationStyleData.
				getNameStylePID(pointLocationStyleData.getDefaultStyleIndex());

		// Start transaction handling
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
		// Data for locationTable
			selectString = setSelectSQL("*", locationTable, "");
			locationTableRS = requestTableData(selectString, dataBaseIndex);
			nextLocationVisibleId = HBLibraryBusiness.findGreatestVisibleId(locationTableRS) + 1;
			addToT551_LOCATIONS(locationTableRS);

		// Data for locationNameTable
			selectString = setSelectSQL("*", locationNameTable, "");
			locationNameTableRS = requestTableData(selectString, dataBaseIndex);
			addToT552_LOCATION_NAMES(locationNameTableRS);

		// Data for locationNameElementTable
			selectString = setSelectSQL("*", locationNameElementTable, "");
			locationNameElementTableRS = requestTableData(selectString, dataBaseIndex);

		// Iterating HashMap locationNameChanges for all entries
	        long elementNamePID = nextLocNameElementRecordPID;
			for (HashMap.Entry<String, String> mapset : locationNameChanges.entrySet()) {
				if (HGlobal.DEBUG) {
					System.out.println( " Name elements code: " + mapset.getKey()
																+ " = " + mapset.getValue());
				}
				if (mapset.getValue().length() != 0) {
					addToT553_LOCATION_NAME_ELEMENTS(locationNameElementTableRS, elementNamePID,
												mapset.getKey(),
												mapset.getValue());
				}
	            elementNamePID++;
			}
		// End transaction and COMMIT
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			return nextLocationRecordPID;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - createLocationRecord():  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - createLocationRecord(): " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - createLocationRecord():  ", committed, dataBaseIndex);
		}
	}
	
/**
 * updateEventWithLocation(long eventTablePID)
 * @param eventTablePID
 * @return
 * @throws HBException
 */
	private long updateEventWithLocation(long eventTablePID) throws HBException {
		boolean committed = false;
		try {
		// Start transaction handling
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);

		// Update T450 event with new location
			selectString = setSelectSQL("*", eventTable, "PID = " + eventTablePID);
			eventTableRS = requestTableData(selectString, dataBaseIndex);
			eventTableRS.first();
			eventTableRS.updateLong("EVNT_LOCN_RPID", nextLocationRecordPID);
			eventTableRS.updateRow();

			// Update person table data
			if (eventType == birthEventType) {
				updatePersonData( true, false);
			}
			if (eventType == deathEventType) {
				updatePersonData(false, true);
			}

			eventTableRS.close();
			locationTableRS.close();
			locationNameTableRS.close();
			locationNameElementTableRS.close();

		// End transaction and COMMIT
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			return nextLocationRecordPID;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateEventWithLocation:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - updateEventWithLocation: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - updateEventWithLocation:  ", committed, dataBaseIndex);
		}
	}

/**
 * updatePersonData(boolean updateBirth, boolean updateDeath)
 * @param updateBirth
 * @param updateDeath
 * @throws HBException
 */
	public void updatePersonData(boolean updateBirth, boolean updateDeath) throws HBException {
		String selectString;
		ResultSet personTableRS;
		boolean committed = false;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectString = setSelectSQL("*", personTable, "PID = " + assocPersonRPID);
		try {
		// Start transaction handling
			personTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(personTableRS)) return;
			
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
		// Continue remove data
			personTableRS.first();
			if (updateBirth) 
				personTableRS.updateLong(personLocnBirthField, nextLocationRecordPID);	
			if (updateDeath) 
				personTableRS.updateLong(personLocnDeathField, nextLocationRecordPID);	
			personTableRS.updateRow();
		// End transaction and COMMIT
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;	
			personTableRS.close();
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updatePersonData:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - updatePersonData: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException("ERROR HBWhereWhenHandler - updatePersonData:  ", committed, dataBaseIndex);
		}
	}

/**
 * addToT450_EVNT(int rowPID,ResultSet hreTable)
 * @param rowPID
 * @param hreTable
 * @throws HCException
 * @throws SQLException
 */
	public void addToT450_EVNT(ResultSet hreTable) throws SQLException {
		long endDate = null_RPID; // Dummy variable
		if (HGlobal.DEBUG) {
			System.out.println("** addTo T450_EVENTS row: " + nextEventRecordPID + " EVtype: " + eventType);
		}

	// moves cursor to the insert row
		hreTable.moveToInsertRow();
	// Update new row in H2 database
		hreTable.updateLong("PID", nextEventRecordPID);
		hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
		hreTable.updateBoolean("HAS_CITATIONS", false);
		//hreTable.updateBoolean("IMP_TMG", false); // Mark partner as imported from TMG
	// Has lower event group
		hreTable.updateBoolean("OWNS_EVENTS",false);
		hreTable.updateInt("VISIBLE_ID", nextEventVisibleId);
		hreTable.updateString("SURETY", " -- ");

		hreTable.updateInt("EVNT_TYPE", eventType);
		hreTable.updateInt("PRIM_ASSOC_BASE_TYPE",0);
		hreTable.updateLong("PRIM_ASSOC_RPID", assocPersonRPID);
		hreTable.updateInt("PRIM_ASSOC_ROLE_NUM", roleNumber);

		hreTable.updateLong("BEST_IMAGE_RPID", null_RPID);
	// Future upper event group
		hreTable.updateLong("EVNT_OWNER_RPID", null_RPID);
		hreTable.updateLong("EVNT_LOCN_RPID", nextLocationRecordPID);

		//***** HDATE processing
		hreTable.updateLong("SORT_HDATE_RPID", sortHdatePID);
		hreTable.updateLong("START_HDATE_RPID", nextHdatePID);
		hreTable.updateLong("END_HDATE_RPID", endDate);
		hreTable.updateLong("THEME_RPID", null_RPID);

	// Point to memo in T167_MEMO_SET
		hreTable.updateLong("MEMO_RPID", newHREMemoPID);

	//Insert row
		hreTable.insertRow();
	}

/**
 * addToT551_LOCATIONS(ResultSet hreTable)
 * @param locationTablePID
 * @param hreTable
 * @throws SQLException
 */
	public void addToT551_LOCATIONS(ResultSet hreTable) throws SQLException {

		if (HGlobal.DEBUG) {
			System.out.println(" ** addTo T551_LOCATIONS PID: " + nextLocationRecordPID);
		}

	// moves cursor to the insert row
		hreTable.moveToInsertRow();
	// Update new row in H2 database
		hreTable.updateLong("PID", nextLocationRecordPID);
		hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
		hreTable.updateBoolean("HAS_CITATIONS", false);
		hreTable.updateLong("VISIBLE_ID", nextLocationVisibleId);
		hreTable.updateLong("ENTITY_TYPE_RPID", null_RPID);
		hreTable.updateString("SURETY", "3");
		hreTable.updateLong("BEST_NAME_RPID", nextLocationNameRecordPID);
		hreTable.updateLong("BEST_IMAGE_RPID", null_RPID);
		//Insert row
		hreTable.insertRow();
	}

/**
 * addToT552_LOCATION_NAMES(int rowPID,ResultSet hreTable)
 * @param rowPID
 * @param hreTable
 * @throws SQLException
 */
	public void addToT552_LOCATION_NAMES(ResultSet hreTable) throws SQLException {
		if (HGlobal.DEBUG) {
			System.out.println("** addTo T552_LOCATION_NAMES PID: " + nextLocationNameRecordPID);
		}

	// moves cursor to the insert row
		hreTable.moveToInsertRow();

	// Update new row in H2 database
		hreTable.updateLong("PID", nextLocationNameRecordPID);
		hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
		hreTable.updateBoolean("HAS_CITATIONS", false);
		hreTable.updateLong("OWNER_RPID", nextLocationRecordPID);
		// Set name style RPID
		hreTable.updateLong("NAME_STYLE_RPID", nameStyleRPID);

	// Processing HDATE
		hreTable.updateLong("START_HDATE_RPID", null_RPID);		// Tp be updated
		hreTable.updateLong("END_HDATE_RPID", null_RPID); // Tp be updated

		hreTable.updateLong("THEME_RPID", null_RPID);
		hreTable.updateLong("MEMO_RPID", null_RPID);

	// Processing memo to T167_MEMO_SET
		String comment ="";
		if (comment.length() == 0) {
			hreTable.updateLong("MEMO_RPID", null_RPID);
		} else {
			hreTable.updateLong("MEMO_RPID", addToT167_Memo(comment));
		}
		hreTable.updateString("SURETY", " -- ");
	//Insert row
		hreTable.insertRow();
	}

/**
 * addToT403_PERSON_NAME_ELEMENTS
 * @param rowPID
 * @param hreTable
 * @throws SQLException
 * H2 metadata for: T403_PERSON_NAME_ELEMENTS
1 - PID Type: BIGINT  Presision: 19
2 - CL_COMMIT_RPID Type: BIGINT  Presision: 19
3 - IS_SYSTEM Type: BOOLEAN  Presision: 1
4 - OWNER_RPID Type: BIGINT  Presision: 19
5 - LIST_ENCODING_TYPE Type: BIGINT  Presision: 19
6 - SHORT_NAME_DATA Type: VARCHAR  Presision: 300
7 - LONG_NAME_DATA Type: CLOB  Presision: 30000
 */
	public void addToT553_LOCATION_NAME_ELEMENTS(ResultSet hreTable,
												long elementNamePID,
												String elementCode,
												String nameElement) throws SQLException {
		if (HGlobal.DEBUG) {
			System.out.println("** addTo T553_LOCATION_NAME_ELEMENTS PID: " + elementNamePID);
		}

	// moves cursor to the insert row
		hreTable.moveToInsertRow();
	// -----------------
		hreTable.updateLong("PID", elementNamePID);
		hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
		hreTable.updateLong("OWNER_RPID", nextLocationNameRecordPID);
		hreTable.updateString("ELEMNT_CODE", elementCode);		// Tobe updated
		hreTable.updateString("NAME_DATA", nameElement);

	//Insert row
		hreTable.insertRow();
	}

/**
 * addToT167_MEMO(String comment)
 * @param comment
 * @return
 */
	private long addToT167_Memo(String comment) {
		long memoRPID = null_RPID;
		return memoRPID;
	}

} // End class CreateEventRecord

class EditEventRecord extends HBBusinessLayer {

	long null_RPID  = 1999999999999999L;
	long proOffset = 1000000000000000L;

	HBNameStyleManager pointLocationStyleData;
	CreateEventRecord pointCreateEventRecord = null;
	HBProjectOpenData pointOpenProject;
	int  dataBaseIndex;

    long eventHdatePID = null_RPID, deathHdatePID = null_RPID, nextHdatePID = null_RPID,
    		nextHREMemoPID = null_RPID, sortHdatePID = null_RPID;
    long birthPlaceRPID = null_RPID, deathPlaceRPID = null_RPID;

    String[] eventDates = new String[2];
    String startTMGdate = "", sortTMGdate = "";
    String[] personPartnerNames;
	String[] eventTypeList;
	int[] eventTypeNumber;
	String[] eventRoleList;
	Object[][] eventRoleData;
	int[] eventRoleType;
	int selectedNameStyle;
	private String[] personNameStyle;
// Memo handling
	String memoElement = "";
	long memoElementPID = null_RPID;
	ResultSet eventResultSet;
// Assoc handling
	long assocPersonPID;
	long assocEventPID;
	long primAssocPID;
	long locationNamePID = null_RPID;

	HashMap<Integer, Object[]> assocDataHash;
	ArrayList<Object[]> asociateList;
	Object [][] associateTable;
	String [] personStyle;
	long eventTablePID;
	int errorCode = 0;
	int eventImage = 6; // Image type event

	String[] locationHeaderData;
	HashMap<String,String> eventLocationChanges = new HashMap<String,String>();

	public int getDefaultLocationStyleIndex() {
		return pointLocationStyleData.getDefaultStyleIndex();
	}

	public long getLocationNameRecordPID() {
		return locationNamePID;
	}

	public String[] getDates() {
		return eventDates;
	}

	public Object[][] getLocationDataTable(int styleIndex) {
		selectedNameStyle = styleIndex;
		return pointLocationStyleData.createNameStyleTable(styleIndex);
	}

	public String[] getLocationTableHeader() {
		return locationHeaderData;
	}

	public String[] getLocationStyles() {
		return pointLocationStyleData.getNameStyleList();
	}

	public Object[][] getAssociateTable() {
		return associateTable;
	}

/**
 * Constructor EditEventRecord(HDDatabaseLayer pointDBlayer, int dataBaseIndex,HBProjectOpenData pointOpenProject)
 * @param pointDBlayer
 * @param dataBaseIndex
 * @param pointOpenProject
 * @throws HBException
 */
	public EditEventRecord(HDDatabaseLayer pointDBlayer, int dataBaseIndex, HBProjectOpenData pointOpenProject,
			long eventTablePID, long primAssocPID) throws HBException {
			super();
		this.primAssocPID = primAssocPID;
		this.pointDBlayer = pointDBlayer;
		this.dataBaseIndex = dataBaseIndex;
		this.pointOpenProject = pointOpenProject;
		this.eventTablePID = eventTablePID;
		createEditEventRecord();
	}

	public EditEventRecord(HDDatabaseLayer pointDBlayer, int dataBaseIndex, HBProjectOpenData pointOpenProject,
			long eventTablePID) throws HBException {
		super();
		this.pointDBlayer = pointDBlayer;
		this.dataBaseIndex = dataBaseIndex;
		this.pointOpenProject = pointOpenProject;
		this.eventTablePID = eventTablePID;
		createEditEventRecord();
	}

/**
 * @throcreateEditEventRecord()ws HBException
 */
	private void createEditEventRecord() throws HBException {

		pointLocationStyleData =  new HBNameStyleManager(pointDBlayer, dataBaseIndex, "Location ");
		pointLocationStyleData.updateStyleTable("P", nameStyles, nameElementsDefined);
		locationHeaderData = setTranslatedData("50800","1", false);
		long nameStyleRPID = proOffset + 1;  // Set prelim to first N person name style

		personStyle =  getNameStyleOutputCodes(nameStylesOutput, nameStyleRPID, "N", dataBaseIndex);

		setUpDateTranslation();
		dateFormatSelect();

		//Load assoc table
		prepareAssociateTable(eventTablePID);

		HBMediaHandler pointMediaHandler = pointOpenProject.getMediaHandler();
		if (HGlobal.DEBUG)
			System.out.println(" Event Selected: " + eventTablePID + " DBindex: " + dataBaseIndex);

		errorCode = pointMediaHandler.getAllExhibitImage(eventTablePID, eventImage, dataBaseIndex);

		if (errorCode > 1) { // Mod 18.7.20126 Fix 33.78
			System.out.println(" ERROR - HBWhereWhenHandler - createEditEventRecord - getAllExhibitImage"
					+ "eventPID: " + eventTablePID + " EventType: = " + eventImage);
		}
	}

/**
 * public void changeEventType(long eventTablePID, int selectedEventNum, int selectedRoleNum)
 * @param eventTablePID
 * @param selectedEventNum
 * @param selectedRoleNum
 * @throws HBException
 */
	public void changeEventType(long eventTablePID, int selectedEventNum, int selectedRoleNum) throws HBException {
		//System.out.println(" HBWhereWhenHandler - changeEventType: " + eventTablePID);
		boolean committed = false;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", eventTable, "PID = " + eventTablePID);
		
	//Start transaction
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			eventResultSet = requestTableData(selectString, dataBaseIndex);
			eventResultSet.first();
			eventResultSet.updateInt("EVNT_TYPE", selectedEventNum );
			eventResultSet.updateInt("PRIM_ASSOC_ROLE_NUM", selectedRoleNum);
			eventResultSet.updateRow();
		// Now commit all updated for event
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler + changeEventType:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException(" ERROR HBWhereWhenHandler + changeEventType: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler + changeEventType:  ", committed, dataBaseIndex);
		}
	}
	
/**
 * public void updateAssocGUIseq(long eventPID, String tableName, Object tableAssocsData[][])
 * @param eventPID
 * @param tableName
 * @param objCiteData
 * @throws HBException
 */
	public void updateAssocGUIseq(long eventPID, Object[][] tableAssocs) throws HBException {
		long assocPID;
		ResultSet eventAssocRS;
		String selectString;
		dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectString = setSelectSQL("*", eventAssocTable, "EVNT_RPID = " + eventPID);
		eventAssocRS = requestTableData(selectString, dataBaseIndex);
		//System.out.println(" Associate Update sequence!");
		try {
			eventAssocRS.beforeFirst();
			while (eventAssocRS.next()) {		
			// Set new Sequence number for the selected associate
				assocPID = eventAssocRS.getLong("PID");
				//long personPID = eventAssocRS.getLong("ASSOC_RPID");
				for (int i = 0; i < tableAssocs.length; i++)
					if ((long)tableAssocs[i][3] == assocPID) {
						eventAssocRS.updateInt("SEQUENCE", i);
/*						System.out.println(" Associate Pos: " + (int)tableAssocs[i][2] 
								+ " Name: " +  tableAssocs[i][0] 
								+ " New Seq: " + i
								+ " Person PID: " + personPID); */
						break;
					}		
				eventAssocRS.updateRow();
			}
			eventAssocRS.close();
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler - updateAssocGUIseq - " + sqle.getMessage());
		}
	}

	
/**
 * public void updatePrefNamePID(long e	
 * @param eventTablePID
 * @param prefNamePID
 * @throws HBException
 */
	public void updateEventPrefName(long eventTablePID, long prefNamePID) throws HBException {
		updatePrefNamePID(eventTablePID, eventTable, prefNamePID);
	}
	
	public void updateAssocPrefName(long assocTablePID, long prefNamePID) throws HBException {
		updatePrefNamePID(assocTablePID, eventAssocTable, prefNamePID);
	}
	
	public void updatePrefNamePID(long tablePID, String tableName, long prefNamePID) throws HBException {
		ResultSet eventTableRS;
		boolean committed = false;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", tableName, "PID = " + tablePID);
	//Start transaction
		updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
		try {
			eventTableRS = requestTableData(selectString, dataBaseIndex);
			eventTableRS.first();
			eventTableRS.updateLong("PREF_NAME_RPID", prefNamePID);
			eventTableRS.updateRow();
	// End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("EERROR HBWhereWhenHandler + updatePrefNamePID error:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler + updatePrefNamePID error: "
					+ "Table: " + tableName + "/" + hbe.getMessage());
		} finally {
	// Rollback and reset autocommit ON
					catchFinalException(" ERROR HBWhereWhenHandler + updatePrefNamePID error:  ", committed, dataBaseIndex);
		}
	}

/**
 * void addToLocationChangeList(int selectedIndex, String nameData)
 * @param selectedIndex
 * @param nameData
 */
	public void addToLocationChangeList(int selectedIndex, String nameData) {
			String nameElementCode = pointLocationStyleData.getNameStyleElementCodes(selectedNameStyle)[selectedIndex];
			if (HGlobal.DEBUG)
				System.out.println(" Edit EventRecord - addToLocationChangeList(): " +  nameElementCode + " / " + nameData);
			eventLocationChanges.put(nameElementCode, nameData);
	}

/**
 * setDatesForEdit(long hdateDate, long hdateSort)
 * @param hdateDate
 * @param hdateSort
 * @throws HBException
 */
	public void setDatesForEdit(long hdateDate, long hdateSort) throws HBException {
		eventHdatePID = hdateDate;
		sortHdatePID = hdateSort;
		eventDates[0] = pointLibraryResultSet.exstractDate(hdateDate, dataBaseIndex).trim();
		eventDates[1] = pointLibraryResultSet.exstractDate(hdateSort, dataBaseIndex).trim();
		if (HGlobal.DEBUG) {
			System.out.println(" Date/sort: " + eventDates[0] + "/" + eventDates[1]);
		}
	}

/**
 * String readFromGUIMemo(long memoElementPID)
 * @param memoElementPID
 * @return
 * @throws HBException
 */
	public String readEventMemo(long eventPID) throws HBException {

		String selectString = setSelectSQL("*", eventTable, " PID = " + eventPID);
		eventResultSet = requestTableData(selectString, dataBaseIndex);
		try {
			eventResultSet.first();
			memoElementPID = eventResultSet.getLong("MEMO_RPID");
			if (memoElementPID == null_RPID) {
				return "";
			}
			if (HGlobal.DEBUG) {
				System.out.println(" MemoPID: " + memoElementPID);
			}
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler + readFromGUIMemo error: " + sqle.getMessage());
		}
		HREmemo pointHREmemo = new HREmemo(pointDBlayer, dataBaseIndex);
		return pointHREmemo.readMemo(memoElementPID);
	}

/**
 * updateFromGUIMemo(String memoElement)
 * @param memoElement
 * @param memoOwnerTable
 * @param nextOwnerPID
 * @throws HBException
 */
	public void createEventMemo(long eventTablePID, String memoElement) throws HBException {
		this.memoElement = memoElement;
		boolean committed = false;
		String selectString;
	//	No memo element if textlength is zero
		if (memoElement.length() == 0) return;
		try {
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			HREmemo pointHREmemo = new HREmemo(pointDBlayer, dataBaseIndex);
			nextHREMemoPID = pointHREmemo.addMemoRecord(memoElement);
		// 6.6.2026 NTo
			if (isResultSetEmpty(eventResultSet)) {
				selectString = setSelectSQL("*", eventTable, " PID = " + eventTablePID);
				eventResultSet = requestTableData(selectString, dataBaseIndex);
				eventResultSet.first();
			}
		// Update the eventTable with new MemRoPID
			eventResultSet.updateLong("MEMO_RPID", nextHREMemoPID); // 6.6.2026 NTo
			eventResultSet.updateRow(); // 6.6.2026 NTo

		// Now commit all updated for memo
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR EditEventRecord - createEventMemo:  " + hbe.getMessage() +  " eventPID: " + eventTablePID );
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException(" EditEventRecord - createEventMemo error: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBPersonHandler - deleteEventForPerson:  ", committed, dataBaseIndex);
		}
	}

/**
 * updateFromGUIMemo(String memoElement, long memoPID)
 * @param memoElement
 * @param memoPID
 * @throws HBException
 */
	public void updateEventMemo(String memoElement) throws HBException {
		HREmemo pointHREmemo = new HREmemo(pointDBlayer, dataBaseIndex);
		boolean committed = false;
		if (memoElementPID != null_RPID) {
			pointHREmemo.findT167_MEMOrecord(memoElement, memoElementPID);
		} else {
			createEventMemo(null_RPID, memoElement);
			try {
				updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
				eventResultSet.updateLong("MEMO_RPID", nextHREMemoPID);
				eventResultSet.updateRow();
				
				updateTableData("COMMIT", dataBaseIndex);
				committed = true;
				
			} catch (HBException | SQLException hbe) {
				if (HGlobal.writeLogs) {
					HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateEventMemo: " + hbe.getMessage());
					HB0711Logging.printStackTraceToFile(hbe);
				}
				throw new HBException("\nERROR  HBWhereWhenHandler - updateEventMemo: " + hbe.getMessage());
			} finally {
				// Rollback and reset autocommit ON
					catchFinalException(" ERROR  HBWhereWhenHandler - updateEventMemo:  ", committed, dataBaseIndex);
			}
		}
	}

/**
 * createNameDates(boolean update, long nameTablePID)
 * @param update
 * @param nameTablePID
 * @throws HBException
 */
	public void createEventDates(boolean update, long eventTablePID, String dateField, Object[] eventDateData) throws HBException {
		ResultSet eventTableRS;
		String selectString;
		long eventHdatePID;
		int eventType;
		if (HGlobal.DEBUG) {
			System.out.println(" HBWhereWhenHandler - createEventDates: " + update + "/" + dateField + "/" + eventDateData[0]);
		}
		try {
			selectString = setSelectSQL("*", eventTable, " PID = " + eventTablePID);
			eventTableRS = requestTableData(selectString, dataBaseIndex);
			eventTableRS.first();
			eventHdatePID = eventTableRS.getLong(dateField);
			eventType = eventTableRS.getInt("EVNT_TYPE");

			if (update) {
		// Convert to Hdate format and update record
				if (eventHdatePID == null_RPID) {
					eventHdatePID = addDateRecord(eventDateData);
					//nextHdatePID = eventHdatePID;
				} else {
					updateDateRecord(eventDateData, eventHdatePID);
				}

		// Convert to Hdate format and add new record
			} else {
				eventHdatePID = addDateRecord(eventDateData);
			}

			nextHdatePID = eventHdatePID;

		// Update the event record hdate
			eventTableRS.first();
			eventTableRS.updateLong(dateField, eventHdatePID);
			eventTableRS.updateRow();
			eventTableRS.close();

		// Update person table T401
			if (eventType == 1002) {
				updatePersonData(true, false);
			}
			if (eventType == 1003) {
				updatePersonData(false, true);
			}

		} catch (SQLException sqle) {
			System.out.println(" HBWhereWhenHandler - createEventDates(): " + sqle.getMessage());
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler - createEventDates(): " + sqle.getMessage());
		}
	}

/**
 * addDateRecord(Object[] nameDateData)
 * @param indexEventType
 * @param newTMGdate
 * @throws HBException
 */
	private long addDateRecord(Object[] nameDateData) throws HBException {
		String selectString;
		long nextHdatePID;
		ResultSet hreDateResultSet;
		if (HGlobal.DEBUG) {
			System.out.println(" HBWhereWhenHandler - addDateRecord: " + nameDateData[0]);
		}
		nextHdatePID = lastRowPID(dateTable, dataBaseIndex) + 1;
		selectString = setSelectSQL("*", dateTable, "");
		hreDateResultSet = requestTableData(selectString, dataBaseIndex);
		HdateInput.addT170_HDATES(hreDateResultSet, nextHdatePID, nameDateData);
		return nextHdatePID;
	}

/**
 * updateDateRecord(Object[] nameDateData, long nameHdatePID)
 * @param indexEventType
 * @param newTMGdate
 * @throws HBException
 */
	private void updateDateRecord(Object[] nameDateData, long nameHdatePID) throws HBException {
		String selectString;
		ResultSet hreDateResultSet;
		if (HGlobal.DEBUG)
			System.out.println(" HBWhereWhenHandler - updateDateRecord: " + nameDateData[0]);


		selectString = setSelectSQL("*", dateTable, "PID = " + nameHdatePID);
		hreDateResultSet = requestTableData(selectString, dataBaseIndex);
		try {
			hreDateResultSet.first();
		} catch (SQLException sqle) {
			System.out.println(" HBWhereWhenHandler - updateDateRecord: " + sqle.getMessage());
			sqle.printStackTrace();
			throw new HBException("  HBWhereWhenHandler - updateDateRecord: " + sqle.getMessage());
		}
		HdateInput.updateT170_HDATES(hreDateResultSet, nameDateData);
	}

/**
 * updatePersonData(boolean updateBirth, boolean updateDeath)
 * @param updateBirth
 * @param updateDeath
 * @throws HBException
 */
	public void updatePersonData(boolean updateBirth, boolean updateDeath) throws HBException {
		String selectString;
		ResultSet personTableRS;
		long selectedPersonPID = pointOpenProject.getSelectedPersonPID();

		//System.out.println(" HBWhereWhenHandler - updatePersonData selected person: " + selectedPersonPID);
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		selectString = setSelectSQL("*", personTable, "PID = " + selectedPersonPID);
		try {
			personTableRS = requestTableData(selectString, dataBaseIndex);
			if (isResultSetEmpty(personTableRS)) {
				return;
			}

		// Continue update person T401 data
			personTableRS.first();
			if (updateBirth) {
				personTableRS.updateLong(personHDateBirthField, nextHdatePID);
				//personTableRS.updateLong(personLocnBirthField, birthPlaceRPID);
				//System.out.println(" Update person birth Hdate: " + nextHdatePID + " Birth: " + birthPlaceRPID);
			}
			if (updateDeath) {
				personTableRS.updateLong(personHdateDeathField, nextHdatePID);
				//personTableRS.updateLong(personLocnDeathField, deathPlaceRPID);
				//System.out.println(" Update person death Hdate: " + nextHdatePID + " Death: " + birthPlaceRPID);
			}
			personTableRS.updateRow();
			personTableRS.close();

		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw new HBException(" HBWhereWhenHandler - updatePersonData: " + sqle.getMessage());
		}
	}

/**
 * public long getAssoctablePID(int tableIndex)
 * @param tableIndex
 * @return
 */
	public long getAssoctablePID(int tableIndex) {
		return (long) assocDataHash.get(tableIndex)[0];
	}

/**
 * public Object[] getAssociteTableData(int indexInTable)
 * @param indexInTable
 * @return
 */
	public Object[] getAssocTableData(int indexInTable) {
		return assocDataHash.get(indexInTable);
	}
	
/**
 * public int getNextPrimNumber()	
 * @return
 */
	public int getNextPrimNumber() {
		int largetstPrimNymber = 1;
		boolean[] usedPrimaryNumber = new boolean[assocDataHash.size() + 5];
		for (int i = 0; i < assocDataHash.size(); i++) {
			//System.out.println(" getNextPrimNumber(): " + assocDataHash.size() + " value: " + i);
			usedPrimaryNumber[(int)assocDataHash.get(i)[5]] = true;
			if ((int)assocDataHash.get(i)[5] > largetstPrimNymber) largetstPrimNymber = (int)assocDataHash.get(i)[5];
		}
	// Check if primary number not used return not used number
		for (int prn = 2; prn < largetstPrimNymber; prn++) {
			if (!usedPrimaryNumber[prn]) return prn;
		}
		return largetstPrimNymber + 1;
	}
	
/**
 * public int getNextSequenceNumber()	
 * @return
 */
	public int getNextSequenceNumber() {
		int largetstSequenceNymber = 0;
		for (int i = 0; i < assocDataHash.size(); i++) {	
			if ((int)assocDataHash.get(i)[7] > largetstSequenceNymber) largetstSequenceNymber = (int)assocDataHash.get(i)[7];
		}
		return largetstSequenceNymber + 1;
	}
	
	
/**
 * public String[] getPartnerNames(long partnerTablePID)
 * @param partnerTablePID
 * @return
 * @throws HBException
 */
	public String[] getPartnerNames(long partnerTablePID) throws HBException {
		ResultSet partnerTableRS;
		long priPartnerPID, secPartnerPID, selectedPersonPID;
		int priRoleNum, secRoleNum, eventType;
		selectedPersonPID = pointOpenProject.getSelectedPersonPID();
		String[] partnerNames = new String[4];
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		String selectString = setSelectSQL("*", personPartnerTable, "PID = " + partnerTablePID);
		try {
			partnerTableRS = requestTableData(selectString, dataBaseIndex);
			partnerTableRS.first();
/*			if (partnerTableRS.getLong("EVNT_RPID") != null_RPID) {
				JOptionPane.showMessageDialog(null,	" Partner event already exist!","Add partner event",
						JOptionPane.INFORMATION_MESSAGE);
				return null;
			} */
			priPartnerPID = partnerTableRS.getLong("PRI_PARTNER_RPID");
			secPartnerPID = partnerTableRS.getLong("SEC_PARTNER_RPID");
			priRoleNum = partnerTableRS.getInt("PRI_ROLE");
			secRoleNum = partnerTableRS.getInt("SEC_ROLE");
			eventType = partnerTableRS.getInt("PARTNER_TYPE");
	// New 18.8.2026 NTo Fix for pri/sec sentence role select
			if (selectedPersonPID == priPartnerPID) {
				priRoleNum = partnerTableRS.getInt("PRI_ROLE");
				secRoleNum = partnerTableRS.getInt("SEC_ROLE");
			} else {
				secPartnerPID = partnerTableRS.getLong("PRI_PARTNER_RPID");
				priPartnerPID = partnerTableRS.getLong("SEC_PARTNER_RPID");
				secRoleNum = partnerTableRS.getInt("PRI_ROLE");
				priRoleNum = partnerTableRS.getInt("SEC_ROLE");
			}
			partnerTableRS.close();
	
			personNameStyle =  getNameStyleOutputCodes(nameStylesOutput, "N", dataBaseIndex);
			partnerNames[0] = pointLibraryResultSet.exstractPersonName(priPartnerPID, personNameStyle, dataBaseIndex).trim();
			partnerNames[1] = pointLibraryResultSet.exstractPersonName(secPartnerPID, personNameStyle, dataBaseIndex).trim();
			partnerNames[2] = getEventRoleName(eventType, priRoleNum).trim();
			partnerNames[3] = getEventRoleName(eventType, secRoleNum).trim();
			
			return partnerNames;
		} catch (SQLException hbe) {
			System.out.println(" HBWhereWhenHandler - EditEventRecord - getPartnerNames: " + hbe.getMessage());
			hbe.printStackTrace();
		}
		return null;
	}
	
	/**
	 * getEventRoleName(int eventNumber, int roleNumber)
	 * @param eventNumber
	 * @param roleNumber
	 * @return
	 * @throws HBException
	 */
		public String getEventRoleName(int eventNumber, int roleNumber) throws HBException {
			String langCode = HGlobal.dataLanguage;
			dataBaseIndex =  pointOpenProject.getOpenDatabaseIndex();
			return pointLibraryResultSet.getRoleName(roleNumber, eventNumber, langCode, dataBaseIndex).trim();
		}

/**
 * prepareAssociateTable(long selectPersonPID)
 * @param selectedEventPID
 * @throws HBException
 */
	void prepareAssociateTable(long selectedEventPID) throws HBException {
		String selectString = null;
		//int asociateRows = 0;
		ResultSet eventSelected, eventAssocSelected;
		String langCode = HGlobal.dataLanguage;
		Object[] assocRelationData;
		//System.out.println(" activate prepareAssociateTable " + selectedEventPID);
		assocDataHash = new HashMap<>();
		asociateList = new ArrayList<>();
		String personName = "", eventRole = "";
		int asociateRows = 0, assocRows = 0, eventNumber = 0, eventRoleCode, primaryNum = 0,sexNum = 0, sequenceNumber = 0;;
		long eventTablePID, assocPersonPID, assocTablePID;
		boolean primaryAssoc = false;

		try {
		// Get associate persons with the events in list
			selectString = setSelectSQL("*", eventAssocTable, "EVNT_RPID = " + selectedEventPID);
			eventAssocSelected = requestTableData(selectString, dataBaseIndex);
			eventAssocSelected.beforeFirst();

			while (eventAssocSelected.next()) {
				assocTablePID = eventAssocSelected.getLong("PID");
				eventTablePID = eventAssocSelected.getLong("EVNT_RPID");
				assocPersonPID = eventAssocSelected.getLong("ASSOC_RPID");
				eventRoleCode = eventAssocSelected.getInt("ROLE_NUM");
				primaryNum = eventAssocSelected.getInt("PRIMARY_NUM");
				primaryAssoc = eventAssocSelected.getBoolean("KEY_ASSOC");
				sequenceNumber = eventAssocSelected.getInt("SEQUENCE");

			// The focus person can also be a witness to another event
			// if edit vitnessed event check primary assoc from event table
			// Get event data
				selectString = setSelectSQL("*", eventTable, "PID = " + eventTablePID);
				eventSelected = requestTableData(selectString, dataBaseIndex);
				eventSelected.beforeFirst();

				while (eventSelected.next()) {
			// assocRelationData interpretation
			// 0 = assocTablePID, 1 = assocRole, 2 = assocName
					assocRelationData = new Object[8];
					eventNumber = eventSelected.getInt("EVNT_TYPE");
					eventRole = pointLibraryResultSet.getRoleName(eventRoleCode,
						  			eventNumber,
						  			langCode,
						  			dataBaseIndex);
					personName = pointLibraryResultSet.exstractPersonName(assocPersonPID, personStyle, dataBaseIndex);
					sexNum = pointOpenProject.getPersonHandler().getPersonSex(assocPersonPID);
					if (HGlobal.DEBUG)
						System.out.println(" Associate: " + assocTablePID + " Event PID: " + eventTablePID + " Type: " + eventNumber
										+ " Name: " + personName + " Role: " + eventRole);
			   // Mark Pn in associate table
					if (primaryNum > 1) eventRole = eventRole.trim() + " [P" + primaryNum + "]";
					Object[] asociates = new Object[4];
					
					asociates[0] = " " + personName.trim();
					asociates[1] = " " + eventRole.trim();
					//asociates[2] = sequenceNumber;
					asociates[2] = assocRows;
					asociates[3] = assocTablePID;
					asociateList.add(asociates);

					assocRelationData[0] = assocTablePID;
					assocRelationData[1] = eventRoleCode;
					assocRelationData[2] = personName.trim();
					assocRelationData[3] = sexNum;
					assocRelationData[4] = eventTablePID;
					assocRelationData[5] = primaryNum;
					assocRelationData[6] = primaryAssoc;
					assocRelationData[7] = sequenceNumber;
					assocDataHash.put(assocRows, assocRelationData);
					//assocDataHash.put(sequenceNumber, assocRelationData);
					assocRows++;
				}
			}

		// Set number of rows in asscociate table
			
			asociateRows = assocRows;
			//System.out.println(" Associate table setup:");
			String [] sortSequence = new String[asociateRows];
			associateTable = new Object[asociateRows][4];
			for (int i = 0; i < asociateRows; i++) {
				associateTable[i][0] = asociateList.get(i)[0];
				associateTable[i][1] = asociateList.get(i)[1];
				associateTable[i][2] = asociateList.get(i)[2];
				associateTable[i][3] = asociateList.get(i)[3];
				sortSequence[i] = "" + assocDataHash.get(i)[7];
/*				System.out.println(" Associate Pos: " + associateTable[i][2] + " - Name: "  
													  + ((String) associateTable[i][0]).trim() 
													  + " Sequence: " + sortSequence[i]); */
			}
	
			// Setup sort index
			int [] rowsSorted = pointLibraryBusiness.sorter.sort(sortSequence);

			if (asociateRows > 0) {
				associateTable = sortTable(associateTable, rowsSorted);
			}
		} catch (SQLException sqle) {
			throw new HBException(" HBWhereWhenHandler - PrepareAssociateTable - SQL exception: " + sqle.getMessage()
						+ "\nSQL string: " + selectString);
		}
	}

/**
 * createAssocTableRow()
 * @throws HBException
 */
	public long createAssocTableRow(int roleNumber, long personPID, 
			boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		boolean committed = false;
		ResultSet assocTableRS = null;
		String selectString;
		long nextAssocTablePID = lastRowPID(eventAssocTable, dataBaseIndex) + 1;
	// Check if duplicate associte persom hav duplicate role

		selectString = setSelectSQL("*", eventAssocTable, " ROLE_NUM = " + roleNumber
				+ " AND ASSOC_RPID = " + personPID + " AND EVNT_RPID = " + eventTablePID);
		assocTableRS = requestTableData(selectString, dataBaseIndex);
		try {
			if (!isResultSetEmpty(assocTableRS)) throw new HBException("### Duplicate person role!");
		// Add associate table row
			selectString = setSelectSQL("*", eventAssocTable, "");
			assocTableRS = requestTableData(selectString, dataBaseIndex);
			assocPersonPID = personPID;
			assocEventPID = eventTablePID;
			addToT451_EVNT_ASSOC(assocTableRS, nextAssocTablePID, roleNumber, primAssoc, pimaryNumber, sequenceNumb);
		// End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			return nextAssocTablePID;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - createAssocTableRow:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("ERROR HBWhereWhenHandler - createAssocTableRow: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - createAssocTableRow:  ", committed, dataBaseIndex);
		}
	}

/**
 * private void addToT451_EVNT_ASSOC(ResultSet hreTable, long nextAssocTablePID, int roleNumber)
 * @param hreTable
 * @param nextAssocTablePID
 * @param roleNumber
 * @throws HBException
 */
	private void addToT451_EVNT_ASSOC(ResultSet hreTable, long nextAssocTablePID, int roleNumber,
				boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		if (HGlobal.DEBUG) {
			System.out.println("Start - addToT451_EVNT_ASSOC PID: "
								+ nextAssocTablePID);
		}
		try {
		// moves cursor to the insert row
			hreTable.moveToInsertRow();
			hreTable.updateLong("PID", nextAssocTablePID);
			hreTable.updateLong("CL_COMMIT_RPID", null_RPID);
			hreTable.updateBoolean("HAS_CITATIONS", false);
			hreTable.updateInt("ASSOC_BASE_TYPE", 1);
			hreTable.updateLong("ASSOC_RPID", assocPersonPID);
			hreTable.updateLong("EVNT_RPID", assocEventPID);
			hreTable.updateBoolean("KEY_ASSOC", primAssoc);
			hreTable.updateInt("ROLE_NUM", roleNumber);
			hreTable.updateInt("SEQUENCE", sequenceNumb);
			hreTable.updateLong("MEMO_RPID", null_RPID);
			hreTable.updateInt("PRIMARY_NUM", pimaryNumber);
			hreTable.updateLong("PREF_NAME_RPID", null_RPID);
		//Insert row
			hreTable.insertRow();
	
		} catch (SQLException sqle) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBPersonHandler - addToT451_EVNT_ASSOC:  " + sqle.getMessage());
				HB0711Logging.printStackTraceToFile(sqle);
			}
			throw new HBException("HBPersonHandler - addToT451_EVNT_ASSOC - error: "
					+ sqle.getMessage());
		}
	}

/**
 * public long updateAssocTableRow(long assocTablePID, int roleNumber, long personPID) throws HBException
 * @param assocTablePID
 * @param roleNumber
 * @param personNamePID
 * @return
 * @throws HBException
 */
	public long updateAssocTableRow(long assocTablePID, int roleNumber, boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		boolean committed = false;
		ResultSet assocTableRS = null;
		String selectString;
		selectString = setSelectSQL("*", eventAssocTable, "PID = " + assocTablePID);
		try {
			// Start transaction
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			assocTableRS = requestTableData(selectString, dataBaseIndex);
			updateT451_EVNT_ASSOC(assocTableRS, roleNumber, primAssoc, pimaryNumber, sequenceNumb);
		// End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
	
		// Reset Update event
			//pointOpenProject.getWhereWhenHandler().resetUpdateEvent(pointOpenProject);
			return assocTablePID;
			
		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateAssocTableRow:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("ERROR HBWhereWhenHandler- updateAssocTableRow: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - updateAssocTableRow:  ", committed, dataBaseIndex);
		}
	}

/**
 * addToT405_PARENT_RELATION(ResultSet hreTable)
 * @param rowPID
 * @param hreTable
 * @throws HCException
 */
	private void updateT451_EVNT_ASSOC(ResultSet hreTable, int roleNumber, 
						boolean primAssoc, int pimaryNumber, int sequenceNumb) throws HBException {
		if (HGlobal.DEBUG) 
			System.out.println(" UpdateT451_EVNT_ASSOC Role: " + roleNumber + " Prim: " + primAssoc + " Seq: " + sequenceNumb);
		
		try {
		// moves cursor to the insert row
			hreTable.first();

			hreTable.updateInt("ROLE_NUM", roleNumber);
			hreTable.updateInt("SEQUENCE", sequenceNumb);
			
			if (primAssoc) hreTable.updateInt("PRIMARY_NUM", pimaryNumber);
			else hreTable.updateInt("PRIMARY_NUM", 0);
			
			hreTable.updateBoolean("KEY_ASSOC", primAssoc);

		//Insert row
			hreTable.updateRow();

		} catch (SQLException sqle) {
			if (HGlobal.DEBUG) {
				System.out.println("HBPersonHandler - updateT451_EVNT_ASSOC - error: "
						+ sqle.getMessage());
			}
			sqle.printStackTrace();
			throw new HBException("HBPersonHandler - updateT451_EVNT_ASSOC - error: "
					+ sqle.getMessage());
		}
	}

/**
 * createNewEvent()
 * @throws HBException
 */
	public long createNewEvent(int selectedEventType, int selectedRoleType) throws HBException {
		//long newEventPID;
		int dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
		pointCreateEventRecord = new CreateEventRecord(pointDBlayer, dataBaseIndex, pointOpenProject);
	// Temp solution that need to be upgradeg for marriage group = 6
		if (selectedEventType != 1004) {
			pointCreateEventRecord.assocPersonRPID = pointOpenProject.getSelectedPersonPID();
		} else {
			pointCreateEventRecord.assocPersonRPID = null_RPID;
		}

		eventTablePID = pointCreateEventRecord.createEventRecord(selectedEventType, selectedRoleType, eventLocationChanges,
				  eventHdatePID, sortHdatePID, nextHREMemoPID);

		locationNamePID = pointCreateEventRecord.getLocationNameRecordPID();

		if (selectedEventType == birthEventType)
			updateParentTableEvnt(pointOpenProject.getSelectedPersonPID(), eventTablePID );

	// Reload Result Set for person and names
		pointOpenProject.reloadT401Persons();
		pointOpenProject.reloadT402Names();

		return eventTablePID;
	}

/**
 * updateParentTableEvnt(long electedPersonPID,long newEventPID )
 * @param electedPersonPID
 * @param newEventPID
 * @throws HBException
 */
	private void updateParentTableEvnt(long selectedPersonPID,long newEventPID ) throws HBException {
		boolean committed = false;
		ResultSet parentTableRS = null;
		String selectString;
		long eventRPID;
		selectString = setSelectSQL("*", personParentTable, "PERSON_RPID = " + selectedPersonPID);
		try {
			//Start transaction
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			parentTableRS = requestTableData(selectString, dataBaseIndex);
			parentTableRS.beforeFirst();
			while (parentTableRS.next()) {
				eventRPID = parentTableRS.getLong("EVNT_RPID");
				if (eventRPID == null_RPID)
					parentTableRS.updateLong("EVNT_RPID", newEventPID);
				parentTableRS.updateRow();
			}
	//End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler - updateParentTableEvnt:  " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException(" ERROR HBWhereWhenHandler - updateParentTableEvnt: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - updateParentTableEvnt:  ", committed, dataBaseIndex);
		}
	}

/**
 * public void updateEventPartnerTable(long partnerTablePID, long newEventRecordPID)
 * @param partnerTablePID
 * @param newEventRecordPID
 * @throws HBException
 */
	public void updateEventPartnerTable(long partnerTablePID, long newEventRecordPID) throws HBException {
		boolean committed = false;
		ResultSet partnerTableRS = null;
		String selectString;
		selectString = setSelectSQL("*", personPartnerTable, "PID = " + partnerTablePID);
		try {
		//Start transaction
			updateTableData("SET AUTOCOMMIT OFF;", dataBaseIndex);
			partnerTableRS = requestTableData(selectString, dataBaseIndex);
			partnerTableRS.first();
			partnerTableRS.updateLong("EVNT_RPID", newEventRecordPID);
			partnerTableRS.updateRow();
	//End transaction
			updateTableData("COMMIT", dataBaseIndex);
			committed = true;
			
		} catch (HBException | SQLException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR HBWhereWhenHandler -  updateEventPartnerTable: " + hbe.getMessage());
				HB0711Logging.printStackTraceToFile(hbe);
			}
			throw new HBException("\nERROR HBWhereWhenHandler - updateEventPartnerTable: " + hbe.getMessage());
		} finally {
		// Rollback and reset autocommit ON
			catchFinalException(" ERROR HBWhereWhenHandler - updateEventPartnerTable:  ", committed, dataBaseIndex);
		}
	}
} // End class EditEventRecord