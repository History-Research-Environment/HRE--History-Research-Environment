package hre.gui;
/*******************************************************************************
 * Edit Event - Specification 05.47 GUI_Edit Event
 * v0.01.0027 2022-04-07 first draft (D Ferguson)
 * v0.03.0030 2022-09-21 Revised screen format to radio-button sections (D Ferguson)
 * v0.03.0031 2024-01-26 Setup Citation table, Memo, Sentence areas properly (D Ferguson)
 * 			  2024-03-05 Add confirmation prompts to delete actions (D Ferguson)
 * 			  2024-03-08 Fix for enpty location name data - line 167 (N. Tolleshaug)
 * 			  2024-03-16 Add minimal PersonSelector for Add/Change Associates (D Ferguson)
 * 			  2024-03-22 New handling of date, location and memo (N. Tolleshaug)
 * 			  2024-04-04 Get full roleData and show correct role (D Ferguson)
 * 			  2024-04-05 Substituted titleType selector with Java code (N. Tolleshaug)
 * 			  2024-05-26 New handling event edit (N. Tolleshaug)
 * 			  2024-05-30 Fix save/Close buttons; add check for unsaved data (D Ferguson)
 * 			  2024-06-10 Remove Sentence text field; add Sentence button (D Ferguson)
 * 			  2024-06-24 Add Event Type button action code (D Ferguson)
 * 			  2024-07-14 New handling of event Hdates (N. Tolleshaug)
 * 			  2024-07-23 NLS conversion (D Ferguson)
 * 			  2024-07-24 Updated for use of HG0590EditDate (N Tolleshaug)
 * 			  2024-07-28 Updated for use of HG0547TypeEvent (N Tolleshaug)
 * 			  2024-08-29 After Event type change, force Save action (D Ferguson)
 * 			  2024-10-05 Removed console output (N Tolleshaug)
 * 			  2024-10-25 make date fields non-editable by keyboard (D Ferguson)
 * 			  2024-11-03 Removed SwingUtility for table cell focus (D Ferguson)
 * 			  2024-11-19 Updated location style handling (N. Tolleshaug)
 * 			  2024-12-08 Updated location name TAB handling (N. Tolleshaug, D Ferguson)
 * v0.04.0032 2024-12-29 For Death/Burial group events, set Living=N (D Ferguson)
 * 			  2024-12-31 Add citation data select/up/down code (D Ferguson)
 * 			  2025-01-17 Add call to EditCitation (D Ferguson)
 *  		  2025-02-12 Added code for event citiation (N. Tolleshaug)
 *  		  2025-02-14 Added activate HG0555EditCitation (N. Tolleshaug)
 *  		  2025-02-21 Populate citation data and update (N. Tolleshaug)
 *  		  2025-02-25 Add/Update and delete event citation (N. Tolleshaug)
 *  		  2025-03-19 Numerical values for ACCURACY use TINYINT (N. Tolleshaug)
 * 			  2025-03-20 Adjust Citation table column size/alignment (D Ferguson)
 *			  2025-04-21 Handle processing of GUI Seq when loading citations (D Ferguson)
 *			  2025-04-26 Unknown modification by for partner citation (D Ferguson)
 *			  2025-04-27 Moved button save listener to new class HG0547AddEvent (N. Tolleshaug)
 *			  2025-05-08 Updated for save data for new event (N.Tolleshaug)
 *            2025-05-09 Reload associate and citation event add/edit(N.Tolleshaug)
 *            2025-05-10 Do not set btn_Save for citation deletes (D Ferguson)
 *            2025-05-11 Updated close action code (N.Tolleshaug)
 *            2025-05-11 Update remove only added assocs and citations if close (N. Tolleshaug)
 *            2025-05-16 Put all action buttons on bottom row (D Ferguson)
 *            2025-05-17 Updated partner event roles (N. Tolleshaug)
 * 		  	  2025-05-24 Changes to show key people & roles in screen top panel (D Ferguson)
 * 		  	  2025-05-25 Get EvntKeyAssocMin and pass to HG0555EditCitations (D Ferguson)
 * 		  	  2025-06-15 Changed from string sep with "/" to String[] (N. Tolleshaug)
 * 		  	  2025-06-24 Load editSentence GUI via btn_Sentence (D Ferguson)
 * 		  	  2025-07-06 Pass roleName to HG0548EditSentence (D Ferguson)
 * 		  	  2025-07-13 Pass sexCode to HG0548EditSentence (D Ferguson
 * 		  	  2025-11-01 Modified name for createLocationRecord (N.Tolleshaug)
 * 		  	  2026-01-01 Updated code for pointer to HBEventRoleManager (N. Tolleshaug)
 * 		  	  2026-01-20 Log all catch blocks and other msgs (D Ferguson)
 * 		  	  2026-02-17 Added get methods for sentence building (N. Tolleshaug)
 * 		  	  2026-02-18 Allow Memo/Citation panels to expand in sync (D Ferguson)
 * v0.05.0033 2026-04-24 Ensure memo textarea handles large text block (D Ferguson)
 * 			  2026-05-19 Fix 33.21 stop screen resizing after citation delete (D Ferguson)
 * 			  2026-06-17 Allow editing of Memo text in a large new panel (D Ferguson)
 * 			  2026-06-22 Added event images to media card (N. Tolleshaug)
 * v0.05.0034 2026-07-18 Adjusted Primary marker formats to be [Pn]  (D Ferguson)
 * 			  2026-07-29 Remove 'setenceRole - not needed for EditSentence (D Ferguson)
 * 			  2026-08-05 Handling LOCAL sentences with ownerTypes (N. Tolleshaug)
 * 			  2026-08-15 Add comboboxes for Preferred Name settings (D Ferguson)
 * 			  2026-08-19 Modified for handling preferred name (N.Tolleshaug)
 * 			  2026-08-23 Updated for save preferred event name (N.Tolleshaug)
 * 	  		  2026-08-29 Fix for add new event (N.Tolleshaug)
 *   		  2026-08-29 Updated for preferred name setting (N.Tolleshaug)
 *    		  2026-08-30 Fix for preferred name setting fallback (N.Tolleshaug)
 *    		  2026-09-02 Pref name Option 1 changed to Primary name (N.Tolleshaug)
 * 			  2026-09-03 Update NLS (D Ferguson)
 * 			  2026-09-30 Fix for HRE Issue 34.18 Close add event (N.Tolleshaug)
 * 			  2026-10-22 Add Assocs table +/-, Up, Down controls (D Ferguson)
 * 			  2026-11-04 Handling of sorting assoc according to sequence number(N. Tolleshaug)
 ********************************************************************************
 * NOTES for incomplete functionality:
 * NOTE07 needs code to handle adding/deleting media items
 * NOTE08 need to check that Min# of Key_Assoc have been selected before saving
 * NOTE09 add Flags support for Events
 ********************************************************************************/

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.KeyboardFocusManager;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EventObject;
import java.util.Vector;

import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.DefaultCellEditor;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.text.DefaultCaret;

import hre.bila.HB0711Logging;
import hre.bila.HBCitationSourceHandler;
import hre.bila.HBEventRoleManager;
import hre.bila.HBException;
import hre.bila.HBMediaHandler;
import hre.bila.HBPersonHandler;
import hre.bila.HBProjectOpenData;
import hre.bila.HBWhereWhenHandler;
import hre.gui.HGlobalCode.JTableCellTabbing;
import hre.gui.HGlobalCode.focusPolicy;
import hre.nls.HG0547Msgs;
import net.miginfocom.swing.MigLayout;

/**
 * Edit Events
 * @author D Ferguson
 * @version v0.05.0034
 * @since 2022-04-07
 */

public class HG0547EditEvent extends HG0450SuperDialog {
	private static final long serialVersionUID = 001L;
	long null_RPID  = 1999999999999999L;
	int dataBaseIndex;
	String citeOwnerType = "T450";		//$NON-NLS-1$

	public HBWhereWhenHandler pointWhereWhenHandler;
	public HBPersonHandler pointPersonHandler;
	public HBCitationSourceHandler pointCitationSourceHandler;
	HBEventRoleManager pointEventRoleManager;
	HBMediaHandler pointMediaHandler;
	HG0547EditEvent pointEditEvent = this;

	public String screenID = "54700";	//$NON-NLS-1$

	// Icons for null media
	Icon peopleIcon = new ImageIcon(getClass().getResource("/hre/images/people-48.png")); //$NON-NLS-1$
    Icon bookIcon = new ImageIcon(getClass().getResource("/hre/images/book-48.png")); //$NON-NLS-1$
    Icon audioIcon = new ImageIcon(getClass().getResource("/hre/images/audio-48.png")); //$NON-NLS-1$
    Icon videoIcon = new ImageIcon(getClass().getResource("/hre/images/video-48.png")); //$NON-NLS-1$
    // For Text area font setting
    Font font = UIManager.getFont("TextArea.font");		//$NON-NLS-1$

	private String className;
	private JPanel contents;
	private int eventGroup = 0;
	private int eventRoleNum;
	private int eventNum;
    public int selectedEventNum;
    public int selectedRoleNum;

	String eventName;
	String roleNamePri = HG0547Msgs.Text_46;   //   Not Set
	String roleNameSec = "";	//$NON-NLS-1$

	String eventPersonName;
	String eventPersonNamePri = "", eventPersonNameSec = "";	//$NON-NLS-1$ //$NON-NLS-2$
	String sexCode;
	int ownerType = 2; // Set owner type event  for LOCAL

	DocumentListener dateTextChange;	// accessed by update
	DocumentListener sortTextChange;	// accessed by update

    JButton btn_Save; 					// added for update
    JTextArea memoText; 				// accessed by update
	DocumentListener memoTextChange;	// accessed by update
    boolean memoEdited = false; 		// Signals memo is edited
    boolean changedLocationNameStyle = false;   // Signals nane style changed
    boolean citationOrderChanged = false;
    boolean associateOrderChanged = false;
    boolean changeEventType = false;
    boolean changedPrefName = false;
    boolean partnerEvent = false;
    int selectedStyleIndex;

    JLabel lbl_actualEvent;
    JLabel lbl_PersonPri;
    JLabel lbl_PersonSec;
    JLabel lbl_rolePri;
    JLabel lbl_roleSec;
    JTable tableLocation;
    JTable tableAssocs;
    String[] tableBirthHeader;
    JComboBox<String> locationNameStyles;
	JComboBox<String> combo_prefName1;
	JComboBox<String> combo_prefName2;
	String[] prefNameOptions1 = {HG0547Msgs.Text_44};		// Primary Name
	String[] prefNameOptions2 = {HG0547Msgs.Text_44};		// Primary Name
	String defaultSetting = prefNameOptions1[0];
	long eventPrefNanePID = null_RPID, personTablePID = null_RPID, primPartnerRPID = null_RPID,
			secPartnerRPID = null_RPID, priPartnerPrefNamePID = null_RPID, secPartnerPrefNamePID = null_RPID;

    TableModelListener eventLocationListener;
    DefaultTableModel citeModel, assocModel;
    JTextField dateText;
    JTextField sortDateText;
    JButton btn_EventType;


    Vector<Long> associatesAddedList = new Vector<>(100,10); // Stores added associate PID's
    Vector<Long> citationAddedList = new Vector<>(100,10); // Stores added citations PID's

	ArrayList<ImageIcon> listImages;
	ArrayList<String> listImagesCaptions;

    Object[][] tableLocationData;
    String [] nameData;
    Object[][] objNameData1; // Stores the name list for selected pre name
    Object[][] objNameData2; // Stores the name list for selected sec name

    Object[][] objEventCiteData;	// Holds citation SourceRef, SourceTitle, Surety list, PID, GUIsequence for each citation
	Object[] objCiteDataToEdit = new Object[2]; // To hold data to pass to Citation editor
   // Object objTempCiteData[] = new Object[2];   // To temporarily hold a row of data when moving rows around
    Object[] objTempCiteData;   // To temporarily hold a row of data when moving rows around
    public Object[][] tableAssocsData;
	//Object[] objAssocDataToEdit = new Object[3]; // To hold data to pass to Assoc editor
    Object[] objTempAssocData;   // To temporarily hold a row of data when moving rows around
    String[] tableAssocsHeader;
    String[] tableCiteHeader;
   	Object[][] roleData;	// Contains Role Name, Role Number, Role Seq.
	Object[][] objAllFlagData;
    boolean locationElementUpdate = false;
    public long locationNamePID = null_RPID;
	long eventTablePID = null_RPID;
	long  partnerTablePID;

	private int rowClicked;
	int keyAssocMin = 0;

	HG0590EditDate editStartDate;
	long startMainYear = 0L;
	String startMainDetails = "";	//$NON-NLS-1$
	long startExtraYear = 0L;
	String startExtraDetails = "";	//$NON-NLS-1$
	String startSortCode = "";		//$NON-NLS-1$
	Object[] startHREDate;
	boolean startDateOK = false;
	long startHDatePID;

	HG0590EditDate sortEndDate;
	long sortMainYear = 0L;
	String sortMainDetails = "";	//$NON-NLS-1$
	long sortExtraYear = 0L;
	String sortExtraDetails = "";	//$NON-NLS-1$
	String sortSortCode = "";		//$NON-NLS-1$
	Object[] sortHREDate;
	boolean sortDateOK = false;
	long sortHDatePID;
	String[] partnerNames;

/**
 * String getClassName()
 * @return className
 */
    public String getClassName() {
    	return className;
    }

/**
 *  Get methods for sentence builder
 */
    public String getPersonName() {
    	return eventPersonName.trim();
    }

    public String getEventDate() {
    	return dateText.getText().trim();
    }

    public Object[][] getLocationData() {
    	return tableLocationData;
    }

    public String getWitnessName() {
    	if (tableAssocsData.length > 0)
    		return (String) tableAssocsData[0][0];
		return "";		//$NON-NLS-1$
    }

    public String getMemoText() {
    	return memoText.getText().trim();
    }

    public int getEventNumber() {
    	return eventNum;
    }

/**
 * Constructor for the dialog
 * @throws HBException
 */
	public HG0547EditEvent(HBProjectOpenData pointOpenProject, int eventNumber, int roleNumber,
							long pointEventPID, long  partnerTablePID, String sexCode) throws HBException {

		if (HGlobal.writeLogs)
			HB0711Logging.logWrite("Action: entering HG0547EditEvent");	//$NON-NLS-1$
		if (HGlobal.DEBUG && HGlobal.writeLogs)
			HB0711Logging.logWrite(" Editing Event: " + eventNumber + " role: " + roleNumber + " PID: " + eventTablePID);	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

	// Set pointOpenproject in super - HG0450SuperDialog
		this.pointOpenProject = pointOpenProject;
		this.eventRoleNum = roleNumber;
		this.eventNum = eventNumber;
		this.eventTablePID = pointEventPID;
		this.partnerTablePID = partnerTablePID;
		this.sexCode = sexCode;
		pointEventRoleManager = pointOpenProject.getEventRoleManager();
		pointEventRoleManager.setSelectedLanguage(HGlobal.dataLanguage);
		dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
	// Setup references
		windowID = screenID;
		helpName = "editevent";	//$NON-NLS-1$
    	className = getClass().getSimpleName();
    	selectedEventNum = eventNumber;
    	selectedRoleNum = roleNumber;
    	this.setResizable(true);
		setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);

	    pointWhereWhenHandler = pointOpenProject.getWhereWhenHandler();
	    pointPersonHandler = pointOpenProject.getPersonHandler();
	    pointCitationSourceHandler = pointOpenProject.getCitationSourceHandler();
	    dataBaseIndex = pointOpenProject.getOpenDatabaseIndex();
	    tableAssocsHeader = pointPersonHandler.setTranslatedData("54700", "1", false); // Person, Role //$NON-NLS-1$ //$NON-NLS-2$
	    tableCiteHeader = pointPersonHandler.setTranslatedData("50500", "1", false); // Source#, Source, 1 2 D P M  //$NON-NLS-1$ //$NON-NLS-2$
	    eventGroup = pointPersonHandler.pointLibraryResultSet.getEventGroup(eventNum, dataBaseIndex);
	    keyAssocMin = pointPersonHandler.pointLibraryResultSet.getKeyAssocMin(eventNum, dataBaseIndex);

	 // set up pictures
		pointMediaHandler = pointOpenProject.getMediaHandler();
		listImages = pointMediaHandler.getImageList();
		listImagesCaptions = pointMediaHandler.getImageCaptionList();

/***************************************
 * Initiate load of Name/Style/Date data
 ***************************************/
	 // Get Name style and start/end dates for an UpdateEvent
	    if (this instanceof HG0547UpdateEvent) {
			String selectString = pointPersonHandler.setSelectSQL("*", pointPersonHandler.eventTable,	//$NON-NLS-1$
					"PID = " + eventTablePID);																//$NON-NLS-1$
			ResultSet eventTable = pointPersonHandler.requestTableData(selectString, dataBaseIndex);
			try {
				eventTable.first();
				startHDatePID = eventTable.getLong("START_HDATE_RPID");		//$NON-NLS-1$
				sortHDatePID = eventTable.getLong("SORT_HDATE_RPID");		//$NON-NLS-1$
				personTablePID = eventTable.getLong("PRIM_ASSOC_RPID");		//$NON-NLS-1$
				eventPrefNanePID = eventTable.getLong("PREF_NAME_RPID");	//$NON-NLS-1$
			} catch (SQLException sqle) {
				if (HGlobal.writeLogs) {
					HB0711Logging.logWrite("ERROR: in HG0547Edit getting personTable: " + sqle.getMessage()); //$NON-NLS-1$
					HB0711Logging.printStackTraceToFile(sqle);
				}
				throw new HBException(" SQL error personNameTable: " + sqle.getMessage());	//$NON-NLS-1$
			}

			// Collect start date Hdate
	    	startHREDate = pointPersonHandler.pointLibraryResultSet.
	    			dateIputHdate(startHDatePID, dataBaseIndex);
	    	if (startHREDate != null) {
				startMainYear = (long) startHREDate[0];
				startMainDetails = (String) startHREDate[1];
				startExtraYear = (long) startHREDate[2];
				startExtraDetails = (String) startHREDate[3];
				startSortCode = (String) startHREDate[4];
	    	}
	    	// Collect end date Hdate
	    	sortHREDate = pointPersonHandler.pointLibraryResultSet.dateIputHdate(sortHDatePID, dataBaseIndex);
	    	if (sortHREDate != null) {
				sortMainYear = (long) sortHREDate[0];
				sortMainDetails = (String) sortHREDate[1];
				sortExtraYear = (long) sortHREDate[2];
				sortExtraDetails = (String) sortHREDate[3];
				sortSortCode = (String) sortHREDate[4];
	    	} else if (startHREDate != null){
				sortMainYear = (long) startHREDate[0];
				sortMainDetails = (String) startHREDate[1];
				sortExtraYear = (long) startHREDate[2];
				sortExtraDetails = (String) startHREDate[3];
				sortSortCode = (String) startHREDate[4];
	    	}
	     }

	 // Set event name
	    eventName = pointWhereWhenHandler.getEventName(eventNumber);

	// Set People name(s), role data
		eventPersonName = pointPersonHandler.getManagedPersonName();
		roleData = pointEventRoleManager.getRolesDataForEvent(eventNumber, "");	//$NON-NLS-1$

    	if (eventGroup == pointPersonHandler.marrGroup || eventGroup == pointPersonHandler.divorceGroup) {
    		partnerEvent = true;
			String selectString = pointPersonHandler.setSelectSQL("*", pointPersonHandler.personPartnerTable,	//$NON-NLS-1$
					"PID = " + partnerTablePID);																//$NON-NLS-1$
			ResultSet partnerTableRS = pointPersonHandler.requestTableData(selectString, dataBaseIndex);
			personTablePID = pointOpenProject.getSelectedPersonPID();
			try {
				partnerTableRS.first();
				primPartnerRPID = partnerTableRS.getLong("PRI_PARTNER_RPID");					//$NON-NLS-1$
				objNameData1 = pointPersonHandler.preparePersonNameTable(primPartnerRPID, false);
				priPartnerPrefNamePID = partnerTableRS.getLong("PRPRI_NAME_RPID");				//$NON-NLS-1$
				if (personTablePID == primPartnerRPID) {
					secPartnerRPID = partnerTableRS.getLong("SEC_PARTNER_RPID");				//$NON-NLS-1$
					objNameData2 = pointPersonHandler.preparePersonNameTable(secPartnerRPID, false);
					secPartnerPrefNamePID = partnerTableRS.getLong("PRSEC_NAME_RPID");			//$NON-NLS-1$
				} else {
					primPartnerRPID = partnerTableRS.getLong("SEC_PARTNER_RPID");				//$NON-NLS-1$
					objNameData1 = pointPersonHandler.preparePersonNameTable(primPartnerRPID, false);
					priPartnerPrefNamePID = partnerTableRS.getLong("PRSEC_NAME_RPID");			//$NON-NLS-1$
					secPartnerRPID = partnerTableRS.getLong("PRI_PARTNER_RPID");				//$NON-NLS-1$
					objNameData2 = pointPersonHandler.preparePersonNameTable(secPartnerRPID, false);
					secPartnerPrefNamePID = partnerTableRS.getLong("PRPRI_NAME_RPID");			//$NON-NLS-1$
				}
			} catch (SQLException sqle) {
				if (HGlobal.writeLogs) {
					HB0711Logging.logWrite("ERROR: in HG0547Edit getting partner data: " + sqle.getMessage()); //$NON-NLS-1$
					HB0711Logging.printStackTraceToFile(sqle);
				}
			}
    // Get and extract the partner names and roles, check for No name and mark with [P1] or [P2]
    		partnerNames = pointWhereWhenHandler.getPartnerNames(partnerTablePID);
    			eventPersonNamePri = partnerNames[0].trim();
    			eventPersonNameSec = partnerNames[1].trim();
    			roleNamePri = "(" + partnerNames[2] + ")    [P1]"; //$NON-NLS-1$ //$NON-NLS-2$
    			roleNameSec = "(" + partnerNames[3] + ")    [P2]";	//$NON-NLS-1$ //$NON-NLS-2$
    	} else {
			eventPersonNamePri = eventPersonName;
			roleNamePri = "(" + pointWhereWhenHandler.getEventRoleName(eventNumber, roleNumber) + ")     [P1]"; //$NON-NLS-1$ //$NON-NLS-2$
		//  Load data for preferred name setting
			if (pointEditEvent instanceof HG0547AddEvent)
				objNameData1 = pointPersonHandler.preparePersonNameTable(pointOpenProject.getSelectedPersonPID(), false);
			else
				objNameData1 = pointPersonHandler.preparePersonNameTable(personTablePID, false);
    	}
		if (HGlobal.DEBUG && HGlobal.writeLogs)
			HB0711Logging.logWrite("Action: in HG0547Edit Event " + eventName + " partners " + eventPersonNamePri + ", " + eventPersonNameSec); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

	 // Load ALL current Assocs Names, current roles
		tableAssocsData = pointWhereWhenHandler.getAssociateTable();

/************************************
 * Setup main panel and its contents
 ***********************************/
		contents = new JPanel();
		setContentPane(contents);
		contents.setLayout(new MigLayout("insets 10", "[]10[grow]", "[grow]10[]")); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

    	JToolBar toolBar = new JToolBar();
    	toolBar.setFloatable(false);
    	toolBar.setAlignmentX(Component.LEFT_ALIGNMENT);
    	toolBar.add(Box.createHorizontalGlue());
    	// Add HG0450 icons
		toolBar.add(btn_Remindericon);
		toolBar.add(btn_Helpicon);
		contents.add(toolBar, "north");	//$NON-NLS-1$

/**************************************
 * Setup leftPanel radio button contents
 **************************************/
		JPanel leftPanel = new JPanel();
		leftPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		contents.add(leftPanel, "cell 0 0, growx, aligny top");	//$NON-NLS-1$
		leftPanel.setLayout(new MigLayout("insets 5", "[]", "[]10[]10[]10[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JLabel lbl_EditType = new JLabel(HG0547Msgs.Text_2);		// Edit Item
		leftPanel.add(lbl_EditType, "cell 0 0, alignx center");	//$NON-NLS-1$

		JRadioButton radio_Event = new JRadioButton(HG0547Msgs.Text_3);	// Event
		radio_Event.setSelected(true);
		leftPanel.add(radio_Event, "cell 0 1, alignx left");	//$NON-NLS-1$

		JRadioButton radio_Flag = new JRadioButton(HG0547Msgs.Text_4);	// Flags
		leftPanel.add(radio_Flag, "cell 0 2, alignx left");		//$NON-NLS-1$

		JRadioButton radio_Media = new JRadioButton(HG0547Msgs.Text_5);	// Media
		leftPanel.add(radio_Media, "cell 0 3, alignx left");	//$NON-NLS-1$

		ButtonGroup radioGroup = new ButtonGroup();
		radioGroup.add(radio_Event);
		radioGroup.add(radio_Flag);
		radioGroup.add(radio_Media);

/***************************************************
 * Setup rightPanel and a CardLayout of Panels in it
 **************************************************/
		JPanel rightPanel = new JPanel(new CardLayout());
		rightPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		contents.add(rightPanel, "cell 1 0, grow");	//$NON-NLS-1$
		// Define cards of the CardLayout, each card-Panel with its own layout manager
		JPanel cardEvent = new JPanel();
		// This Event layout setup to ensure Memo/Citation sub-panels grow at same rate
		cardEvent.setLayout(new MigLayout(
		        "insets 0, fill",          		//$NON-NLS-1$ // fill ensures vertical growth is shared
		        "[grow, fill]10[grow, fill]",	//$NON-NLS-1$
		        "[]10[]10[grow, fill]"     		//$NON-NLS-1$ // row 2 grows equally for both columns
		));
		rightPanel.add(cardEvent, "EVENT");	//$NON-NLS-1$
		JPanel cardFlags = new JPanel();
		cardFlags.setLayout(new MigLayout("", "[]10[]", "[grow]"));		//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		rightPanel.add(cardFlags, "FLAGS");	//$NON-NLS-1$
		JPanel cardMedia = new JPanel();
		cardMedia.setLayout(new MigLayout("", "[]", "[]20[]"));			//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		rightPanel.add(cardMedia, "MEDIA");	//$NON-NLS-1$

/***************************************************
 * Setup cardPanel for Event
 **************************************************/
	// Event Name/role/date sub-panel
		JPanel topEvntPanel = new JPanel();
		topEvntPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		topEvntPanel.setLayout(new MigLayout("insets 5", "[]10[]10[]20[]10[]50[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		lbl_actualEvent = new JLabel(eventName);
		lbl_actualEvent.setFont(lbl_actualEvent.getFont().deriveFont(lbl_actualEvent.getFont().getStyle() | Font.BOLD));
		topEvntPanel.add(lbl_actualEvent, "cell 0 0");	//$NON-NLS-1$

		lbl_PersonPri = new JLabel(eventPersonNamePri);
		topEvntPanel.add(lbl_PersonPri, "cell 1 0, alignx left");	//$NON-NLS-1$
		lbl_PersonSec = new JLabel(eventPersonNameSec);
		topEvntPanel.add(lbl_PersonSec, "cell 1 1, alignx left");	//$NON-NLS-1$

		lbl_rolePri = new JLabel(roleNamePri);
		topEvntPanel.add(lbl_rolePri, "cell 2 0, alignx left");	//$NON-NLS-1$
		lbl_roleSec = new JLabel(roleNameSec);
		topEvntPanel.add(lbl_roleSec, "cell 2 1, alignx left");	//$NON-NLS-1$

		JLabel lbl_Date = new JLabel(HG0547Msgs.Text_7);	// Date:
		topEvntPanel.add(lbl_Date, "cell 3 0, alignx right");	//$NON-NLS-1$

		dateText = new JTextField(" ");	//$NON-NLS-1$
		dateText.setColumns(15);
		dateText.setEditable(false);		// ensure field cannot be edited from keyboard
		dateText.setBackground(UIManager.getColor("TextField.background"));  //$NON-NLS-1$
		topEvntPanel.add(dateText, "cell 4 0");	//$NON-NLS-1$

		JLabel lbl_sortDate = new JLabel(HG0547Msgs.Text_8);	// Sort Date:
		topEvntPanel.add(lbl_sortDate, "cell 3 1");	//$NON-NLS-1$

		sortDateText = new JTextField(" ");	//$NON-NLS-1$
		sortDateText.setColumns(15);
		sortDateText.setEditable(false);		// ensure field cannot be edited from keyboard
		sortDateText.setBackground(UIManager.getColor("TextField.background"));  //$NON-NLS-1$
		topEvntPanel.add(sortDateText, "cell 4 1");	//$NON-NLS-1$

		JLabel lbl_prefName1 = new JLabel(HG0547Msgs.Text_49);		// Preferred Name:
		topEvntPanel.add(lbl_prefName1, "cell 5 0");	//$NON-NLS-1$

// Set up list of pref person names and select preferred
		int selectedIndex = 0;
		int rows = 0;
		if (objNameData1 != null) rows = objNameData1.length;
		prefNameOptions1 = new String[rows + 1];
		prefNameOptions1[0] = defaultSetting;
		for (int i = 0; i < rows; i++) {
			prefNameOptions1[i + 1] = (String) objNameData1[i][1];
			if (partnerEvent) {
				if (personTablePID == primPartnerRPID)
					if (priPartnerPrefNamePID == (long) objNameData1[i][3])  selectedIndex = i + 1;
				else
					if (secPartnerPrefNamePID == (long) objNameData1[i][3])  selectedIndex = i + 1;
			} else {
				if (eventPrefNanePID == (long) objNameData1[i][3])  selectedIndex = i + 1;
			}
		}

		DefaultComboBoxModel<String> comboNameModel1
						= new DefaultComboBoxModel<>(prefNameOptions1);
		combo_prefName1 = new JComboBox<>(comboNameModel1);
		combo_prefName1.setSelectedIndex(selectedIndex); // Set preferred name for event
		topEvntPanel.add(combo_prefName1, "cell 5 0");	//$NON-NLS-1$

		JLabel lbl_prefName2 = new JLabel(HG0547Msgs.Text_49);		// Preferred Name:
		topEvntPanel.add(lbl_prefName2, "cell 5 1");	//$NON-NLS-1$

		if (partnerEvent) {
		// Set up list of sec person names and select preferred
			selectedIndex = 0;
			rows = 0;
			if (objNameData2 != null) rows = objNameData2.length;
			prefNameOptions2 = new String[rows + 1];
			prefNameOptions2[0] = defaultSetting;
			for (int i = 0; i < rows; i++) {
				prefNameOptions2[i + 1] = (String) objNameData2[i][1];
				if (personTablePID == primPartnerRPID)
					if (priPartnerPrefNamePID == (long) objNameData2[i][3])  selectedIndex = i + 1;
				else
					if (secPartnerPrefNamePID == (long) objNameData2[i][3])  selectedIndex = i + 1;
			}
		}

		DefaultComboBoxModel<String> comboNameModel2 = new DefaultComboBoxModel<>(prefNameOptions2);
		combo_prefName2 = new JComboBox<>(comboNameModel2);
		topEvntPanel.add(combo_prefName2, "cell 5 1");	//$NON-NLS-1$
		if (partnerEvent) combo_prefName2.setSelectedIndex(selectedIndex); // Set preferred name for event

		//if (eventPersonNameSec.isEmpty() || partnerNames[1].trim().equals(HGlobalMsgs.Text_21.trim())) {		// No name recorded
		if (eventPersonNameSec.isEmpty() || secPartnerRPID == null_RPID) { // No name recorded
			lbl_prefName2.setVisible(false);		// only show for marriage events unless partner is a no name
			combo_prefName2.setVisible(false);
		}

		cardEvent.add(topEvntPanel, "cell 0 0 2, aligny top");	//$NON-NLS-1$

	// Setup Assoc/Roles sub-panel
		JPanel midLeftEvntPanel = new JPanel();
		midLeftEvntPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		midLeftEvntPanel.setLayout(new MigLayout("insets 5", "[][]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JLabel lbl_Assocs = new JLabel(HG0547Msgs.Text_9);	// Associates of this Event:
		lbl_Assocs.setFont(lbl_Assocs.getFont().deriveFont(lbl_Assocs.getFont().getStyle() | Font.BOLD));
		midLeftEvntPanel.add(lbl_Assocs, "cell 0 0");	//$NON-NLS-1$

		JButton btn_AddAssoc = new JButton("+"); //$NON-NLS-1$
		btn_AddAssoc.setFont(new Font("Arial", Font.BOLD, 12)); //$NON-NLS-1$
		btn_AddAssoc.setMaximumSize(new Dimension(24, 24));
		btn_AddAssoc.setEnabled(true);
		midLeftEvntPanel.add(btn_AddAssoc, "cell 0 0, alignx center, aligny top, gapx 50"); //$NON-NLS-1$

		JButton btn_DelAssoc = new JButton("-"); //$NON-NLS-1$
		btn_DelAssoc.setFont(new Font("Arial", Font.BOLD, 12));	//$NON-NLS-1$
		btn_DelAssoc.setMaximumSize(new Dimension(24, 24));
		btn_DelAssoc.setEnabled(false);
		midLeftEvntPanel.add(btn_DelAssoc, "cell 0 0, aligny top"); //$NON-NLS-1$

		ImageIcon upAssoc = new ImageIcon(getClass().getResource("/hre/images/arrow_up16.png")); //$NON-NLS-1$
		JButton btn_UpAssoc = new JButton(upAssoc);
		btn_UpAssoc.setVerticalAlignment(SwingConstants.TOP);
		btn_UpAssoc.setMaximumSize(new Dimension(20, 20));
		btn_UpAssoc.setEnabled(false);
		midLeftEvntPanel.add(btn_UpAssoc, "cell 0 0, aligny top, gapx 10"); //$NON-NLS-1$

		ImageIcon downAssoc = new ImageIcon(getClass().getResource("/hre/images/arrow_down16.png")); //$NON-NLS-1$
		JButton btn_DownAssoc = new JButton(downAssoc);
		btn_DownAssoc.setVerticalAlignment(SwingConstants.TOP);
		btn_DownAssoc.setMaximumSize(new Dimension(20, 20));
		btn_DownAssoc.setEnabled(false);
		midLeftEvntPanel.add(btn_DownAssoc, "cell 0 0, aligny top"); //$NON-NLS-1$

		// Create scrollpane and table for the Assoc/Role data
		assocModel = new DefaultTableModel (tableAssocsData, tableAssocsHeader);
		tableAssocs = new JTable(assocModel) {
			private static final long serialVersionUID = 1L;
				@Override
				public Dimension getPreferredScrollableViewportSize() {
				    return new Dimension(super.getPreferredSize().width,
					    		10 * super.getRowHeight());
				}
				@Override
				public boolean isCellEditable(int row, int col) {
					return false;
				}
		};

		tableAssocs.getColumnModel().getColumn(0).setMinWidth(80);
		tableAssocs.getColumnModel().getColumn(0).setPreferredWidth(250);		// person name
		tableAssocs.getColumnModel().getColumn(1).setMinWidth(50);
		tableAssocs.getColumnModel().getColumn(1).setPreferredWidth(150);		// Role
		tableAssocs.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

		assocModel = (DefaultTableModel) tableAssocs.getModel();

		JTableHeader persHeader = tableAssocs.getTableHeader();
		persHeader.setOpaque(false);
		ListSelectionModel persSelectionModel = tableAssocs.getSelectionModel();
		persSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

	// Setup scrollpane and add to assoc panel
		tableAssocs.setFillsViewportHeight(true);
		JScrollPane persScrollPane = new JScrollPane(tableAssocs);
		persScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		persScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
		// Setup tabbing within table against all rows, cols
		if (tableAssocs.getRowCount() > 0)
			JTableCellTabbing.setTabMapping(tableAssocs, 0, tableAssocs.getRowCount(), 0, 2);
		midLeftEvntPanel.add(persScrollPane, "cell 0 1 2");	//$NON-NLS-1$

		cardEvent.add(midLeftEvntPanel, "cell 0 1, aligny top");	//$NON-NLS-1$

	// Setup Location sub-panel
		JPanel midRightEvntPanel = new JPanel();
		midRightEvntPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		midRightEvntPanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JLabel lbl_Styles = new JLabel(HG0547Msgs.Text_10);	// Location Style:
		lbl_Styles.setFont(lbl_Styles.getFont().deriveFont(lbl_Styles.getFont().getStyle() | Font.BOLD));
		midRightEvntPanel.add(lbl_Styles, "cell 0 0, alignx left");	//$NON-NLS-1$
		DefaultComboBoxModel<String> comboLocnModel
									= new DefaultComboBoxModel<>(pointWhereWhenHandler.getLocationStyles());
		locationNameStyles = new JComboBox<>(comboLocnModel);
		locationNameStyles.setSelectedIndex(pointWhereWhenHandler.getDefaultLocationStyleIndex());
		midRightEvntPanel.add(locationNameStyles, "cell 0 0, gapx 10");	//$NON-NLS-1$

	// Create scrollpane and table for the Location data entry
		tableLocation = new JTable() {
			private static final long serialVersionUID = 1L;
				@Override
				public Dimension getPreferredScrollableViewportSize() {
					  return new Dimension(super.getPreferredSize().width,
					    		super.getRowCount() * super.getRowHeight());
					 }
				@Override
				public boolean isCellEditable(int row, int col) {
					if (col == 1) return true;
					return false;
				}
				@Override
				public boolean editCellAt(int row, int col, EventObject e) {
					if (col == 0) return false;
				    boolean result = super.editCellAt(row, col, e);
				    final Component editor = getEditorComponent();
				    if (e != null && e instanceof MouseEvent) {
				        ((JTextField)editor).requestFocus();
				        ((JTextField)editor).getCaret().setVisible(true);
				    }
				    return result;
				}
				@Override
				public Component prepareRenderer(TableCellRenderer renderer, int row, int col)  {
					Component cell = super.prepareRenderer(renderer, row, col);
					// For the Selected cell we let the editor take over with no highlights
					if (col == 1) cell.setCursor(Cursor.getDefaultCursor());
					cell.setBackground((Color) UIManager.get("Table.background"));		//$NON-NLS-1$
					cell.setForeground((Color) UIManager.get("Table.foreground"));		//$NON-NLS-1$
					return cell;
				}
			};

		int defaultLocationNameStyle = pointWhereWhenHandler.getDefaultLocationStyleIndex();
		locationNameStyles.setSelectedIndex(defaultLocationNameStyle);
		tableLocationData = pointWhereWhenHandler.getLocationDataTable(defaultLocationNameStyle);
		tableBirthHeader = pointWhereWhenHandler.getEventLocationTableHeader();
		tableLocation.setModel(new DefaultTableModel(tableLocationData, tableBirthHeader));

	// Make table single-click editable
		((DefaultCellEditor) tableLocation.getDefaultEditor(Object.class)).setClickCountToStart(1);
		// and make loss of focus on a cell terminate the edit
		tableLocation.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);	//$NON-NLS-1$

		tableLocation.getColumnModel().getColumn(0).setMinWidth(80);
		tableLocation.getColumnModel().getColumn(0).setPreferredWidth(120);
		tableLocation.getColumnModel().getColumn(1).setMinWidth(100);
		tableLocation.getColumnModel().getColumn(1).setPreferredWidth(300);
		tableLocation.setAutoCreateColumnsFromModel(false);	// preserve column setup
		tableLocation.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		JTableHeader nameHeader = tableLocation.getTableHeader();
		nameHeader.setOpaque(false);
		ListSelectionModel nameSelectionModel = tableLocation.getSelectionModel();
		nameSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	// Setup scrollpane and add to Name panel
		tableLocation.setFillsViewportHeight(true);
		JScrollPane nameScrollPane = new JScrollPane(tableLocation);
		nameScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		nameScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
	// Setup tabbing within table against all rows but only column 1
		if (tableLocation.getRowCount() > 0) {
			JTableCellTabbing.setTabMapping(tableLocation, 0, tableLocation.getRowCount(), 1, 1);
		}
		midRightEvntPanel.add(nameScrollPane, "cell 0 1");	//$NON-NLS-1$

		cardEvent.add(midRightEvntPanel, "cell 1 1, aligny top");	//$NON-NLS-1$

	// Setup Memo sub-panel
		JPanel botmLeftEvntPanel = new JPanel();
		botmLeftEvntPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		botmLeftEvntPanel.setLayout(new MigLayout("insets 5", "[grow]", "[]5[grow, fill]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JButton btn_Memo = new JButton(HG0547Msgs.Text_11);	// Memo:
		btn_Memo.setFont(btn_Memo.getFont().deriveFont(btn_Memo.getFont().getStyle() | Font.BOLD));
		botmLeftEvntPanel.add(btn_Memo, "cell 0 0, align left");	//$NON-NLS-1$

		memoText = new JTextArea(6, 40);		// force a row size so that adding a text block still computes properly
		memoText.setWrapStyleWord(true);
		memoText.setLineWrap(true);
		memoText.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, null); //kill tabs in text area
		memoText.setFocusTraversalKeys(KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, null);
		((DefaultCaret)memoText.getCaret()).setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
	    memoText.setFont(new Font(font.getName(), font.getStyle(), font.getSize()));  // Set text size/font to current JTattoo setting
	    memoText.setBackground(UIManager.getColor("Table.background"));	//$NON-NLS-1$	// match table background
	    memoText.setBorder(new JTable().getBorder());		// match Table border
	// Setup scrollpane with textarea and starter size
		JScrollPane memoTextScroll = new JScrollPane(memoText);
		memoTextScroll.setMinimumSize(new Dimension(200, 80));

		memoTextScroll.getViewport().setOpaque(false);
		memoTextScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);  // Vert scroll if needed
		memoTextScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		memoText.setCaretPosition(0);	// set scrollbar to top
		botmLeftEvntPanel.add(memoTextScroll, "cell 0 1, grow, push");		//$NON-NLS-1$

		cardEvent.add(botmLeftEvntPanel, "cell 0 2, grow, push");			//$NON-NLS-1$

	// Setup Citation sub-panel
		JPanel botmRightEvntPanel = new JPanel();
		botmRightEvntPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		botmRightEvntPanel.setLayout(new MigLayout("insets 5", "[grow][grow][80!]", "[]5[grow, fill]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JLabel lbl_Citation = new JLabel(HG0547Msgs.Text_12);	// Citation:
		lbl_Citation.setFont(lbl_Citation.getFont().deriveFont(lbl_Citation.getFont().getStyle() | Font.BOLD));
		botmRightEvntPanel.add(lbl_Citation, "cell 0 0, align left");	//$NON-NLS-1$

		JButton btn_AddCite = new JButton("+"); //$NON-NLS-1$
		btn_AddCite.setFont(new Font("Arial", Font.BOLD, 12)); //$NON-NLS-1$
		btn_AddCite.setMaximumSize(new Dimension(24, 24));
		btn_AddCite.setEnabled(true);
		botmRightEvntPanel.add(btn_AddCite, "cell 1 0, alignx center, aligny top"); //$NON-NLS-1$

		JButton btn_DelCite = new JButton("-"); //$NON-NLS-1$
		btn_DelCite.setFont(new Font("Arial", Font.BOLD, 12));	//$NON-NLS-1$
		btn_DelCite.setMaximumSize(new Dimension(24, 24));
		btn_DelCite.setEnabled(false);
		botmRightEvntPanel.add(btn_DelCite, "cell 1 0, aligny top"); //$NON-NLS-1$

		ImageIcon upArrow = new ImageIcon(getClass().getResource("/hre/images/arrow_up16.png")); //$NON-NLS-1$
		JButton btn_UpCite = new JButton(upArrow);
		btn_UpCite.setVerticalAlignment(SwingConstants.TOP);
		btn_UpCite.setToolTipText(HG0547Msgs.Text_13);	// Moves Citation up the list
		btn_UpCite.setMaximumSize(new Dimension(20, 20));
		btn_UpCite.setEnabled(false);
		botmRightEvntPanel.add(btn_UpCite, "cell 1 0, aligny top, gapx 10"); //$NON-NLS-1$

		ImageIcon downArrow = new ImageIcon(getClass().getResource("/hre/images/arrow_down16.png")); //$NON-NLS-1$
		JButton btn_DownCite = new JButton(downArrow);
		btn_DownCite.setVerticalAlignment(SwingConstants.TOP);
		btn_DownCite.setToolTipText(HG0547Msgs.Text_14);	// Moves Citation down the list
		btn_DownCite.setMaximumSize(new Dimension(20, 20));
		btn_DownCite.setEnabled(false);
		botmRightEvntPanel.add(btn_DownCite, "cell 1 0, aligny top"); //$NON-NLS-1$

		JLabel lbl_Surety = new JLabel(HG0547Msgs.Text_15);	// Surety
		botmRightEvntPanel.add(lbl_Surety, "cell 2 0");	//$NON-NLS-1$

		// Create scrollpane and get table data for all the Citations
		objEventCiteData = pointCitationSourceHandler.getCitationSourceData(eventTablePID, "T450");	//$NON-NLS-1$
		// and sort it on GUI sequence
		Arrays.sort(objEventCiteData, (o1, o2) -> Integer.compare((Integer) o1[4], (Integer) o2[4]));
		citeModel = new DefaultTableModel(objEventCiteData, tableCiteHeader);
		JTable tableCite = new JTable(citeModel) {
			private static final long serialVersionUID = 1L;
				@Override
				public Dimension getPreferredScrollableViewportSize() {
					// Force a 4-row table, even if empty
					int r = super.getRowCount();
					if (r < 4)	r = 4;
					return new Dimension(super.getPreferredSize().width,
					    		r * super.getRowHeight());
					 }
				@Override
				public boolean isCellEditable(int row, int col) {
						return false;
				}
			};
		tableCite.getColumnModel().getColumn(0).setMinWidth(30);
		tableCite.getColumnModel().getColumn(0).setPreferredWidth(50);
		tableCite.getColumnModel().getColumn(1).setMinWidth(100);
		tableCite.getColumnModel().getColumn(1).setPreferredWidth(290);
		tableCite.getColumnModel().getColumn(2).setMinWidth(80);
		tableCite.getColumnModel().getColumn(2).setPreferredWidth(80);
		tableCite.setAutoCreateColumnsFromModel(false);	// preserve column setup
		JTableHeader citeHeader = tableCite.getTableHeader();
		citeHeader.setOpaque(false);
		ListSelectionModel citeSelectionModel = tableCite.getSelectionModel();
		citeSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	// Setup scrollpane and add to Name panel
		tableCite.setFillsViewportHeight(true);
		JScrollPane citeScrollPane = new JScrollPane(tableCite);
		citeScrollPane.setFocusTraversalKeysEnabled(false);
		citeScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
		citeScrollPane.setMinimumSize(new Dimension(200, 80));

	// Set Source#, Surety to be center-aligned
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
		tableCite.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		tableCite.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
	// Setup tabbing within table against all rows but only column 1, 2
		if (tableCite.getRowCount() > 0)
			JTableCellTabbing.setTabMapping(tableCite, 0, tableCite.getRowCount(), 1, 2);
	// Add to Event panel
		botmRightEvntPanel.add(citeScrollPane, "cell 0 1 3 1, grow, push");	//$NON-NLS-1$

		cardEvent.add(botmRightEvntPanel, "cell 1 2, grow, push");			//$NON-NLS-1$

/***************************************
 * Setup cardFlags for Flags
 **************************************/
		JLabel lbl_Flag = new JLabel("Flags not yet implemented for Events");	//NOTE09	//$NON-NLS-1$
		cardFlags.add(lbl_Flag, "cell 1 0");				//$NON-NLS-1$

/***************************************
 * Setup cardMedia for Media
 **************************************/
		JButton btn_Text = new JButton(HG0547Msgs.Text_19);		// Add Image	//NOTE07
		cardMedia.add(btn_Text, "cell 0 0");				//$NON-NLS-1$

		JButton btn_Image = new JButton(HG0547Msgs.Text_20);		// Add Text	//NOTE07
		cardMedia.add(btn_Image, "cell 0 0, gapx 20");		//$NON-NLS-1$

		JButton btn_Audio = new JButton(HG0547Msgs.Text_21);		// Add Audio	//NOTE07
		cardMedia.add(btn_Audio, "cell 0 0, gapx 20");		//$NON-NLS-1$

		JButton btn_Video = new JButton(HG0547Msgs.Text_22);		// Add Video	//NOTE07
		cardMedia.add(btn_Video, "cell 0 0, gapx 20"); 		//$NON-NLS-1$

	 // Define a media panel
    	JPanel mediaPanel = new JPanel();

    	//System.out.println(" Number of listImages for event: " + listImages.size());
		if (HGlobal.DEBUG && HGlobal.writeLogs)
			HB0711Logging.logWrite("Status: in HG0547 number of Images: " + pointMediaHandler.getNumberOfImages()); //$NON-NLS-1$

	// Add event images to mediaPanel
        if (listImages.size() > 0) {
            for (int i = 0; i < listImages.size(); i++) {
	    		JPanel imagePanel = new JPanel();
	    		imagePanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
	    		imagePanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
	            JLabel image = new JLabel();
	            ImageIcon exhibitImage = listImages.get(i);
	        	if (exhibitImage != null) image = new JLabel(exhibitImage);
	    		imagePanel.add(image, "cell 0 0, alignx center");	//$NON-NLS-1$

	    	// Collect image captions
	    		JTextArea txt_Image = new JTextArea(listImagesCaptions.get(i));
	    		//System.out.println(" Caption: " + listImagesCaptions.get(i));
	    		txt_Image.setLineWrap(true);
	    		txt_Image.setWrapStyleWord(true);
        		txt_Image.setEditable(false);
	    		txt_Image.setSize(200,22);
	    		int lines = txt_Image.getLineCount();
	    		if (lines > 5) lines = 5;
	    		JScrollPane captionPane = new JScrollPane(txt_Image);
	    		captionPane.setPreferredSize(new Dimension(200, 22*lines));
	    		imagePanel.add(captionPane, "cell 0 1");		//$NON-NLS-1$
	    		mediaPanel.add(imagePanel, "cell 0 1");		//$NON-NLS-1$
            }
        } else {	// Add image icon with 'not present' msg
			JPanel imagePanel = new JPanel();
			imagePanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
			imagePanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
	        JLabel image = new JLabel(peopleIcon);
			imagePanel.add(image, "cell 0 0, alignx center");	//$NON-NLS-1$
			JTextArea txt_Image = new JTextArea(HG0547Msgs.Text_23);		//   No Image files present
			txt_Image.setLineWrap(true);
			txt_Image.setWrapStyleWord(true);
			txt_Image.setEditable(false);
			txt_Image.setSize(150,22);
	   		imagePanel.add(txt_Image, "cell 0 1");		//$NON-NLS-1$
	   		mediaPanel.add(imagePanel, "cell 0 1");		//$NON-NLS-1$
        }

		// Add text icon with 'not present' msg
   		JPanel textPanel = new JPanel();
		textPanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		textPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		JLabel lbl_Text = new JLabel(bookIcon);
		textPanel.add(lbl_Text, "cell 0 0, alignx center");	//$NON-NLS-1$
		JTextArea txt_Text = new JTextArea(HG0547Msgs.Text_24);		//   No Text files present
		txt_Text.setLineWrap(true);
		txt_Text.setWrapStyleWord(true);
		txt_Text.setEditable(false);
		txt_Text.setSize(150,22);
   		textPanel.add(txt_Text, "cell 0 1");		//$NON-NLS-1$
   		mediaPanel.add(textPanel, "cell 0 1");		//$NON-NLS-1$

   		JPanel audioPanel = new JPanel();
		audioPanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		audioPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		JLabel lbl_Audio = new JLabel(audioIcon);
		audioPanel.add(lbl_Audio, "cell 0 0, alignx center");		//$NON-NLS-1$
		JTextArea txt_Audio = new JTextArea(HG0547Msgs.Text_25);		//   No Audio files present
		txt_Audio.setLineWrap(true);
		txt_Audio.setWrapStyleWord(true);
		txt_Audio.setEditable(false);
		txt_Audio.setSize(150,22);
		audioPanel.add(txt_Audio, "cell 0 1");		//$NON-NLS-1$
		mediaPanel.add(audioPanel, "cell 0 1");		//$NON-NLS-1$

   		JPanel videoPanel = new JPanel();
		videoPanel.setLayout(new MigLayout("insets 5", "[]", "[]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		videoPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		JLabel lbl_Video = new JLabel(videoIcon);
		videoPanel.add(lbl_Video, "cell 0 0, alignx center");	//$NON-NLS-1$
		JTextArea txt_Video = new JTextArea(HG0547Msgs.Text_26);		//    No Video files present
		txt_Video.setLineWrap(true);
		txt_Video.setWrapStyleWord(true);
		txt_Video.setEditable(false);
		txt_Video.setSize(150,22);
		videoPanel.add(txt_Video, "cell 0 1");		//$NON-NLS-1$
		mediaPanel.add(videoPanel, "cell 0 1");		//$NON-NLS-1$

		// Define a scrollPane to hold the mediaPanel and size it
		JScrollPane mediaScrollPane = new JScrollPane(mediaPanel) {
			private static final long serialVersionUID = 001L;
	        @Override
	        public Dimension getPreferredSize() {
	        	int pref_width = tableAssocs.getPreferredSize().width + tableLocation.getPreferredSize().width + 70;	// add room for insets
	            setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	            Dimension dim = new Dimension(pref_width, super.getPreferredSize().height + getHorizontalScrollBar().getSize().height);
	            return dim;
	        }
	    };
	 // Set the scrollPane to open at left (yes the only way to do this is via a runnable!)
	    SwingUtilities.invokeLater(new Runnable() {
	        @Override
	        public void run() {
	            mediaScrollPane.getViewport().setViewPosition(new Point(0, 0));
	        }
	    });

	 // Finally add the mediaScrolling pane to the mediaCard
		cardMedia.add(mediaScrollPane, "cell 0 1");		//$NON-NLS-1$

/*******************************
 * Setup final control buttons
 ******************************/
		// Add Event change button on left
		btn_EventType = new JButton(HG0547Msgs.Text_6);	// Change Event Type
		contents.add(btn_EventType, "cell 1 1, alignx left");	//$NON-NLS-1$

		// Add Sentence Editor button after that
		JButton btn_Sentence = new JButton(HG0547Msgs.Text_16);	// Sentence Editor
		btn_Sentence.setToolTipText(HG0547Msgs.Text_17);
		contents.add(btn_Sentence, "cell 1 1, gapx 20, alignx left"); //$NON-NLS-1$

		// Add save/Updae and Close buttons at right
		btn_Save = new JButton(HG0547Msgs.Text_27);		// Save
		btn_Save.setToolTipText(HG0547Msgs.Text_28);	// Save the edited Event data
		btn_Save.setEnabled(false);
		contents.add(btn_Save, "cell 1 1, align right, gapx 20, tag ok"); //$NON-NLS-1$

		JButton btn_Close = new JButton(HG0547Msgs.Text_29);	// Close
		btn_Close.setToolTipText(HG0547Msgs.Text_30);	// Close this screen
		contents.add(btn_Close, "cell 1 1, align right, gapx 20, tag cancel"); //$NON-NLS-1$

//*******************
// Setup Focus Policy
//*******************
        Vector<Component> focusOrder = new Vector<>();
        focusOrder.add(btn_EventType);
        focusOrder.add(dateText);
        focusOrder.add(sortDateText);
        focusOrder.add(tableAssocs);
        focusOrder.add(tableLocation);
        focusOrder.add(memoText);
        focusOrder.add(tableCite);
        contents.setFocusCycleRoot(true);
        contents.setFocusTraversalPolicy(new focusPolicy(focusOrder));
	// Set initial focus of screen
        btn_EventType.requestFocusInWindow();
    // Enable event selection only for update event or select partner event
        if (this instanceof HG0547UpdateEvent || this instanceof HG0547PartnerEvent)
			btn_EventType.setEnabled(true);
		else
			btn_EventType.setEnabled(false);

   // Event type and role need to be changed from partner table
        if (eventGroup == pointWhereWhenHandler.marrGroup || eventGroup == pointWhereWhenHandler.divorceGroup)
			btn_EventType.setEnabled(false);

	// Display the screen
		pack();

/******************
 * ACTION LISTENERS
 ******************/
	// Listener for clicking 'X' on screen
		addWindowListener(new WindowAdapter() {
		    @Override
			public void windowClosing(WindowEvent e)  {
	    		 btn_Close.doClick();
			} // return to main menu
		});

	// Listener to start date to enable save button
		dateText.addMouseListener(new MouseAdapter(){
			@Override
			public void mouseClicked(MouseEvent e){
            	btn_Save.setEnabled(true);
          // Initiate edit date window and preload
            	if (editStartDate != null)
					editStartDate.convertFromHDate(startMainYear, startMainDetails, startExtraYear, startExtraDetails);
				else {
            		editStartDate = new HG0590EditDate(pointOpenDisplay, false, false, false, true);
            		editStartDate.dateType = 1;  // set start date
            		if (startHREDate != null)
						editStartDate.convertFromHDate(startMainYear, startMainDetails, startExtraYear, startExtraDetails);
            	}
           // 	Set position and set visible
    			editStartDate.setModalityType(ModalityType.APPLICATION_MODAL);
    			Point xyDate = dateText.getLocationOnScreen();
    			editStartDate.setLocation(xyDate.x, xyDate.y-50);
    			editStartDate.setVisible(true);
            }
        });

	// Listener to sort date to enable save button
		sortDateText.addMouseListener(new MouseAdapter(){
			@Override
			public void mouseClicked(MouseEvent e) {
            	btn_Save.setEnabled(true);
                // Initiate edit date window and preload
            	if (sortEndDate != null)
					sortEndDate.convertFromHDate(sortMainYear, sortMainDetails, sortExtraYear, sortExtraDetails);
				else {
            		sortEndDate = new HG0590EditDate(pointOpenDisplay, false, false, false, true);
            		sortEndDate.dateType = 3;  // set end date
            		sortEndDate.convertFromHDate(sortMainYear, sortMainDetails, sortExtraYear, sortExtraDetails);
            	}

           // 	Set position and set visible
    			sortEndDate.setModalityType(ModalityType.APPLICATION_MODAL);
    			Point xyDate = sortDateText.getLocationOnScreen();
    			sortEndDate.setLocation(xyDate.x, xyDate.y-50);
    			sortEndDate.setVisible(true);
            }
        });

	// Listener for edits of memoText
		memoTextChange = new DocumentListener() {
	        @Override
	        public void removeUpdate(DocumentEvent e) {
	           	memoEdited = true;
            	btn_Save.setEnabled(true);
	        }
	        @Override
	        public void insertUpdate(DocumentEvent e) {
	           	memoEdited = true;
            	btn_Save.setEnabled(true);
	        }
	        @Override
	        public void changedUpdate(DocumentEvent e) {
	           	memoEdited = true;
            	btn_Save.setEnabled(true);
	        }
	    };
	    memoText.getDocument().addDocumentListener(memoTextChange);

	// Listeners for radio button group items, to show each rightPanel card
		ActionListener actionRadioEvent = new ActionListener() {
		    @Override
			public void actionPerformed(ActionEvent actionEvent) {
		    	  CardLayout cl = (CardLayout)(rightPanel.getLayout());
		    	  cl.show(rightPanel, "EVENT");	//$NON-NLS-1$
		      }
		    };
		ActionListener actionRadioFlag = new ActionListener() {
		    @Override
			public void actionPerformed(ActionEvent actionEvent) {
		    	  CardLayout cl = (CardLayout)(rightPanel.getLayout());
		    	  cl.show(rightPanel, "FLAGS");	//$NON-NLS-1$
		      }
		    };
		ActionListener actionRadioMedia = new ActionListener() {
		    @Override
			public void actionPerformed(ActionEvent actionEvent) {
		    	  CardLayout cl = (CardLayout)(rightPanel.getLayout());
		    	  cl.show(rightPanel, "MEDIA");	//$NON-NLS-1$
		      }
		    };
		// Link the listeners above to the radio buttons
		radio_Event.addActionListener(actionRadioEvent);
		radio_Flag.addActionListener(actionRadioFlag);
		radio_Media.addActionListener(actionRadioMedia);

	// Define ActionListeners for Associates table right-click popupMenus

	// For popupMenu item popChange - Edit the clicked associate
	    ActionListener popChange = new ActionListener() {
	        @Override
			public void actionPerformed(ActionEvent e) {
		// The right-clicked row is passed here in rowClicked
        		int rowInTable = tableAssocs.convertRowIndexToModel(rowClicked);
        		int assocIndex = (int) tableAssocsData[rowInTable][2];
        		String personClicked = (String) tableAssocsData[rowInTable][0];
				try {
					setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
				// Activate HG0507SelectPerson code with event number, to change person at this row of the Assoc table
					HG0507SelectPerson personSelectScreen = pointPersonHandler.activateAssociateEdit(pointOpenProject,
																//pointEditEvent, eventNumber, rowInTable);
																pointEditEvent, eventNumber, assocIndex);
					personSelectScreen.setTitle(HG0547Msgs.Text_31 + personClicked);	// Edit associate:
					personSelectScreen.setModalityType(ModalityType.APPLICATION_MODAL);
					Point xyShow = dateText.getLocationOnScreen();
					personSelectScreen.setLocation(xyShow.x, xyShow.y);
					personSelectScreen.setVisible(true);
					btn_Save.setEnabled(true);
				} catch (HBException hbe) {
					if (HGlobal.writeLogs) {
						HB0711Logging.logWrite("ERROR: in HG0547Edit associate change: " + hbe.getMessage()); //$NON-NLS-1$
						HB0711Logging.printStackTraceToFile(hbe);
					}
				}
				setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
			}
	      };

	// For popupMenu item popMenuDel - Delete the clicked Assoc
	    ActionListener popDel = new ActionListener() {
	        @Override
			public void actionPerformed(ActionEvent e) {
		// The right-clicked row is passed here in rowClicked
        		int rowInTable = tableAssocs.convertRowIndexToModel(rowClicked);
        		int assocIndex = (int) tableAssocsData[rowInTable][2];
        		String personClicked = (String) tableAssocsData[rowInTable][0];
        		if (JOptionPane.showConfirmDialog(tableAssocs, HG0547Msgs.Text_32	// Are you sure you want to delete \n
						  + HG0547Msgs.Text_33 + personClicked +"?",		// associate (name)?	//$NON-NLS-1$
						   HG0547Msgs.Text_34,						// Delete Associate
						   JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION) {
					return;
				}
				try {
					//pointWhereWhenHandler.deleteAssocPerson(rowInTable);
					pointWhereWhenHandler.deleteAssocPerson(assocIndex);
					resetAssociateTable(null_RPID);
				} catch (HBException hbe) {
					if (HGlobal.writeLogs) {
						HB0711Logging.logWrite("ERROR: in HG0547Edit associate delete: " + hbe.getMessage()); //$NON-NLS-1$
						HB0711Logging.printStackTraceToFile(hbe);
					}
				}
	        }
	      };

	// For popupMenu item popMenuAdd - Add Associate
	    ActionListener popAdd = new ActionListener() {
	        @Override
			public void actionPerformed(ActionEvent e) {
				try {
					setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
				// Activate  HG0507SelectPerson code with event number, to load selected person to Assoc table
					HG0507SelectPerson personSelectScreen = pointPersonHandler.activateAssociateAdd(pointOpenProject, pointEditEvent, eventNumber);
					personSelectScreen.setModalityType(ModalityType.TOOLKIT_MODAL);
					Point xyShow = dateText.getLocationOnScreen();
					personSelectScreen.setLocation(xyShow.x-100, xyShow.y);
					personSelectScreen.setVisible(true);
					btn_Save.setEnabled(true);
				} catch (HBException hbe) {
					if (HGlobal.writeLogs) {
						HB0711Logging.logWrite("ERROR: in HG0547Edit associate add: " + hbe.getMessage()); //$NON-NLS-1$
						HB0711Logging.printStackTraceToFile(hbe);
					}
				}
				setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
	        }
	      };

	// Define Assocs popup menu items and actions
	    JMenuItem popMenuEdit = new JMenuItem(HG0547Msgs.Text_35);	// Change this Associate
	    popMenuEdit.addActionListener(popChange);
	    JMenuItem popMenuDel = new JMenuItem(HG0547Msgs.Text_36);	// Delete this Associate
	    popMenuDel.addActionListener(popDel);
	    JMenuItem popMenuAdd = new JMenuItem(HG0547Msgs.Text_37);		// Add new Associate
	    popMenuAdd.addActionListener(popAdd);
	    JMenuItem popMenuAddOnly = new JMenuItem(HG0547Msgs.Text_37);	// Add new Associate
	    popMenuAddOnly.addActionListener(popAdd);
	// Define a right-click popup menu to use in tableAssocs
	    JPopupMenu popupMenuAssoc = new JPopupMenu();
	    popupMenuAssoc.add(popMenuEdit);
	    popupMenuAssoc.add(popMenuDel);
	    popupMenuAssoc.add(popMenuAdd);
	// and a popup menu for anywhere in the table
	    JPopupMenu popupMenuOnlyAdd = new JPopupMenu();
	    popupMenuOnlyAdd.add(popMenuAddOnly);
	// Listener for Assocs table mouse click
	    tableAssocs.addMouseListener(new MouseAdapter() {
			@Override
            public void mousePressed(MouseEvent me) {
	           	if (me.getClickCount() == 1 && tableAssocs.getSelectedRow() != -1) {
		           	// SINGLE-CLICK - turn on table controls
		        		btn_DelAssoc.setEnabled(true);
		        		btn_UpAssoc.setEnabled(true);
		        		btn_DownAssoc.setEnabled(true);
		           	}
                if (me.getButton() == MouseEvent.BUTTON3) {
                // RIGHT-CLICK
                	rowClicked = tableAssocs.rowAtPoint(me.getPoint());
                	if (tableAssocs.rowAtPoint(me.getPoint()) < 0)
						popupMenuOnlyAdd.show(me.getComponent(), me.getX(), me.getY());
					else
						popupMenuAssoc.show(me.getComponent(), me.getX(), me.getY());
                }

            }
        });

	// Listener for Add Associate button
		btn_AddAssoc.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// Fire the popMenuAdd entry
				popMenuAdd.doClick();
				btn_Save.setEnabled(true);
			}
		});

	// Listener for Delete Associate button
		btn_DelAssoc.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
           		rowClicked = tableAssocs.getSelectedRow();
				// Fire the popMenuDel entry
				popMenuDel.doClick();
				btn_Save.setEnabled(true);
			}
		});

	// Listener for move Associate up button
		btn_UpAssoc.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				int selectedRow = tableAssocs.getSelectedRow();
				// only allow move up if not at top of table
				if (selectedRow >= 1) {
				// Switch rows in assocModel
					assocModel.moveRow(selectedRow, selectedRow, selectedRow - 1);
				// Switch rows in underlying tableAssocsData
					objTempAssocData = tableAssocsData[selectedRow - 1];
					tableAssocsData[selectedRow - 1] = tableAssocsData[selectedRow];
					tableAssocsData[selectedRow] = objTempAssocData;
				//  Reset visible selected row
				    tableAssocs.setRowSelectionInterval(selectedRow - 1, selectedRow - 1);
				    btn_Save.setEnabled(true);
					associateOrderChanged = true;
				}
			}
		});

	// Listener for move Associate down button
		btn_DownAssoc.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				int tableSize = tableAssocs.getRowCount();
				int selectedRow = tableAssocs.getSelectedRow();
				// only allow move down if not at end of table
				if (selectedRow < tableSize-1) {
				// Switch rows in assocModel
					assocModel.moveRow(selectedRow, selectedRow, selectedRow + 1);
				// Switch rows in underlying tableAssocsData
					objTempAssocData = tableAssocsData[selectedRow];
					tableAssocsData[selectedRow] = tableAssocsData[selectedRow + 1];
					tableAssocsData[selectedRow + 1] = objTempAssocData;
				//  Reset visible selected row
					tableAssocs.setRowSelectionInterval(selectedRow + 1, selectedRow + 1);
				    btn_Save.setEnabled(true);
					associateOrderChanged = true;
				}
			}
		});

	// Listener for Change Event Type button
		btn_EventType.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
			// pointEditEvent does not allow action if eventGroup=6 (marriage type)
	        	HG0547TypeEvent eventTypeScreen = new HG0547TypeEvent(pointOpenProject, eventGroup, eventNum,
	        															eventRoleNum, pointEditEvent);
	        	eventTypeScreen.setModalityType(ModalityType.APPLICATION_MODAL);
	        // Anchor new screen at actualEvent JLabel
				Point xyShow = lbl_actualEvent.getLocationOnScreen();
				eventTypeScreen.setLocation(xyShow.x, xyShow.y);
				eventTypeScreen.setVisible(true);
			// When exit HG0547, do Save so that incorrect roles not shown for other Associates
				//btn_Save.doClick(); // Removed 16.11.2026 NTo
			}
		});

		// Listener for Sentence Editor button
		btn_Sentence.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				HG0548EditSentence sentenceScreen = new HG0548EditSentence(pointOpenProject, eventTablePID, ownerType,
																		 eventNum, eventRoleNum, sexCode);
				sentenceScreen.setModalityType(ModalityType.APPLICATION_MODAL);
			// Anchor new screen at actualEvent JLabel
				Point xyShow = lbl_actualEvent.getLocationOnScreen();
				sentenceScreen.setLocation(xyShow.x, xyShow.y);
				sentenceScreen.setVisible(true);
			}
		});

		// Listener for Citation table mouse clicks
		tableCite.addMouseListener(new MouseAdapter() {
			@Override
	        public void mousePressed(MouseEvent me) {
	           	if (me.getClickCount() == 1 && tableCite.getSelectedRow() != -1) {
	           	// SINGLE-CLICK - turn on table controls
	        		btn_DelCite.setEnabled(true);
	        		btn_UpCite.setEnabled(true);
	        		btn_DownCite.setEnabled(true);
	           	}
        		// DOUBLE_CLICK - get Object to pass to  Citation Editor and do so
	           	if (me.getClickCount() == 2 && tableCite.getSelectedRow() != -1) {
	           		int atRow = tableCite.getSelectedRow();
	           		objCiteDataToEdit = objEventCiteData[atRow]; // select whole row
	        	// Display HG0555EditCitation with this data
					HG0555EditCitation citeScreen
								= new HG0555EditCitation(false, pointOpenProject, citeOwnerType, keyAssocMin, (long) objCiteDataToEdit[3]);
					citeScreen.pointEditEvent = pointEditEvent;
					citeScreen.setModalityType(ModalityType.APPLICATION_MODAL);
					Point xyCite = lbl_Date.getLocationOnScreen();
					citeScreen.setLocation(xyCite.x, xyCite.y + 30);
					citeScreen.setVisible(true);
	           	}
	        }
		});

	// Listener for Add Citation button
		btn_AddCite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				pointCitationSourceHandler.setCitedTableData(citeOwnerType, eventTablePID);
				HG0555EditCitation citeScreen = new HG0555EditCitation(true, pointOpenProject, citeOwnerType, keyAssocMin);
				citeScreen.pointEditEvent = pointEditEvent;
				citeScreen.setModalityType(ModalityType.APPLICATION_MODAL);
				Point xyCite = lbl_Date.getLocationOnScreen();
				citeScreen.setLocation(xyCite.x, xyCite.y + 30);
				citeScreen.setVisible(true);
				citationOrderChanged = true;
				btn_Save.setEnabled(true);
			}
		});

	// Listener for Delete Citation button
		btn_DelCite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
           		int atRow = tableCite.getSelectedRow();
           		objCiteDataToEdit = objEventCiteData[atRow]; // select whole row
           		try {
					pointCitationSourceHandler.deleteCitationRecord((long)objCiteDataToEdit[3]);
					resetCitationTable(null_RPID);
				} catch (HBException hbe) {
					if (HGlobal.writeLogs) {
						HB0711Logging.logWrite("ERROR: in HG0547Edit delete citation: " + hbe.getMessage()); //$NON-NLS-1$
						HB0711Logging.printStackTraceToFile(hbe);
					}
				}
			}
		});

	// Listener for move Citation up button
		btn_UpCite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				int selectedRow = tableCite.getSelectedRow();
				// only allow move up if not at top of table
				if (selectedRow >= 1) {
				// Switch rows in citeModel
					citeModel.moveRow(selectedRow, selectedRow, selectedRow - 1);
				// Switch rows in underlying objEventCiteData
					objTempCiteData = objEventCiteData[selectedRow - 1];
					objEventCiteData[selectedRow-1] = objEventCiteData[selectedRow];
					objEventCiteData[selectedRow] = objTempCiteData;
				//  Reset visible selected row
				    tableCite.setRowSelectionInterval(selectedRow - 1, selectedRow - 1);
				    btn_Save.setEnabled(true);
					citationOrderChanged = true;
				}
			}
		});

	// Listener for move Citation down button
		btn_DownCite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				int tableSize = tableCite.getRowCount();
				int selectedRow = tableCite.getSelectedRow();
				// only allow move down if not at end of table
				if (selectedRow < tableSize - 1) {
				// Switch rows in tableModel
					citeModel.moveRow(selectedRow, selectedRow, selectedRow + 1);
				// Switch rows in underlying objEventCiteData
					objTempCiteData = objEventCiteData[selectedRow];
					objEventCiteData[selectedRow] = objEventCiteData[selectedRow + 1];
					objEventCiteData[selectedRow+1] = objTempCiteData;
				//  Reset visible selected row
					tableCite.setRowSelectionInterval(selectedRow + 1, selectedRow + 1);
				    btn_Save.setEnabled(true);
					citationOrderChanged = true;
				}
			}
		});

	// Listener for Add Image button
		btn_Image.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// NOTE07 need code here to action media Save & turn on btn_Save
			}
		});

	// Listener for Add Text files button
		btn_Text.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// NOTE07 need code here to action media Save & turn on btn_Save
			}
		});

	// Listener for Add Audio files button
		btn_Audio.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// NOTE07 need code here to action media Save & turn on btn_Save
			}
		});

	// Listener for Add Video files button
		btn_Video.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// NOTE07 need code here to action media Save & turn on btn_Save
			}
		});

	// Listener for changes made in event location
		eventLocationListener = new TableModelListener() {
			@Override
           public void tableChanged(TableModelEvent tme) {
                if (tme.getType() == TableModelEvent.UPDATE) {
                    int row = tme.getFirstRow();
                    if (row > -1) {
	                    String nameElementData = (String) tableLocation.getValueAt(row, 1);
	            		if (HGlobal.DEBUG && HGlobal.writeLogs)	{
								String element = (String) tableLocation.getValueAt(row, 0);
	            				HB0711Logging.logWrite("Action: in HG0547Edit location table changed: " + row //$NON-NLS-1$
										 + " Element: " + element + "/" + nameElementData); 	//$NON-NLS-1$ //$NON-NLS-2$
						}
						if (nameElementData != null) {
							pointWhereWhenHandler.addToLocationChangeList(tableLocation.getSelectedRow(), nameElementData);
							locationElementUpdate = true;
							btn_Save.setEnabled(true);
						}
                    }
                }
            }
		};
		tableLocation.getModel().addTableModelListener(eventLocationListener);

	// On selection of a locn style update the Location table
		if (!(this instanceof HG0547UpdateEvent)) {
			locationNameStyles.addActionListener (new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent event) {
					if (!(locationNameStyles.getSelectedIndex() == -1)) {
						DefaultTableModel tableModel = (DefaultTableModel) tableLocation.getModel();
						tableModel.setNumRows(0);	// clear table
						tableLocationData = pointWhereWhenHandler.getLocationDataTable(locationNameStyles.getSelectedIndex());
						tableModel.setDataVector(tableLocationData, tableBirthHeader);
					// reset table rows
						tableModel.setRowCount(tableLocationData.length);
						changedLocationNameStyle = true;
						btn_Save.setEnabled(true);
					// reset screen size
						pack();
					}
				}
			});
		}

	// On selection within Preferred Name1 combobox
		combo_prefName1.addActionListener (new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				int selectedIndex = combo_prefName1.getSelectedIndex();
				if (partnerEvent) {
					setPartnerPrefNameAction();
				} else {
					if (selectedIndex > 0) {
						eventPrefNanePID = pointPersonHandler.getPersonNameTablePID(selectedIndex - 1);
						//System.out.println( " Selected event PID: " + eventPrefNanePID);
					} else {
						eventPrefNanePID = null_RPID;
						//System.out.println( " Selected event default: " + defaultSetting);
					}
				}
				changedPrefName = true;
				btn_Save.setEnabled(true);
			}
		});

	// On selection within Preferred Name2 combobox
		combo_prefName2.addActionListener (new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				setPartnerPrefNameAction();
				changedPrefName = true;
				btn_Save.setEnabled(true);
			}
		});

	// Listener for Close button
		btn_Close.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
			// Test for unsaved changes
				if (btn_Save.isEnabled()) {
					if (JOptionPane.showConfirmDialog(btn_Save,
							HG0547Msgs.Text_41		//There are unsaved changes. \n
							+ HG0547Msgs.Text_42,	// Do you still wish to exit this screen?
							HG0547Msgs.Text_43,		// Edit Event
							JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
					// YES option
						if (HGlobal.writeLogs)
							HB0711Logging.logWrite("Action: cancelling out of HG0547EditEvent (no Save)"); //$NON-NLS-1$

						// Clear Reminder if present
						if (reminderDisplay != null) reminderDisplay.dispose();
						// If add, remove added assocs and citations
						if (pointEditEvent instanceof HG0547AddEvent) deleteAddedRecords(eventTablePID);
						// If update, remove added assocs and citations
						if (pointEditEvent instanceof HG0547UpdateEvent)
							deleteAddedAssociateCitation(eventTablePID, associatesAddedList, citationAddedList);

						dispose();

					} else {}	// NO option - do nothing

				} else {	// Close, with Save not enabled
					if (HGlobal.writeLogs)
						HB0711Logging.logWrite("Action: exiting HG0547EditEvent (no updates done)"); //$NON-NLS-1$

					// Clear Reminder if present
					if (reminderDisplay != null) reminderDisplay.dispose();
					// If Add, remove added assocs and citations (should be none for Close with Save not enabled)
					if (pointEditEvent instanceof HG0547AddEvent) deleteAddedRecords(eventTablePID);
					// If Update, remove added assocs and citations (should be none for Close with Save not enabled)
					if (pointEditEvent instanceof HG0547UpdateEvent)
						deleteAddedAssociateCitation(eventTablePID, associatesAddedList, citationAddedList);

					dispose();
				}
			}
		});

		// Listener for Memo button
		btn_Memo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				openBigMemoPanel();
			}
		});

	}	// End HG0547EditEvent constructor

/**
 * setPartnerPrefNameAction()
 *
 */
	private void setPartnerPrefNameAction() {
		int selectedIndex;
		selectedIndex = combo_prefName1.getSelectedIndex();
		if (selectedIndex > 0) {
			priPartnerPrefNamePID = (long) objNameData1[selectedIndex -1][3];
			//System.out.println( " Partner PRI PID: " + priPartnerPrefNamePID);
		} else {
			priPartnerPrefNamePID = null_RPID;
			//System.out.println( " Partner PRI default: " + defaultSetting);
		}
		selectedIndex = combo_prefName2.getSelectedIndex();
		if (selectedIndex > 0) {
			secPartnerPrefNamePID = (long) objNameData2[selectedIndex -1][3];
			//System.out.println( " Partner SEC PID: " + secPartnerPrefNamePID);
		} else {
			secPartnerPrefNamePID = null_RPID;
			//System.out.println( " Partner SEC default: " + defaultSetting);
		}
	}

/**
 * private void deleteAddedRecords(long eventPID)
 * @param eventPID
 */
	private void deleteAddedRecords(long eventPID) {
		if (HGlobal.DEBUG && HGlobal.writeLogs)
			HB0711Logging.logWrite("Action: in HG0547Edit deleting added event and other records EventPID: " + eventPID); //$NON-NLS-1$
		try {
			pointWhereWhenHandler.deleteSingleEvent(eventPID);
		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR: in HG0547Edit delete added: " + hbe.getMessage()); //$NON-NLS-1$
				HB0711Logging.printStackTraceToFile(hbe);
			}
		}
	}

/**
 * private void deleteAssocCitation(long eventPID)
 * @param eventPID
*/
	private void deleteAddedAssociateCitation(long eventTablePID,
		Vector<Long> associatesAddedList,
			Vector<Long> citationAddedList) {
		if (HGlobal.DEBUG && HGlobal.writeLogs)
			HB0711Logging.logWrite("Action: in HG0547Edit at deleteAddedAssociateCitation for EventPID: " + eventTablePID); //$NON-NLS-1$
		try {
			pointWhereWhenHandler.deleteAssociateCitation(eventTablePID, associatesAddedList, citationAddedList);
		} catch (HBException hbe) {
			if (HGlobal.writeLogs) {
				HB0711Logging.logWrite("ERROR: in HG0547Edit delete added associate: " + hbe.getMessage()); //$NON-NLS-1$
				HB0711Logging.printStackTraceToFile(hbe);
			}
		}
	}

/**
 * resetCitationTable()
 * @throws HBException
 */
	public void resetCitationTable(long citationPID) throws HBException {
		objEventCiteData = pointCitationSourceHandler.getCitationSourceData(eventTablePID, "T450");	//$NON-NLS-1$
		citeModel.setDataVector(objEventCiteData, tableCiteHeader);
		if ( citationPID != null_RPID)
			citationAddedList.add(citationPID);
	}

/**
 * resetAssociateTable()
 * @throws HBException
 */
	public void resetAssociateTable(long associatePID) throws HBException {
		pointWhereWhenHandler.prepareAssociateTable(eventTablePID);
		tableAssocsData = pointWhereWhenHandler.getAssociateTable();
		assocModel.setDataVector(tableAssocsData, tableAssocsHeader);
		tableAssocs.getColumnModel().getColumn(0).setMinWidth(80);
		tableAssocs.getColumnModel().getColumn(0).setPreferredWidth(250);
		tableAssocs.getColumnModel().getColumn(1).setMinWidth(50);
		tableAssocs.getColumnModel().getColumn(1).setPreferredWidth(150);
		tableAssocs.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		if ( associatePID != null_RPID)
			associatesAddedList.add(associatePID);
	}

/**
 * public void updateEventType(int selectedEventType, int selectedRole) - driven from HG0547TypeEvent
 * @param selectedEventType
 * @param selectedRole
 * @throws HBException
 * Mod 16.11.2027 NTo
 */
	public void updateEventType(int selectedEventType, int selectedRole) throws HBException {
		eventName = pointWhereWhenHandler.getEventName(selectedEventType);
		lbl_actualEvent.setText(eventName);
		roleNamePri = pointWhereWhenHandler.getEventRoleName(selectedEventType, selectedRole).trim();
		roleNamePri = "(" + roleNamePri + ")     [P1]";		//$NON-NLS-1$ //$NON-NLS-2$
		lbl_rolePri.setText(roleNamePri);
		selectedEventNum = selectedEventType;
		selectedRoleNum = selectedRole;
		changeEventType = true;
		btn_Save.setEnabled(true);
	}

/**
 * public void saveStartDate()
 */
	@Override
	public void saveStartDate() {
		if (editStartDate != null) {
			startMainYear = editStartDate.returnYearToGUI();
			startMainDetails = editStartDate.returnDetailToGUI().trim();
			startExtraYear = editStartDate.returnYear2ToGUI();
			startExtraDetails = editStartDate.returnDetail2ToGUI().trim();
			startSortCode = editStartDate.returnSortString().trim();
			pointWhereWhenHandler.setUpDateTranslation();
			dateText.setText(" " + pointWhereWhenHandler.formatDateSelector(startMainYear, startMainDetails, 	//$NON-NLS-1$
					startExtraYear, startExtraDetails).trim());
		}
		if (startHREDate == null)
			startHREDate = new Object[5];
		startHREDate[0] = startMainYear;
		startHREDate[1] = startMainDetails;
		startHREDate[2] = startExtraYear;
		startHREDate[3] = startExtraDetails;
		startHREDate[4] = startSortCode;
		startDateOK = true;

		if (sortHREDate == null) {
			sortHREDate = new Object[5];
			sortHREDate[0] = startMainYear;
			sortHREDate[1] = startMainDetails;
			sortHREDate[2] = startExtraYear;
			sortHREDate[3] = startExtraDetails;
			sortHREDate[4] = startSortCode;

			sortMainYear = startMainYear;
			sortMainDetails = startMainDetails;
			sortExtraYear = startExtraYear;
			sortExtraDetails = startExtraDetails;
			sortSortCode = startSortCode;

			pointWhereWhenHandler.setUpDateTranslation();
			sortDateText.setText(" " + pointWhereWhenHandler.formatDateSelector(sortMainYear, sortMainDetails, 	//$NON-NLS-1$
					sortExtraYear, sortExtraDetails).trim());
			sortDateOK = true;
		}
	}

/**
 * public void saveSortDate()
 */
	@Override
	public void saveSortDate() {
		if (sortEndDate != null) {
			sortMainYear = sortEndDate.returnYearToGUI();
			sortMainDetails = sortEndDate.returnDetailToGUI().trim();
			sortExtraYear = sortEndDate.returnYear2ToGUI();
			sortExtraDetails = sortEndDate.returnDetail2ToGUI().trim();
			sortSortCode = sortEndDate.returnSortString().trim();
			pointWhereWhenHandler.setUpDateTranslation();
			sortDateText.setText(" " + pointWhereWhenHandler.formatDateSelector(sortMainYear, sortMainDetails, 	//$NON-NLS-1$
					sortExtraYear, sortExtraDetails).trim());
		}
		if (sortHREDate == null)
			sortHREDate = new Object[5];
		sortHREDate[0] = sortMainYear;
		sortHREDate[1] = sortMainDetails;
		sortHREDate[2] = sortExtraYear;
		sortHREDate[3] = sortExtraDetails;
		sortHREDate[4] = sortSortCode;
		sortDateOK = true;
	}	// End saveSortDate

//**
// Display special big Memo edit panel
//**
	private void openBigMemoPanel() {
		DocumentListener bigMemoTextChange;

		JPanel bigMemoPanel = new JPanel();
		bigMemoPanel.setBorder(new EtchedBorder(EtchedBorder.RAISED, null, null));
		bigMemoPanel.setLayout(new MigLayout("insets 5", "[grow]", "[grow,fill]5[]"));	//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

		JTextArea bigMemoText = new JTextArea(6, 40);		// force a row size so that adding a text block still computes properly
		bigMemoText.setWrapStyleWord(true);
		bigMemoText.setLineWrap(true);
		bigMemoText.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, null); //kill tabs in text area
		bigMemoText.setFocusTraversalKeys(KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, null);
		((DefaultCaret)bigMemoText.getCaret()).setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
	    bigMemoText.setFont(new Font(font.getName(), font.getStyle(), font.getSize()));  // Set text size/font to current JTattoo setting
	    bigMemoText.setBackground(UIManager.getColor("Table.background"));	//$NON-NLS-1$	// match table background
	    bigMemoText.setBorder(new JTable().getBorder());		// match Table border
	// Setup scrollpane with textarea and size
		JScrollPane bigMemoTextScroll = new JScrollPane(bigMemoText);
		bigMemoTextScroll.setPreferredSize(new Dimension(600, 600));

		bigMemoTextScroll.getViewport().setOpaque(false);
		bigMemoTextScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);  // Vert scroll if needed
		bigMemoTextScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		bigMemoText.setCaretPosition(0);	// set scrollbar to top
		bigMemoPanel.add(bigMemoTextScroll, "cell 0 0, grow");		//$NON-NLS-1$

		JButton btn_bigMemoSave = new JButton(HG0547Msgs.Text_27);	// Save
		btn_bigMemoSave.setEnabled(false);
		JButton btn_bigMemoCancel = new JButton(HG0547Msgs.Text_47);	// Cancel
		bigMemoPanel.add(btn_bigMemoSave, "cell 0 1, align right, tag ok");	//$NON-NLS-1$
		bigMemoPanel.add(btn_bigMemoCancel, "cell 0 1, align right, gapx 20, tag cancel");	//$NON-NLS-1$

		JDialog dialog = new JDialog(this, HG0547Msgs.Text_48, true); // "Memo" dialog box ('true' makes it modal)
		dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        dialog.getContentPane().add(bigMemoPanel);

   // Listener fpr detecting dialog being closed by use of 'X'
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
            	btn_bigMemoCancel.doClick();
            }
        });

    // Listener for edits of bigMemoText
		bigMemoTextChange = new DocumentListener() {
	        @Override
	        public void removeUpdate(DocumentEvent e) {	btn_bigMemoSave.setEnabled(true); }
	        @Override
	        public void insertUpdate(DocumentEvent e) { btn_bigMemoSave.setEnabled(true); }
	        @Override
	        public void changedUpdate(DocumentEvent e) { btn_bigMemoSave.setEnabled(true); }
	    };
	    bigMemoText.getDocument().addDocumentListener(bigMemoTextChange);

	// Listener for bigMemo Save button
		btn_bigMemoSave.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
			// save the text back into the original Memo area and exit
				memoText.setText(bigMemoText.getText());
				dialog.setVisible(false);
			}
		});

	// Listener for bigMemo Cancel button
		btn_bigMemoCancel.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// Test for unsaved changes
				if (btn_bigMemoSave.isEnabled()) {
					if (JOptionPane.showConfirmDialog(btn_bigMemoSave,
							HG0547Msgs.Text_41		//There are unsaved changes. \n
							+ HG0547Msgs.Text_42,	// Do you still wish to exit this screen?
							HG0547Msgs.Text_48,		// Edit Memo
							JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
						// YES option
						if (HGlobal.writeLogs)
							HB0711Logging.logWrite("Action: cancelling out of HG0547EditEvent bigMemoSave"); //$NON-NLS-1$
						dialog.setVisible(false);
					}
				}			// NO option - do nothing
				else dialog.setVisible(false);  // exit as nothing has changed
			}
		});

	// Temp remove doclistener, load text from the existing memo text area and reset doclistener
		bigMemoText.getDocument().removeDocumentListener(bigMemoTextChange);
		bigMemoText.setText(memoText.getText());
		bigMemoText.getDocument().addDocumentListener(bigMemoTextChange);

	// Create final panel and display it
        dialog.pack(); // Sizes the window to fit the JPanel
        dialog.setLocationRelativeTo(this); // Center it over the screen
        dialog.setVisible(true); // open in front

	}		// end openBigMemoPanel

}  // End of HG0547EditEvent
