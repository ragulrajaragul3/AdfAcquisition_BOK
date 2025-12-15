import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

public class AdfOtherProcess {

	private final String ACQUISITION_STATUS = "ACQUISITION_STATUS";
	private final String ACQUISITION_READINESS_FLAG = "ACQUISITION_READINESS_FLAG";

	int returnValue = 0;
	Connection connectionMain = null;
	Connection connection = null;
	Statement stmt = null;
	ResultSet rs;
	String unixScriptDir = "/home/vision/execs/";
	String appFtpUserName = "vision";
	String appFtpPassword = "vision123";
//	String appFtpHostName = "192.168.50.13";
	String appFtpHostName = "192.168.50.12";
	int retVal = 0;
	int ERROR_OPERATION = 1;
	int SUCCESS_OPERATION = 0;
	int DBCONNECTIONERROR = 3;
	int INVALIDARGSPASS = 4;
	private String country = "";
	private String leBook = "";
	private String businessDate = "";
	private String businessDateInYerMonthDateFormat = "";
//	private int templateNameAt = 1076;
	private String templateName = "";
	private String feedStgName = "";
	private String filePattern = "";
	private String nextProcessTime = "";
	private int acquisitionProcessTypeAt = 1079;
	private String acquisitionProcessType = "";
	private int connectivityTypeAt = 1081;
	private String connectivityType = "";
	private String connectivityDetails = "";
	private String portNumber = "";
	private int databaseTypeAt = 1082;
	private String databaseType = "";
	private String databaseConnectivityDetails = "";
	private String serverFolderDetails = "";
	private int sourceScriptTypeAt = 1082;
	private String sourceScriptType = "";
	private String sourceServerScripts = "";
	private String targetServerScripts = "";
	private String acquisitionReadinessScripts = "";
	private int frequencyProcessAt = 1077;
	private String frequencyProcess = "";
	private String startTime = "";
	private String endTime = "";
	private String processSequence = "";
	private String accessPermision = "";
	private String acquisitionReadinessFlag = "";
	private String recordsFetchedCount = "";
	private int acquisitionStatusAt = 1084;
	private String acquisitionStatus = "";
	private int integrityScriptTypeAt = 1083;
	private String integrityScriptType = "";
	private String integrityScriptName = "";
	private String alert1Timeslot = "";
	private String alert1EmailIds = "";
	private String alert1MobileNo = "";
	private String alert2Timeslot = "";
	private String alert2EmailIds = "";
	private String alert2MobileNo = "";
	private String alert3Timeslot = "";
	private String alert3EmailIds = "";
	private String alert3MobileNo = "";
	private String adfSuccessfulEmailIds = "";
	private String adfFailedEmailIds = "";
	private String autoauthTime = "";
	private int acquProcesscontrolStatusNt = 1;
	private int acquProcesscontrolStatus = 0;
	private String feedDate = "";
	private String feedCategory = "";
	public String viewName = "";
	public String bookCcy = "";
	private String dateLastRun = "";
	private String debugMode = "N";
	private String ipAddress = "";
//	private String dbSchema = "";
	private String dbServiceName = "";
	private String serverIp = "";
	private String serverHostName = "";
	private String serverUser = "";
	private String serverPassword = "";
	private String hostName = "";
	private String userName = "";
	private String passWord = "";
//	private String dbLinnk = "";
	private String ftpHostName = "";
	private String ftpUserName = "";
	private String ftpPassword = "";
	private String ftpPrompt = "";
	private String ftpUploadDir = "";
	private String ftpDownloadDir = "";
	private String parentBuild = "";
	private String majorBuild = "";
	private String logPath = "";
	private String ftpFileExistingDir = "";

	private String dbFtpHostName = "";
	private String dbFtpUserName = "";
	private String dbFtpPassword = "";
	private String dbFtpUploadDir = "";
	private String dbFtpDownloadDir = "";
	private String adfDelimiter = "";

	private String adfSuccessfulEmailFlag = "N";
	private String adfFailedEmailFlag = "N";
	private String alert1EmailFlag = "N";
	private String alert2EmailFlag = "N";
	private String alert3EmailFlag = "N";

	private int readinessScriptTypeAt = 1083;
	private String readinessScriptType = "";
	private int targetScriptTypeAt = 1083;
	private String targetScriptType = "";
	private String templateDescription = "";
	private String excelTemplateId = "";
	private String program = "";
	private String defaultAcqProcessType = "";

	private String emailFrom = "";
	private String emailSubject = "";

	private int versionNo = 0;
	private String adfAdFilePath = "";
	private int preActivityScriptTypeAt = 1083;
	private String preActivityScriptType = "";
	private String preActivityScript = "";

	private String dbInstance = "";
	private String yearMonth = "";
	private String dataBaseName = "";
	private String dbIP = "";

	String serverPort = "";

	String dbOracleSid = "";
	String dbUserName = "";
	String dbPassWord = "";
	String dbPortNumber = "";
	String dbPostFix = "";
	String dbPreFix = "";
	String dataBaseType = "";
	String dbIp = "";
	private int extractionCount = 0;

	String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
	String environmentNode = System.getenv("VISION_NODE_NAME");
	String username = System.getenv("VISION_USER_NAME");
	String password = System.getenv("VISION_PASSWORD");
	String jdbcUrlMain = System.getenv("VISION_APP_CONNECT_STRING");
	/*
	 * String username = "VISION"; String password = "Vision@123"; String
	 * jdbcUrlMain = "jdbc:sqlserver://SERVER115\\SQL2012:1450;databaseName=VISION";
	 */
	// String jdbcUrlMain = "";/*Deepak Change comment this and enable below*/
	String jdbcUrl = "";

	/*
	 * String jdbcUrlMain = "jdbc:oracle:thin:@172.16.21.42:1521:dwhuatdb"; String
	 * jdbcUrlMain =
	 * "jdbc:oracle:thin:@//dwhdb-scan.bnrw.local:1526/dwhprod.bnrw.local"; String
	 * jdbcUrl = "";
	 */
	/*
	 * String classPath="D:/lib/";
	 */ String classPath = System.getenv("VISION_CLASS_PATH");

	public int doAdfActivityProcess(String countryObj, String leBookObj, String businessDateObj, String templateNameObj,
			String processType) {
		try {
			if (!isValid(jdbcUrlMain)) {
				jdbcUrlMain = "jdbc\\:sqlserver\\://10.16.1.115\\SQL2012:1450;databaseName=VISION";
				// jdbcUrlMain = "jdbc:oracle:thin:@10.100.20.145:1540:VISION";//Local Oracle
				// Connection String
				// System.out.println("Set Hardcoded DB URL:"+jdbcUrlMain);
			}
			int dbConnection = connnectToDatabase(jdbcUrlMain, username, password);
			if (dbConnection == ERROR_OPERATION) {
				doFinishingSteps();
				return DBCONNECTIONERROR;
			}
			int dataExitt = getProcessControlsData(countryObj, leBookObj, businessDateObj, templateNameObj);
			if (dataExitt != SUCCESS_OPERATION) {
				updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
				doFinishingSteps();
				return ERROR_OPERATION;
			}
			if (isValid(filePattern))
				filePattern = replaceMacroValuesInFilePattern(filePattern);
			dataExitt = getExportFilePath();
			if (dataExitt != SUCCESS_OPERATION) {
				updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
				doFinishingSteps();
				return ERROR_OPERATION;
			}

			if (feedDate.length() == 0 || feedDate.equalsIgnoreCase(null))
				feedDate = getVisionBusinessDate(country + "-" + leBook);
			/*
			 * returnValue = doDBConnection(); if(returnValue != SUCCESS_OPERATION){ return
			 * returnValue; }
			 */
			if ("P".equalsIgnoreCase(processType)) {
				return doPreActivityProcess();
			} else if ("U".equalsIgnoreCase(processType)) {
				return doUploadProcess();
			} else if ("I".equalsIgnoreCase(processType)) {
				return doIntegrityProcess();
			}
		} catch (ClassNotFoundException e) {
			InsetAuditTrialData("ADF Activity Process Error", "ADF Activity Process Errored:" + e.getMessage());
			updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
			// e.printStackTrace();
			return ERROR_OPERATION;
		} finally {
			doFinishingSteps();
		}
		return SUCCESS_OPERATION;
	}

	private void doFinishingSteps() {
		try {
			if (connection != null && !connection.isClosed())
				connection.close();
			if (connectionMain != null && !connectionMain.isClosed())
				connectionMain.close();
		} catch (Exception e) {
			// :TODO : Log the user friendly exception message
		}
	}

	private int execUnxComAndGetResult(String user, String password, String host, String command, String scriptDir) {
		int returnVal = -1;
		int port = 22;

		try {
			JSch jsch = new JSch();
//	        logger.info("host : "+host+" user : "+user+" port : "+port+" scriptDir : "+scriptDir +" Excuting Script : "+command);
			Session session = jsch.getSession(user, host, port);
			session.setPassword(password);
			session.setConfig("StrictHostKeyChecking", "no");
//	        logger.info("Establishing Connection...");
			session.connect();
//	        logger.info("Connection established.");
			Channel channel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			InputStream in = channel.getInputStream();
			commander.println("cd " + scriptDir);
			StringBuilder cmd = new StringBuilder();
			cmd.append(command);
//			logger.info("cmd : "+cmd);
			commander.println(cmd);
			commander.println("exit");
			commander.close();
			byte[] tmp = new byte[1024];
			while (true) {
				while (in.available() > 0) {
					int i = in.read(tmp, 0, 1024);
					if (i < 0)
						break;
				}
				if (channel.isClosed()) {
					returnVal = channel.getExitStatus();
					break;
				}
				try {
					Thread.sleep(1000);
				} catch (Exception e) {
					return returnVal;
				}
			}
			channel.disconnect();
			session.disconnect();
		}

		catch (Exception e) {
			// e.printStackTrace();
			return returnVal;
		}
		return returnVal;
	}

	private String getDynamicHashVariableValue(String variableName) {
		String strSysdate = "";
		try {
			rs = stmt.executeQuery("SELECT VARIABLE_SCRIPT FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"
					+ variableName + "' AND VARIABLE_TYPE = 2");

			if (rs.next()) {
				strSysdate = rs.getString("VARIABLE_SCRIPT");
			}
			return strSysdate;
		} catch (Exception e) {
			// e.printStackTrace();
			return strSysdate;
		}
	}

	/*
	 * private int connnectToDatabase(String jdbcUrl, String username, String
	 * password) throws ClassNotFoundException{ try{
	 * 
	 * //Class.forName("oracle.jdbc.driver.OracleDriver");
	 * Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	 * //connectionMain =
	 * DriverManager.getConnection(jdbcUrl,"vision","visionprod"); connectionMain =
	 * DriverManager.getConnection(jdbcUrl,username,password);
	 * connectionMain.setAutoCommit(true); return SUCCESS_OPERATION;
	 * }catch(SQLException e){ //e.printStackTrace();
	 * //System.out.println("Error connecting to the database !!!!!!-"
	 * +e.getMessage()); return ERROR_OPERATION; } }
	 */ public int connnectToDatabase(String jdbcUrl, String username, String password) throws ClassNotFoundException {
		try {
			if (connectionMain == null || connectionMain.isClosed()) {
				// System.out.println("***ClassPath:"+classPath);
				// URL ojdbcJar = new URL("file:"+classPath+"ojdbc6.jar");
				// String classname = "oracle.jdbc.driver.OracleDriver";
				URL ojdbcJar = new URL("file:" + classPath + "sqljdbc42.jar");
				String classname = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
				URLClassLoader ucl = new URLClassLoader(new URL[] { ojdbcJar });
				Driver d = (Driver) Class.forName(classname, true, ucl).newInstance();
				DriverManager.registerDriver(new DriverShim(d));

				// Enable below line to test in Local
				// connectionMain = DriverManager.getConnection(jdbcUrl, "vision",
				// "visionprod");
				connectionMain = DriverManager.getConnection(jdbcUrl, username, password);
				connectionMain.setAutoCommit(true);
				// System.out.println("Connection Success");
			}
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
			/*
			 * } catch (InstantiationException e) { //e.printStackTrace(); return
			 * ERROR_OPERATION; } catch (IllegalAccessException e) { //e.printStackTrace();
			 * return ERROR_OPERATION; }catch (MalformedURLException e) {
			 * //e.printStackTrace(); return ERROR_OPERATION;
			 */
		} catch (ClassNotFoundException e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		} catch (Exception e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		}
	}

	private String getMacroValue(String connectivityDetails, String dataBaseColumn) {
		String returnValue = "";
		Object params[] = new Object[6];
		params[0] = connectivityDetails;
		params[1] = dataBaseColumn;
		params[2] = connectivityDetails;
		params[3] = connectivityDetails;
		params[4] = dataBaseColumn;
		params[5] = dataBaseColumn;
		String query = "SELECT "
				+ " SUBSTR(SUBSTR(STR,INSTR(STR,'$@!',1)+3),1,INSTR(SUBSTR(STR,INSTR(STR,'$@!',1)+3),'#}')-1) ParamVar"
				+ " FROM " + " (SELECT" + " Case When INSTR( '" + connectivityDetails + "' , '" + dataBaseColumn
				+ "' ) > 0 Then" + " SUBSTR( '" + connectivityDetails + "' ,INSTR( '" + connectivityDetails + "' , '"
				+ dataBaseColumn + "' )+LENGTH( '" + dataBaseColumn + "' ))" + " Else" + " NULL" + " End STR"
				+ " FROM DUAL)";
		try {
			rs = stmt.executeQuery(query);
			if (rs.next()) {
				returnValue = rs.getString("ParamVar");
			}
			return (!isValid(returnValue) ? "" : returnValue);
		} catch (Exception e) {
			// e.printStackTrace();
			return "";
		}
	}

	private int getProcessControlsData(String countryObj, String leBookObj, String businessDateObj,
			String templateNameObj) {
		String query = "SELECT T1.COUNTRY, T1.LE_BOOK, Format(T1.BUSINESS_DATE, 'dd-MMM-yyyy') BUSINESS_DATE,  Convert(varchar, Substring(Convert(varchar, Convert(Date, T1.BUSINESS_DATE), 112),1,6)) YEAR_MONTH, Convert(varchar, Convert(Date, T1.BUSINESS_DATE), 112)  BUSINESS_DATE_RRRRMMDD, "
				+ " 	T1.EXCEL_TEMPLATE_ID, T1.TEMPLATE_NAME, T1.FILE_PATTERN, T2.FEED_STG_NAME, T2.GENERAL_DESCRIPTION , "
				+ "   Convert(varchar, Convert(Datetime, T1.NEXT_PROCESS_TIME), 120) NEXT_PROCESS_TIME, T1.ACQUISITION_PROCESS_TYPE_AT, "
				+ " 	T1.ACQUISITION_PROCESS_TYPE, T1.CONNECTIVITY_TYPE_AT, T1.CONNECTIVITY_TYPE, replace(replace(T1.CONNECTIVITY_DETAILS,char(10),' '),char(9),' ') CONNECTIVITY_DETAILS, "
				+ " 	T1.DATABASE_TYPE_AT, T1.DATABASE_TYPE, replace(replace(T1.DATABASE_CONNECTIVITY_DETAILS,char(10),' '),char(9),' ') DATABASE_CONNECTIVITY_DETAILS, "
				+ " 	T1.SERVER_FOLDER_DETAILS, T1.SOURCE_SCRIPT_TYPE_AT, T1.SOURCE_SCRIPT_TYPE, T1.SOURCE_SERVER_SCRIPTS, T1.TARGET_SCRIPT_TYPE_AT, "
				+ " 	T1.TARGET_SCRIPT_TYPE, T1.TARGET_SERVER_SCRIPTS, T1.READINESS_SCRIPTS_TYPE_AT, T1.READINESS_SCRIPTS_TYPE, T1.ACQUISITION_READINESS_SCRIPTS, "
				+ " 	T1.FREQUENCY_PROCESS_AT, T1.FREQUENCY_PROCESS, Convert(varchar, Convert(Datetime, T1.START_TIME), 120) START_TIME,  Convert(varchar, Convert(Datetime, T1.END_TIME), 120) END_TIME, "
				+ " 	T1.PROCESS_SEQUENCE, T1.ACCESS_PERMISSION, T1.ACQUISITION_READINESS_FLAG, T1.RECORDS_FETCHED_COUNT, T1.ACQUISITION_STATUS_AT, T1.ACQUISITION_STATUS, "
				+ " 	T1.INTEGRITY_SCRIPT_TYPE_AT, T1.INTEGRITY_SCRIPT_TYPE, T1.INTEGRITY_SCRIPT_NAME, Convert(varchar, Convert(Datetime, T1.ALERT1_TIMESLOT), 120) ALERT1_TIMESLOT, T1.ALERT1_EMAIL_IDS, T1.ALERT1_MOBILE_NO, "
				+ " 	Convert(varchar, Convert(Datetime, T1.ALERT2_TIMESLOT), 120) ALERT2_TIMESLOT, T1.ALERT2_EMAIL_IDS, T1.ALERT2_MOBILE_NO, "
				+ " 	Convert(varchar, Convert(Datetime, T1.ALERT3_TIMESLOT), 120) ALERT3_TIMESLOT, T1.ALERT3_EMAIL_IDS, T1.ALERT3_MOBILE_NO, "
				+ " 	T1.ADF_SUCCESSFUL_EMAIL_IDS, T1.ADF_FAILED_EMAIL_IDS, Convert(varchar, Convert(Datetime, T1.AUTOAUTH_TIME), 120) AUTOAUTH_TIME, "
				+ " 	T1.ACQU_PROCESSCONTROL_STATUS_NT, T1.ACQU_PROCESSCONTROL_STATUS, T1.RECORD_INDICATOR_NT, "
				+ " 	T1.RECORD_INDICATOR, T1.MAKER, T1.VERIFIER, T1.INTERNAL_STATUS, T1.DEBUG_MODE, "
				+ "   T1.PREACTIVITY_SCRIPT_TYPE_AT, T1.PREACTIVITY_SCRIPT_TYPE, T1.PREACTIVITY_SCRIPTS, "
				+ "  Convert(varchar, Convert(Datetime, T1.DATE_LAST_MODIFIED), 120) DATE_LAST_MODIFIED, "
				+ "  Format(T1.DATE_LAST_EXTRACTION, 'dd-MMM-yyyy')  DATE_LAST_EXTRACTION, "
				+ "  Convert(varchar, Convert(Datetime, T1.DATE_LAST_MODIFIED), 120) DATE_CREATION, t2.FEED_CATEGORY, t2.PROGRAM, "
				+ " t2.DEFAULT_ACQ_PROCESS_TYPE, Format(T3.FEED_DATE, 'dd-MMM-yyyy') FEED_DATE, T2.VIEW_NAME, T4.BOOK_CCY, "
				+ "  Format(T1.NEXT_PROCESS_TIME, 'dd-MMM-yyyy') RTT_BUSINESS_DATE,Format(T1.NEXT_PROCESS_TIME, 'dd-MMM-yyyy') RTT_FEED_DATE  "
				+ " FROM ADF_PROCESS_CONTROL T1, TEMPLATE_NAMES T2, ADF_SCHEDULES T3, LE_BOOK T4 "
				+ " WHERE T1.TEMPLATE_NAME = T2. TEMPLATE_NAME" + " AND T1.COUNTRY = '" + countryObj
				+ "' AND T1.LE_BOOK = '" + leBookObj + "' " + "  AND T1.BUSINESS_DATE = format(convert(datetime,'"
				+ businessDateObj + "'),'dd-MMM-yyyy') " + " AND T1.TEMPLATE_NAME = '" + templateNameObj + "' AND "
				+ " T1.ADF_NUMBER = T3.ADF_NUMBER AND T1.COUNTRY = T4.COUNTRY COLLATE SQL_Latin1_General_CP1_CI_AS "
				+ " AND T1.LE_BOOK = T4.LE_BOOK COLLATE SQL_Latin1_General_CP1_CI_AS "
				+ " ORDER BY T1.BUSINESS_DATE, T1.COUNTRY, T1.LE_BOOK, T1.PROCESS_SEQUENCE ";
		try {
			stmt = connectionMain.createStatement();
			rs = stmt.executeQuery(query);
			int count = 0;
			while (rs.next()) {
				count = 1;
				if (rs.getString("VIEW_NAME") != null)
					viewName = rs.getString("VIEW_NAME");

				if (rs.getString("BOOK_CCY") != null)
					bookCcy = rs.getString("BOOK_CCY");

				if (rs.getString("FEED_CATEGORY") != null)
					feedCategory = rs.getString("FEED_CATEGORY");
				if (rs.getString("PROGRAM") != null)
					program = rs.getString("PROGRAM");
				if (rs.getString("DEFAULT_ACQ_PROCESS_TYPE") != null)
					defaultAcqProcessType = rs.getString("DEFAULT_ACQ_PROCESS_TYPE");

				if (rs.getString("YEAR_MONTH") != null)
					yearMonth = rs.getString("YEAR_MONTH");

				if (rs.getString("DATE_LAST_EXTRACTION") != null)
					dateLastRun = rs.getString("DATE_LAST_EXTRACTION");

				if (rs.getString("GENERAL_DESCRIPTION") != null)
					templateDescription = rs.getString("GENERAL_DESCRIPTION");
				if (rs.getString("FEED_STG_NAME") != null)
					feedStgName = rs.getString("FEED_STG_NAME");
				if (rs.getString("COUNTRY") != null)
					country = rs.getString("COUNTRY");
				if (rs.getString("LE_BOOK") != null)
					leBook = rs.getString("LE_BOOK");
				if (rs.getString("BUSINESS_DATE") != null)
					businessDate = rs.getString("BUSINESS_DATE");
				if (rs.getString("BUSINESS_DATE_RRRRMMDD") != null)
					businessDateInYerMonthDateFormat = rs.getString("BUSINESS_DATE_RRRRMMDD");
				if (rs.getString("TEMPLATE_NAME") != null)
					templateName = rs.getString("TEMPLATE_NAME");
				if (rs.getString("EXCEL_TEMPLATE_ID") != null)
					excelTemplateId = rs.getString("EXCEL_TEMPLATE_ID");
				if (rs.getString("FILE_PATTERN") != null) {
					filePattern = rs.getString("FILE_PATTERN");
				}
				if (rs.getString("NEXT_PROCESS_TIME") != null)
					nextProcessTime = rs.getString("NEXT_PROCESS_TIME");
				if (rs.getString("ACQUISITION_PROCESS_TYPE") != null)
					acquisitionProcessType = rs.getString("ACQUISITION_PROCESS_TYPE");
				if (rs.getString("CONNECTIVITY_TYPE") != null)
					connectivityType = rs.getString("CONNECTIVITY_TYPE");
				if (rs.getString("CONNECTIVITY_DETAILS") != null)
					connectivityDetails = rs.getString("CONNECTIVITY_DETAILS");
				if (rs.getString("DATABASE_TYPE") != null)
					databaseType = rs.getString("DATABASE_TYPE");
				if (rs.getString("DATABASE_CONNECTIVITY_DETAILS") != null)
					databaseConnectivityDetails = rs.getString("DATABASE_CONNECTIVITY_DETAILS");
				if (rs.getString("SERVER_FOLDER_DETAILS") != null)
					serverFolderDetails = rs.getString("SERVER_FOLDER_DETAILS");
				if (rs.getString("SOURCE_SCRIPT_TYPE") != null)
					sourceScriptType = rs.getString("SOURCE_SCRIPT_TYPE");
				if (rs.getString("SOURCE_SERVER_SCRIPTS") != null)
					sourceServerScripts = rs.getString("SOURCE_SERVER_SCRIPTS");
				if (rs.getString("TARGET_SCRIPT_TYPE") != null)
					targetScriptType = rs.getString("TARGET_SCRIPT_TYPE");
				if (rs.getString("TARGET_SERVER_SCRIPTS") != null)
					targetServerScripts = rs.getString("TARGET_SERVER_SCRIPTS");
				if (rs.getString("READINESS_SCRIPTS_TYPE") != null)
					readinessScriptType = rs.getString("READINESS_SCRIPTS_TYPE");
				if (rs.getString("ACQUISITION_READINESS_SCRIPTS") != null)
					acquisitionReadinessScripts = rs.getString("ACQUISITION_READINESS_SCRIPTS");
				if (rs.getString("FREQUENCY_PROCESS") != null)
					frequencyProcess = rs.getString("FREQUENCY_PROCESS");
				if (rs.getString("START_TIME") != null)
					startTime = rs.getString("START_TIME");
				if (rs.getString("END_TIME") != null)
					endTime = rs.getString("END_TIME");
				if (rs.getString("PROCESS_SEQUENCE") != null)
					processSequence = rs.getString("PROCESS_SEQUENCE");
				if (rs.getString("ACCESS_PERMISSION") != null)
					accessPermision = rs.getString("ACCESS_PERMISSION");
				if (rs.getString("ACQUISITION_READINESS_FLAG") != null)
					acquisitionReadinessFlag = rs.getString("ACQUISITION_READINESS_FLAG");
				if (rs.getString("RECORDS_FETCHED_COUNT") != null)
					recordsFetchedCount = rs.getString("RECORDS_FETCHED_COUNT");
				if (rs.getString(ACQUISITION_STATUS) != null)
					acquisitionStatus = rs.getString(ACQUISITION_STATUS);
				if (rs.getString("INTEGRITY_SCRIPT_TYPE") != null)
					integrityScriptType = rs.getString("INTEGRITY_SCRIPT_TYPE");
				if (rs.getString("INTEGRITY_SCRIPT_NAME") != null)
					integrityScriptName = rs.getString("INTEGRITY_SCRIPT_NAME");
				if (rs.getString("ALERT1_TIMESLOT") != null)
					alert1Timeslot = rs.getString("ALERT1_TIMESLOT");
				if (rs.getString("ALERT1_EMAIL_IDS") != null)
					alert1EmailIds = rs.getString("ALERT1_EMAIL_IDS");
				if (rs.getString("ALERT1_MOBILE_NO") != null)
					alert1MobileNo = rs.getString("ALERT1_MOBILE_NO");
				if (rs.getString("ALERT2_TIMESLOT") != null)
					alert2Timeslot = rs.getString("ALERT2_TIMESLOT");
				if (rs.getString("ALERT2_EMAIL_IDS") != null)
					alert2EmailIds = rs.getString("ALERT2_EMAIL_IDS");
				if (rs.getString("ALERT2_MOBILE_NO") != null)
					alert2MobileNo = rs.getString("ALERT2_MOBILE_NO");
				if (rs.getString("ALERT3_TIMESLOT") != null)
					alert3Timeslot = rs.getString("ALERT3_TIMESLOT");
				if (rs.getString("ALERT3_EMAIL_IDS") != null)
					alert3EmailIds = rs.getString("ALERT3_EMAIL_IDS");
				if (rs.getString("ALERT3_MOBILE_NO") != null)
					alert3MobileNo = rs.getString("ALERT3_MOBILE_NO");
				if (rs.getString("ADF_SUCCESSFUL_EMAIL_IDS") != null)
					adfSuccessfulEmailIds = rs.getString("ADF_SUCCESSFUL_EMAIL_IDS");
				if (rs.getString("ADF_FAILED_EMAIL_IDS") != null)
					adfFailedEmailIds = rs.getString("ADF_FAILED_EMAIL_IDS");
				if (rs.getString("AUTOAUTH_TIME") != null)
					autoauthTime = rs.getString("AUTOAUTH_TIME");
				if (rs.getString("DEBUG_MODE") != null)
					debugMode = rs.getString("DEBUG_MODE");
				if (rs.getString("PREACTIVITY_SCRIPT_TYPE") != null)
					preActivityScriptType = rs.getString("PREACTIVITY_SCRIPT_TYPE");
				if (rs.getString("PREACTIVITY_SCRIPTS") != null)
					preActivityScript = rs.getString("PREACTIVITY_SCRIPTS");
				if (rs.getString("FEED_DATE") != null)
					feedDate = rs.getString("FEED_DATE");
				acquProcesscontrolStatus = rs.getInt("ACQU_PROCESSCONTROL_STATUS");
			}
			if (count == 0) {
				InsetAuditTrialData("Process Control-No Record",
						"No Record found to begin the Process for Country[" + countryObj + "]LE Book[" + leBookObj
								+ "]Business Date[" + businessDateObj + "]Template Name[" + templateNameObj + "] ");
				return ERROR_OPERATION;
			}
			return SUCCESS_OPERATION;
		} catch (Exception ex) {
			ex.printStackTrace();
			return ERROR_OPERATION;
		}
	}

	private List<String> getDynamicHashVariable(String variableName) {
		String strQuery = new String(
				"SELECT VARIABLE_SCRIPT, SCRIPT_TYPE FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"
						+ variableName + "' ");
		List<String> commonVbs = new ArrayList<String>();
		try {
			if (connectionMain == null || connectionMain.isClosed()) {
				connnectToDatabase(jdbcUrlMain, username, password);
			}
			stmt = connectionMain.createStatement();
			rs = stmt.executeQuery(strQuery);
			while (rs.next()) {
				commonVbs.add(rs.getString("VARIABLE_SCRIPT"));
				commonVbs.add(rs.getString("SCRIPT_TYPE"));
			}
		} catch (SQLException e) {
			// e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// e.printStackTrace();
		}

		return commonVbs;

	}

	private String callReadinessProc(String acquisitionReadinessScripts) {
		CallableStatement cs = null;
		String procedure = "";
		String status = "0";
		String errorMsg = "";
		try {
			if (connectionMain == null && connectionMain.isClosed()) {
				connnectToDatabase(jdbcUrlMain, username, password);
			}
			procedure = replaceMacroValues(acquisitionReadinessScripts);
//			int outPrams = StringUtils.countMatches(procedure, "OUTPUT_");
			int outPrams = 2;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			cs = connectionMain.prepareCall("{call " + procedure + "}");
			for (int idx = 1; idx <= outPrams; idx++) {
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			ResultSet rs = cs.executeQuery();
			for (int idx = 1; idx <= outPrams; idx++) {
				if (idx == 1)
					status = cs.getString(1);
				if (idx == 2)
					errorMsg = cs.getString(2);
			}
			rs.close();
			// System.out.println("Readiness Script Return : "+status);
			if ("-1".equalsIgnoreCase(status)) {
//		    	strErrorDesc = adfProcessProCVb.getErrorMessage();
//		    	updateStausOfEachProcess(ACQUISITION_STATUS, "EXTERR");
				if ("Y".equalsIgnoreCase(debugMode))
					if ("Y".equalsIgnoreCase(debugMode))
						InsetAuditTrialData("Readiness Process : Execute " + sourceScriptType + " Failed ",
								"Readiness Process : Execute Execute " + sourceScriptType + " Failed : [" + procedure
										+ "]  Error : " + errorMsg.trim());
//		    	adfProcessProCVb.setStatus("-1");
			} else {
//		    	updateStausOfEachProcess(ACQUISITION_READINESS_FLAG, "Y");
//							if("Y".equalsIgnoreCase(debugMode))
//		    				if("Y".equalsIgnoreCase(debugMode))
//		    	InsetAuditTrialData("Readiness Process : Execute   "+sourceScriptType+" Successfully ", "Execute "+sourceScriptType+" Successfully : ["+procedure+"]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
//			strErrorDesc = ex.getMessage().trim();
			if ("Y".equalsIgnoreCase(debugMode))
				if ("Y".equalsIgnoreCase(debugMode))
					InsetAuditTrialData("Execute Procedure Failed ", ex.getMessage().trim());
//			InsetAuditTrialData("Readiness Process : Execute  "+SourceScriptType()+" Failed ", "Readiness Process : Execute Execute "+SourceScriptType()+" Failed : ["+procedure+"]  Error : "+ex.getMessage().trim());
//			updateStausOfEachProcess(ACQUISITION_STATUS, "EXTERR");
//			updateExtractionErrorCount();
			return "-1" + "@" + ex.getMessage();
		} finally {
//			JdbcUtils.closeStatement(cs);
//			DataSourceUtils.releaseConnection(connection, getDataSource());

		}
		return status + "@" + errorMsg;
	}

	public int InsetAuditTrialData(String description, String detailDesc) {
		int maxSeq = getMaxSequence();
		int intValue = insetAuditTrailAdfProcessData(maxSeq + 1, description, detailDesc);
		return intValue;
	}

	private int insetAuditTrailAdfProcessData(int auditTrailSequenceId, String description, String detailDesc) {
		int retVal = 0;
		description = isValid(description) ? description.replaceAll("'", "''") : "";
		detailDesc = isValid(detailDesc) ? detailDesc.replaceAll("'", "''") : "";
		String query = "Insert Into ADF_AUDIT_TRAIL (COUNTRY, LE_BOOK, BUSINESS_DATE, FEED_DATE, TEMPLATE_NAME, AUDIT_TRAIL_SEQUENCE_ID, "
				+ " DATETIME_STAMP, AUDIT_DESCRIPTION, AUDIT_DESCRIPTION_DETAIL, TYPE_OF_ALERT_AT, TYPE_OF_ALERT, "
				+ " ALERT_TYPE_NT, ALERT_TYPE, ACTION_STATUS_NT, ACTION_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "
				+ " Values ('" + country + "', '" + leBook + "', format(convert(datetime,'" + businessDate
				+ "'),'dd-MMM-yyyy') , " + " Convert(varchar, Convert(Datetime, '" + feedDate + "'), 120), '"
				+ templateName + "', '" + auditTrailSequenceId + "', Sysdate, " + " '" + description + "', '"
				+ detailDesc + "', 1075, 'NA', " + " 1007, 9999, 1008, 9999, Sysdate, Sysdate ) ";
		try {
//			//System.out.println("***Audit Trail : "+query);
			retVal = stmt.executeUpdate(query);
//			connectionMain.commit();
		} catch (SQLException e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		}
		return retVal;
	}

	private int getMaxSequence() {
		int count = 1000;
		String strQuery = new String(
				"SELECT ISNULL(MAX(AUDIT_TRAIL_SEQUENCE_ID), 1000) MAX_COUNT FROM ADF_AUDIT_TRAIL WHERE COUNTRY = '"
						+ country + "' AND LE_BOOK = '" + leBook + "' "
						+ "AND BUSINESS_DATE = format(convert(datetime,'" + businessDate + "'),'dd-MMM-yyyy') "
						+ "AND FEED_DATE = format(convert(datetime,'" + feedDate
						+ "'),'dd-MMM-yyyy') AND TEMPLATE_NAME = '" + templateName + "' ");
		try {
			rs = stmt.executeQuery(strQuery);
			if (rs.next()) {
				count = rs.getInt("MAX_COUNT");
			}
			return count;
		} catch (Exception ex) {
			ex.printStackTrace();
			return count;
		}
	}

	private int updateStausOfEachProcess(String columnName, String value) {
		String query = "UPDATE ADF_PROCESS_CONTROL set " + columnName + " = '" + value + "' WHERE COUNTRY = '" + country
				+ "' AND LE_BOOK = '" + leBook + "' " + "AND BUSINESS_DATE = format(convert(datetime,'" + businessDate
				+ "'),'dd-MMM-yyyy')  AND TEMPLATE_NAME = '" + templateName + "' ";
		try {
			if ("N".equalsIgnoreCase(value)) {
				query = "UPDATE ADF_PROCESS_CONTROL set " + columnName + " = '" + value + "', NEXT_PROCESS_TIME = "
						+ "(SELECT NEXT_PROCESS_TIME+((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE =  'ADF_IDLE_TIME') /60)/1440 "
						+ "FROM ADF_PROCESS_CONTROL WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook + "' "
						+ "AND BUSINESS_DATE = format(convert(datetime,'" + businessDate
						+ "'),'dd-MM-yyyy') AND TEMPLATE_NAME = '" + templateName + "')  " + "WHERE COUNTRY = '"
						+ country + "' AND LE_BOOK = '" + leBook + "' AND BUSINESS_DATE = format(convert(datetime,'"
						+ businessDate + "'),'dd-MMM-yyyy') " + "AND TEMPLATE_NAME = '" + templateName + "' ";
				// System.out.println("query : "+query);
				retVal = stmt.executeUpdate(query);
			} else {
				// System.out.println("query : "+query);
				retVal = stmt.executeUpdate(query);
			}
//			connectionMain.commit();
		} catch (SQLException e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		}
		return SUCCESS_OPERATION;
	}

	/*
	 * private int updateAcqVesionStatus( String columnName, String columnValue){
	 * String query = "UPDATE ACQ_VERSION_NO set "+columnName+" = TO_DATE('"
	 * +columnValue+"', 'DD-MON-RRRR HH24:MI:SS')  WHERE COUNTRY = '"
	 * +country+"' AND LE_BOOK = '"+leBook+"' AND " + "BUSINESS_DATE = TO_DATE('"
	 * +businessDate+"', 'DD-MON-RRRR') AND FEED_DATE = TO_DATE('"
	 * +feedDate+"', 'DD-MON-RRRR') " +
	 * "AND TEMPLATE_NAME = '"+templateName+"' AND VERSION_NO = '"+versionNo+"'  ";
	 * try { retVal = stmt.executeUpdate(query); } catch (SQLException e) {
	 * //e.printStackTrace(); } return retVal; }
	 */
	private int updateExtractionErrorCount() {
		String query = "UPDATE ADF_PROCESS_CONTROL SET  EXT_ITERATION_COUNT = (SELECT ISNULL(MAX(EXT_ITERATION_COUNT), 0)+1 FROM ADF_PROCESS_CONTROL "
				+ "WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook + "' AND TEMPLATE_NAME = '"
				+ templateName + "' AND BUSINESS_DATE =  format(convert(datetime,'" + businessDate
				+ "'),'dd-MM-yyyy'))  " + "WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook
				+ "' AND TEMPLATE_NAME = '" + templateName + "' AND BUSINESS_DATE =  format(convert(datetime,'"
				+ businessDate + "'),'dd-MM-yyyy') ";
		try {
			retVal = stmt.executeUpdate(query);
//			connectionMain.commit();
			return retVal;
		} catch (SQLException e) {
			// e.printStackTrace();
			return 0;
		}
	}

	private String getVisionBusinessDate(String countryLeBook) {
		String query = "select  format(convert(datetime,BUSINESS_DATE),'dd-MMM-yyyy')  BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY ||'-'|| LE_BOOK= '"
				+ countryLeBook + "'";
		String feedDate = "";
		try {
			rs = stmt.executeQuery(query);
			if (rs.next()) {
				feedDate = rs.getString("BUSINESS_DATE");
			}
		} catch (SQLException e) {
			InsetAuditTrialData("Get Vision Business date",
					"Exception on getting Vision Business Date for [" + countryLeBook + "]:  " + e.getMessage());
			// e.printStackTrace();
		}
		return feedDate;
	}

	private boolean isValid(String pInput) {
		return !((pInput == null) || (pInput.trim().length() == 0) || ("".equals(pInput)));
	}

	private String replaceMacroValues(String procedureValue) {
//		//System.out.println("***Bef["+procedureValue+"]");
		if (procedureValue.indexOf("#COUNTRY#") > 0) {
			procedureValue = procedureValue.replaceAll("#COUNTRY#", "" + country + "");
		}
		if (procedureValue.contains("#VIEW_NAME#")) {
			procedureValue = procedureValue.replaceAll("#VIEW_NAME#", viewName);
		}
		if (procedureValue.contains("#BOOK_CCY#")) {
			procedureValue = procedureValue.replaceAll("#BOOK_CCY#", bookCcy);
		}
		if (procedureValue.contains("#SUFFIX#")) {
			procedureValue = procedureValue.replaceAll("#SUFFIX#", dbPostFix);
		}
		if (procedureValue.contains("#FILE_PATTERN#")) {
			procedureValue = procedureValue.replaceAll("#FILE_PATTERN#", filePattern);
		}
		if (procedureValue.contains("#PREFIX#")) {
			procedureValue = procedureValue.replaceAll("#PREFIX#", dbPreFix);
		}
		if (procedureValue.indexOf("#LE_BOOK#") > 0) {
			procedureValue = procedureValue.replaceAll("#LE_BOOK#", "" + leBook + "");
		}
		if (procedureValue.indexOf("#BUSINESS_DATE#") > 0) {
			procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#", "" + businessDate + "");
		}
		if (procedureValue.indexOf("#YEAR_MONTH#") > 0) {
			procedureValue = procedureValue.replaceAll("#YEAR_MONTH#", "" + yearMonth + "");
		}
		if (procedureValue.indexOf("#FEED_DATE#") > 0) {
			procedureValue = procedureValue.replaceAll("#FEED_DATE#", "" + feedDate + "");
		}
		if (procedureValue.indexOf("#FEED_CATEGORY#") > 0) {
			procedureValue = procedureValue.replaceAll("#FEED_CATEGORY#", "" + feedCategory + "");
		}
		if (procedureValue.indexOf("#PROGRAM#") > 0) {
			procedureValue = procedureValue.replaceAll("#PROGRAM#", "" + program + "");
		}
		if (procedureValue.indexOf("#DEFAULT_ACQ_PROCESS_TYPE#") > 0) {
			procedureValue = procedureValue.replaceAll("#DEFAULT_ACQ_PROCESS_TYPE#", "" + defaultAcqProcessType + "");
		}
		if (procedureValue.indexOf("#VBD_CL#") > 0) {
			procedureValue = procedureValue.replaceAll("#VBD_CL#", "" + feedDate + "");
		}
		if (procedureValue.indexOf("#FEED_STG_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#FEED_STG_NAME#", "" + feedStgName + "");
		}
		if (procedureValue.indexOf("#DATE_LAST_RUN#") > 0) {
			procedureValue = procedureValue.replaceAll("#DATE_LAST_RUN#", "" + dateLastRun + "");
		}
		if (procedureValue.indexOf("#DATE_LAST_EXTRACTION#") > 0) {
			procedureValue = procedureValue.replaceAll("#DATE_LAST_EXTRACTION#", "" + dateLastRun + "");
		}
		if (procedureValue.indexOf("#DEBUG_FLAG#") > 0) {
			procedureValue = procedureValue.replaceAll("#DEBUG_FLAG#", "" + debugMode + "");
		}
		if (procedureValue.indexOf("#DEBUG_MODE#") > 0) {
			procedureValue = procedureValue.replaceAll("#DEBUG_MODE#", "" + debugMode + "");
		}
		if (procedureValue.indexOf("#TEMPLATE_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#TEMPLATE_NAME#", "" + templateName + "");
		}
		if (procedureValue.indexOf("#PARENT_BUILD#") > 0) {
			procedureValue = procedureValue.replaceAll("#PARENT_BUILD#", "" + parentBuild + "");
		}
		if (procedureValue.indexOf("#MAJOR_BUILD#") > 0) {
			procedureValue = procedureValue.replaceAll("#MAJOR_BUILD#", "" + majorBuild + "");
		}
		if (procedureValue.indexOf("#TABLE_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#TABLE_NAME#", "" + feedStgName + "");
		}
		if (procedureValue.indexOf("#LOGPATH#") > 0) {
			procedureValue = procedureValue.replaceAll("#LOGPATH#", "" + logPath + "");
		}
		if (procedureValue.indexOf("#FREQUENCY#") > 0) {
			procedureValue = procedureValue.replaceAll("#FREQUENCY#", "" + frequencyProcess + "");
		}
//		//System.out.println("***Af["+procedureValue+"]");
		return procedureValue;
	}

	private String replaceMacroValuesInFilePattern(String procedureValue) {
		if (procedureValue.contains("#COUNTRY#")) {
//			if(isValid(LeBook()))
			procedureValue = procedureValue.replaceAll("#COUNTRY#", country);
		}
		/*
		 * if(procedureValue.contains("#ORACLE_SCHEMA#")){ procedureValue =
		 * procedureValue.replaceAll("#ORACLE_SCHEMA#", DbSchema()); }
		 * if(procedureValue.indexOf("#DB_LINK#") > 0){ procedureValue =
		 * procedureValue.replaceAll("#DB_LINK#",DbLinnk()); }
		 * if(procedureValue.contains("#SCHEMA#")){ procedureValue =
		 * procedureValue.replaceAll("#SCHEMA#", DbSchema()); }
		 */
		if (procedureValue.indexOf("#LE_BOOK#") > 0) {
//			if(isValid(LeBook()))
			procedureValue = procedureValue.replaceAll("#LE_BOOK#", leBook);
		}
		if (procedureValue.indexOf("#VERSION_NO#") > 0) {
			int version = ((versionNo - 1) == -1 ? 0 : versionNo - 1);
			procedureValue = procedureValue.replaceAll("#VERSION_NO#", "" + version);
		}
		if (procedureValue.indexOf("#AD_FILE_PATH#") > 0) {
			procedureValue = procedureValue.replaceAll("#AD_FILE_PATH#", adfAdFilePath);
		}
		if (procedureValue.indexOf("#BUSINESS_DATE#") > 0) {
			procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#", businessDate);
		}
		if (procedureValue.indexOf("#PROCESS_FREQ#") > 0) {
			procedureValue = procedureValue.replaceAll("#PROCESS_FREQ#", frequencyProcess);
		}
		if (procedureValue.indexOf("#TEMPLATE_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#TEMPLATE_NAME#", templateName);
		}
		if (procedureValue.indexOf("#DEBUG_MODE#") > 0) {
			procedureValue = procedureValue.replaceAll("#DEBUG_MODE#", debugMode);
		}
		if (procedureValue.indexOf("#LOG_PATH#") > 0) {
			procedureValue = procedureValue.replaceAll("#LOG_PATH#", logPath);
		}
		if (procedureValue.indexOf("#COUNTRY#") > 0) {
			procedureValue = procedureValue.replaceAll("#COUNTRY#", country);
		}
		if (procedureValue.indexOf("#LE_BOOK#") > 0) {
			procedureValue = procedureValue.replaceAll("#LE_BOOK#", leBook);
		}
		if (procedureValue.indexOf("#FEED_DATE#") > 0) {
			procedureValue = procedureValue.replaceAll("#FEED_DATE#", feedDate);
		}
		if (procedureValue.indexOf("#BUSINESS_DATE#") > 0) {
			procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#", businessDate);
		}
		if (procedureValue.indexOf("#TABLE_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#TABLE_NAME#", feedStgName);
		}
		if (procedureValue.indexOf("#FILE_PATH#") > 0) {
			procedureValue = procedureValue.replaceAll("#FILE_PATH#", ftpFileExistingDir);
		}
		if (procedureValue.indexOf("#FILE_NAME#") > 0) {
			procedureValue = procedureValue.replaceAll("#FILE_NAME#", filePattern);
		}
		if (procedureValue.indexOf("#FEED_CATEGORY#") > 0) {
			procedureValue = procedureValue.replaceAll("#FEED_CATEGORY#", feedCategory);
		}
		if (procedureValue.indexOf("#PROGRAM#") > 0) {
			procedureValue = procedureValue.replaceAll("#PROGRAM#", program);
		}
		if (procedureValue.indexOf("#DEFAULT_ACQ_PROCESS_TYPE#") > 0) {
			procedureValue = procedureValue.replaceAll("#DEFAULT_ACQ_PROCESS_TYPE#", defaultAcqProcessType);
		}
		return procedureValue;
	}

	private int getExportFilePath() {
		try {
			Statement stmt = connectionMain.createStatement();
			rs = stmt.executeQuery("SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE = 'ADF_FILE_UPLOAD_PATH'");
			while (rs.next())
				ftpFileExistingDir = rs.getString("VALUE");

			/* xluploadLogFilePath = "F:\\xlupload\\"; */
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			// System.out.println("Error reading values for parameter [ADF_FILE_UPLOAD_PATH]
			// !!\n");
			// System.out.println(e.getMessage());
			InsetAuditTrialData("Export File Path Error",
					"Error on getting the export File path for [ADF_FILE_UPLOAD_PATH]  ");
			return SUCCESS_OPERATION;
		}
	}

	private int doIntegrityProcess() {
		String integrityScriptName1 = integrityScriptName;
		if (isValid(integrityScriptName1)) {
//			String integrityStartTime = getSysteDateForAdfProcess();
//			retVal = updateAcqVesionStatus("INT_START_TIME", integrityStartTime);
			String scriptType = integrityScriptType;
			if ("MACROVAR".equalsIgnoreCase(scriptType)) {
				List<String> hashVariableList = getDynamicHashVariable(integrityScriptName1);
				if (hashVariableList != null && !hashVariableList.isEmpty()) {
					integrityScriptName1 = hashVariableList.get(0);
					scriptType = hashVariableList.get(1);
				}
			}

			integrityScriptName = replaceMacroValuesInFilePattern(integrityScriptName1);
			// Run the Unix script for DBP
			if ("UNIXSCRIPT".equalsIgnoreCase(scriptType)) {
//				retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTIP");
				if ("Y".equalsIgnoreCase(debugMode))
					retVal = InsetAuditTrialData("Executing Integrity Script",
							"Executing Integrity Script[" + integrityScriptName + "]");
				int integrityReturnValue = execUnxComAndGetResult(appFtpUserName, appFtpPassword, appFtpHostName,
						integrityScriptName, unixScriptDir);
				if (integrityReturnValue == 0) {
					// Fetch data from VISION_DBP_ERRORS table and insert into Audit Trail Table
					// Update ACQUISITION_STATUS to Completed with Errors.
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTCOMP");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("Integrity Script Execute Successfully",
								"Integrity Script Execute Successfully");

					List<String> dbpErrorsList = getCountOfErrorsInDBP();
					if (dbpErrorsList != null && !dbpErrorsList.isEmpty()) {
						String errorCount = dbpErrorsList.get(0);
						String errorType = dbpErrorsList.get(0);
						if (Integer.parseInt(errorCount) != 0) {
							if (isValid(errorType) && "W".equalsIgnoreCase(errorType)) {
//								retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "COMPNSERR");
								if ("Y".equalsIgnoreCase(debugMode))
									retVal = InsetAuditTrialData("Data Validated with Warings",
											"Data Validated with Warings :  Count [" + errorCount + "] ");
//								String integrityEndTime = getSysteDateForAdfProcess();
//								logger.info("Warings : integrityEndTime : "+integrityEndTime);
//								retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
								return ERROR_OPERATION;
							} else if (isValid(errorType) && "S".equalsIgnoreCase(errorType)) {
//								retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "COMPSERR");
								if ("Y".equalsIgnoreCase(debugMode))
									retVal = InsetAuditTrialData("Data Validated with Errors",
											"Data Validated with Errors : Count [" + errorCount
													+ "] for more details see Details in Error Screen");
//								String integrityEndTime = getSysteDateForAdfProcess();
//								logger.info("Series Warings : integrityEndTime : "+integrityEndTime);
//								retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
								return ERROR_OPERATION;
							}
						}
					}
				} else {
					// Failed Executing Script
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTERR");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("Integrity Script Execute Failed",
								"Integrity Script Execute Failed [" + integrityScriptName + "] : Retrun Value["
										+ integrityReturnValue + "]");
//					String integrityEndTime = getSysteDateForAdfProcess();
//					logger.info("integrityEndTime : "+integrityEndTime);
//					retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
					return ERROR_OPERATION;
				}
			} else if ("PLSQL".equalsIgnoreCase(scriptType)) {
//				retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTIP");
				String executeIntegrityScriptName = replaceMacroValues(integrityScriptName);
				String integrityStatus = callReadinessProc(executeIntegrityScriptName);
//				//System.out.println("integrityStatus : "+integrityStatus);
				String[] array = integrityStatus.split("@");
				String status = array[0];
				String ErrorMessage = array[1];
				// System.out.println("status : "+status);
				// System.out.println("ErrorMessage : "+ErrorMessage);
				if ("-1".equalsIgnoreCase(status)) {
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTERR");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("Integrity Script Execute Failed",
								"Integrity Script Execute Failed [" + executeIntegrityScriptName + "] Return Value["
										+ status + "]");
//					String integrityEndTime = getSysteDateForAdfProcess();
//					logger.info("PLSQL integrityEndTime : "+integrityEndTime);
//					retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
					return ERROR_OPERATION;
				} else {
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "INTCOMP");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("Integrity Script Execute Successfully",
								"Integrity Script Execute Successfully");
					List<String> dbpErrorsList = getCountOfErrorsInDBP();
					if (dbpErrorsList != null && !dbpErrorsList.isEmpty()) {
						String errorCount = dbpErrorsList.get(0);
						String errorType = dbpErrorsList.get(0);
						if (Integer.parseInt(errorCount) != 0) {
							if (isValid(errorType) && "W".equalsIgnoreCase(errorType)) {
//								retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "COMPNSERR");
								if ("Y".equalsIgnoreCase(debugMode))
									retVal = InsetAuditTrialData("Data Validated with Warings",
											"Data Validated with Warings :  Count [" + errorCount + "] ");
//								String integrityEndTime = getSysteDateForAdfProcess();
//								retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
								return ERROR_OPERATION;
							} else if (isValid(errorType) && "S".equalsIgnoreCase(errorType)) {
//								retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "COMPSERR");
								if ("Y".equalsIgnoreCase(debugMode))
									retVal = InsetAuditTrialData("Data Validated with Errors",
											"Data Validated with Errors : Count [" + errorCount
													+ "] for more details see Details in Error Screen");
//								String integrityEndTime = getSysteDateForAdfProcess();
//								retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
								return ERROR_OPERATION;
							}
						}
					}
				}
			}
		}
//		String integrityEndTime = getSysteDateForAdfProcess();
//		retVal = updateAcqVesionStatus("INT_END_TIME", integrityEndTime);
		return SUCCESS_OPERATION;
	}

	private int doPreActivityProcess() {
		versionNo = getMaxVersionNo();
		String preActivityScripts = preActivityScript;
		String scriptType = isValid(preActivityScriptType) ? preActivityScriptType : "UNIXSCRIPT";
		if ("MACROVAR".equalsIgnoreCase(preActivityScriptType)) {
			List<String> hashVariableList = getDynamicHashVariable(acquisitionReadinessScripts);
			if (hashVariableList != null && !hashVariableList.isEmpty()) {
				preActivityScripts = hashVariableList.get(0);
				scriptType = hashVariableList.get(1);
			}
		}
		if (isValid(preActivityScripts)) {
//				retVal = doInsertAcqVersionsData(versionNo);
			if ("UNIXSCRIPT".equalsIgnoreCase(scriptType)) {
				preActivityScripts = replaceMacroValuesInFilePattern(preActivityScripts);
				if ("Y".equalsIgnoreCase(debugMode))
					InsetAuditTrialData("Executing Pre Activity Script",
							"Executing Pre Activity Script[" + preActivityScripts + "]");
				retVal = execUnxComAndGetResult(appFtpUserName, appFtpPassword, appFtpHostName, preActivityScripts,
						unixScriptDir);
				if (retVal != 0) {
//						retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "PREEXTERR");
					retVal = InsetAuditTrialData("Pre Activity Script Execute Failed",
							"Pre Activity Script Execute Failed [" + preActivityScripts + "]");
					return ERROR_OPERATION;
				} else {
					retVal = InsetAuditTrialData("Pre Activity Script Execute Successful",
							"Pre Activity Script Execute Successful [" + preActivityScripts + "]");
					return SUCCESS_OPERATION;
				}
			} else if ("PLSQL".equalsIgnoreCase(scriptType)) {
				preActivityScripts = replaceMacroValues(preActivityScripts);
				String sqlScriptExeReturn = callProcedure(preActivityScripts, scriptType);
				String[] array = sqlScriptExeReturn.split("@");
				String status = array[0];
				if ("-1".equalsIgnoreCase(status)) {
					return ERROR_OPERATION;
				} else {
					return SUCCESS_OPERATION;
				}
			}
		}
		return SUCCESS_OPERATION;
	}

	private int doUploadProcess() {
		// Upload data into Staging tables from Extracted files
		//// System.out.println("doUploadProcess : "+targetServerScripts);
		String targetServerScripts1 = targetServerScripts;
		if (isValid(targetServerScripts)) {
			String scriptType = targetScriptType;
			if ("MACROVAR".equalsIgnoreCase(targetScriptType)) {
				List<String> hashVariableList = getDynamicHashVariable(targetServerScripts);
				if (hashVariableList != null && !hashVariableList.isEmpty()) {
					targetServerScripts1 = hashVariableList.get(0);
					scriptType = hashVariableList.get(1);
				}
			}

			if ("UNIXSCRIPT".equalsIgnoreCase(scriptType)) {
				targetServerScripts = replaceMacroValuesInFilePattern(targetServerScripts1);
				// Run the Unix script for DBP
//				retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLIP");
				if ("Y".equalsIgnoreCase(debugMode))
					retVal = InsetAuditTrialData("Executing File Upload Script",
							"Executing File Upload Script[" + targetServerScripts + "]");
				int uploadReturnValue = execUnxComAndGetResult(appFtpUserName, appFtpPassword, appFtpHostName,
						targetServerScripts, unixScriptDir);
				if (uploadReturnValue != 0) {
					// Failed Executing Script or Have Upload Errors
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLERR");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("File Upload Script Execute Failed",
								"File Upload Script Execute Failed [" + targetServerScripts + "] : Return Value["
										+ uploadReturnValue + "]");
//					String uploadEndTime = getSysteDateForAdfProcess();
//					retVal = updateAcqVesionStatus("UPL_END_TIME", uploadEndTime);
					return ERROR_OPERATION;
				} else {
					List<String> uploadErrorsList = getUploadErrors();
					if (uploadErrorsList != null && !uploadErrorsList.isEmpty()) {
//						retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLRECERR");
						if ("Y".equalsIgnoreCase(debugMode))
							retVal = InsetAuditTrialData("File Uploaded with Invalid data",
									"File Uploaded with Invalid data");
//						String uploadEndTime = getSysteDateForAdfProcess();
//						retVal = updateAcqVesionStatus("UPL_END_TIME", uploadEndTime);						
						return ERROR_OPERATION;
					}
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLCOMP");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("File Upload into Staging Table Successfully",
								"File Upload into Staging Table[" + feedStgName + "] Successfully");
				}
			} else if ("PLSQL".equalsIgnoreCase(scriptType)) {
//				retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLIP");
				String executeTargetServerScripts = replaceMacroValues(targetServerScripts);
				String sqlScriptExeReturn = callReadinessProc(executeTargetServerScripts);
				String[] array = sqlScriptExeReturn.split("@");
				String status = array[0];
				String ErrorMessage = array[1];
				if ("-1".equalsIgnoreCase(status)) {
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLERR");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("File Upload Script Execute Failed",
								"File Upload Script Execute Failed [" + executeTargetServerScripts + "] Return Values["
										+ status + "]");
//					String uploadEndTime = getSysteDateForAdfProcess();
//					retVal = updateAcqVesionStatus("UPL_END_TIME", uploadEndTime);
					return ERROR_OPERATION;
				} else {
					List<String> uploadErrorsList = getUploadErrors();
					if (uploadErrorsList != null && !uploadErrorsList.isEmpty()) {
//						retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLRECERR");
						if ("Y".equalsIgnoreCase(debugMode))
							retVal = InsetAuditTrialData("File Uploaded with Invalid data",
									"File Uploaded with Invalid data");
//						String uploadEndTime = getSysteDateForAdfProcess();
//						retVal = updateAcqVesionStatus("UPL_END_TIME", uploadEndTime);						
						return ERROR_OPERATION;
					}
//					retVal = updateStausOfEachProcess(ACQUISITION_STATUS, "UPLCOMP");
					if ("Y".equalsIgnoreCase(debugMode))
						retVal = InsetAuditTrialData("File Upload into Staging Table Successfully",
								"File Upload into Staging Table[" + feedStgName + "] Successfully");
				}

			}

//			String uploadEndTime = getSysteDateForAdfProcess();
//			retVal = updateAcqVesionStatus("UPL_END_TIME", uploadEndTime);

		}
		return SUCCESS_OPERATION;
	}

	private List<String> getUploadErrors() {
		List<String> commonVbs = new ArrayList<String>();
		try {
			String strQuery = new String(
					"SELECT TEMPLATE_NAME, ERROR_MSG, SEQUENCE_ID FROM VISION_PREUPLOAD_ERRORS WHERE COUNTRY = '"
							+ country + "' AND LE_BOOK = '" + leBook + "' "
							+ "AND BUSINESS_DATE = format(convert(datetime,'" + businessDate
							+ "'),'dd-MMM-yyyy') AND TABLE_NAME = UPPER('" + feedStgName + "')  AND TEMPLATE_NAME = '"
							+ templateName + "' " + "AND FEED_DATE = format(convert(datetime,'" + feedDate
							+ "'),'dd-MMM-yyyy') ORDER BY TEMPLATE_NAME, SEQUENCE_ID ");
			rs = stmt.executeQuery(strQuery);
			if (rs.next()) {
				commonVbs.add(rs.getString("TEMPLATE_NAME"));
				commonVbs.add(rs.getString("ERROR_MSG"));
			}
			return commonVbs;
		} catch (Exception e) {
			return null;
		}

	}

	private int getMaxVersionNo() {
		int count = 0;
		String strQuery = new String(
				"SELECT ISNULL(MAX(VERSION_NO), 0) VERSION_NO FROM ACQ_VERSION_NO WHERE COUNTRY = '" + country
						+ "' AND LE_BOOK = '" + leBook + "' AND " + "BUSINESS_DATE = format(convert(datetime,'"
						+ businessDate + "'),'dd-MMM-yyyy') AND FEED_DATE =  format(convert(datetime,'" + feedDate
						+ "'),'dd-MMM-yyyy')  AND TEMPLATE_NAME = '" + templateName + "' ");
		try {
			rs = stmt.executeQuery(strQuery);
			if (rs.next()) {
				count = rs.getInt("VERSION_NO");
			}
			return count;
		} catch (Exception ex) {
			ex.printStackTrace();
			return count;
		}
	}

	private ArrayList<String> getCountOfErrorsInDBP() {
		ArrayList<String> commonVbs = new ArrayList<String>();
		try {
			String strQuery = new String(
					"SELECT COUNT(1) ERROR_COUNT, MIN(CASE WHEN T2.ERROR_TYPE IN (1,3) THEN 'W' WHEN T2.ERROR_TYPE IN (2) THEN 'S' ELSE 'N' END) ERROR_TYPE "
							+ "FROM VISION_DBP_ERRORS T1, ERROR_CODES T2 WHERE T1.ERROR_CODE = T2.ERROR_CODE AND COUNTRY = '"
							+ country + "' AND LE_BOOK = '" + leBook + "' "
							+ "AND BUSINESS_DATE =  format(convert(datetime,'" + businessDate + "'),'dd-MMM-yyyy')  "
							+ "AND FEED_DATE = format(convert(datetime,'" + feedDate
							+ "'),'dd-MMM-yyyy') AND TEMPLATE_NAME = '" + templateName + "' ");
			rs = stmt.executeQuery(strQuery);
			if (rs.next()) {
				commonVbs.add(rs.getString("ERROR_COUNT"));
				commonVbs.add(rs.getString("ERROR_TYPE"));
			}
			return commonVbs;
		} catch (Exception e) {
//			doFinishingSteps();
			return null;
		}
	}

	/*
	 * private int doInsertAcqVersionsData(int maxSeq){ int intValue =
	 * insetAdfAcqVersion(maxSeq+1); return intValue; }
	 * 
	 * private int insetAdfAcqVersion(int versionNo){ String query =
	 * "Insert Into ACQ_VERSION_NO (COUNTRY, LE_BOOK, BUSINESS_DATE, FEED_DATE, TEMPLATE_NAME, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, "
	 * +
	 * " VERSION_NO, PROCESS_START_TIME, PROCESS_END_TIME, EXT_START_TIME, EXT_END_TIME, UPL_START_TIME, UPL_END_TIME, INT_START_TIME, INT_END_TIME, ACQ_VERSION_STATUS_NT, "
	 * +
	 * " ACQ_VERSION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"
	 * + " Values ('"+country+"' , '"+leBook+"', To_Date('"
	 * +businessDate+"', 'DD-Mon-RRRR HH24:MI:SS'),  To_Date('"
	 * +feedDate+"', 'DD-Mon-RRRR HH24:MI:SS'), '"+templateName+"', " +
	 * ""+acquisitionProcessTypeAt+", '"+acquisitionProcessType+"', "
	 * +versionNo+", To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), " +
	 * "To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), To_Date('', 'DD-Mon-RRRR HH24:MI:SS'),"
	 * +
	 * "To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), "
	 * +
	 * "To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), To_Date('', 'DD-Mon-RRRR HH24:MI:SS'), 1, 0, 7, 0, 9999, 9999, 0, sysdate, sysdate) "
	 * ; try { retVal = stmt.executeUpdate(query); } catch (SQLException e) {
	 * //e.printStackTrace(); return ERROR_OPERATION; } return retVal; }
	 */
	private String callProcedure(String procedureScript, String callType) {
//		//System.out.println("***procedureScript["+procedureScript+"] callType["+callType+"]");
		CallableStatement cs = null;
		String status = "0";
		String errorMsg = "";
		String procedure = procedureScript;
		try {
			connnectToDatabase(jdbcUrlMain, username, password);
			procedure = replaceMacroValues(procedure);
//			int outPrams = StringUtils.countMatches(procedure, "OUTPUT_");
			int outPrams = 2;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			cs = connectionMain.prepareCall("{call " + procedure + "}");
			for (int idx = 1; idx <= outPrams; idx++) {
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}

			ResultSet rs = cs.executeQuery();
			status = cs.getString(1);
			errorMsg = cs.getString(2);
			rs.close();
			if ("-1".equalsIgnoreCase(status)) {
				InsetAuditTrialData("" + callType + " Execution Failed",
						"Execute " + sourceScriptType + " Failed : [" + procedure + "]  Error : " + errorMsg.trim());
				status = "-1";
				return status + "@" + errorMsg;
			} else {
				if ("Y".equalsIgnoreCase(debugMode))
					InsetAuditTrialData("Execute PLSQL Successfully ",
							"Execute PLSQL Successfully : [" + procedure + "]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			InsetAuditTrialData("" + callType + " Execution Failed",
					"Execute PLSQL Failed : [" + procedure + "]  Error : " + ex.getMessage().trim());
			status = "-1" + "@" + errorMsg;
		}
		return status + "@" + errorMsg;
	}

	class DriverShim implements Driver {
		private Driver driver;

		DriverShim(Driver d) {
			this.driver = d;
		}

		public boolean acceptsURL(String u) throws SQLException {
			// System.out.println(this.driver.acceptsURL(u));
			return this.driver.acceptsURL(u);
		}

		public Connection connect(String u, Properties p) throws SQLException {
			return this.driver.connect(u, p);
		}

		public int getMajorVersion() {
			return this.driver.getMajorVersion();
		}

		public int getMinorVersion() {
			return this.driver.getMinorVersion();
		}

		public DriverPropertyInfo[] getPropertyInfo(String u, Properties p) throws SQLException {
			return this.driver.getPropertyInfo(u, p);
		}

		public boolean jdbcCompliant() {
			return this.driver.jdbcCompliant();
		}

		@Override
		public Logger getParentLogger() throws SQLFeatureNotSupportedException {
			return null;
		}
	}
}