import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jolbox.bonecp.BoneCP;
import com.jolbox.bonecp.BoneCPConfig;

import jcifs.util.Base64;

public class AdfExtraction {

	static final String SECRET = "Spiral Architect";
	int returnValue = 0;
	Connection connectionMain = null;
	Connection connection = null;
	Statement stmt = null;
	ResultSet rs;
	String unixScriptDir = "/home/vision/execs/";
	String appFtpUserName = "vision";
	String appFtpPassword = "vision123";
	int retVal = 0;
	int READINESS_ERRONEOUS_EXIT = 2;
	int ERROR_OPERATION = 1;
	int SUCCESS_OPERATION = 0;
	int DBCONNECTIONERROR = 3;
	int INVALIDARGSPASS = 4;
	private String country = "";
	private String leBook = "";
	private String businessDate = "";
	private String businessDateInYerMonthDateFormat = "";
	private BoneCPConfig config = null;
	private BoneCP connectionPool = null;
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
	private String viewName = "";
	private String bookCcy = "";
	private String dateLastRun = "";
	private String debugMode = "N";
	private String ipAddress = "";
	private String dbServiceName = "";
	private String serverIp = "";
	private String serverHostName = "";
	private String serverUser = "";
	private String serverPassword = "";
	private String hostName = "";
	private String userName = "";
	private String passWord = "";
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
	private String rttBusinessDate = "";
	private String rttFeedDate = "";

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
//test commit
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
	private int connectionTestTimeout = 3600;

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
	String environmentNode = System.getenv("VISION_NODE_NAME");

	/* Disable Below line to test in Local using Eclipse */
	String classPath = System.getenv("VISION_CLASS_PATH");
	String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
	String username = System.getenv("VISION_USER_NAME");
	String password = System.getenv("VISION_PASSWORD");
	String jdbcUrlMain = System.getenv("VISION_APP_CONNECT_STRING");
	String appFtpHostName = "";

	/* Enable Below line to test in Local using Eclipse */
	/*
	 * String environmentParam = "UAT"; String username = "VISION"; String password
	 * = "Vision@123"; String jdbcUrlMain =
	 * "jdbc:sqlserver://SERVER115\\SQL2012:1450;databaseName=VISION";
	 */

	/*
	 * String environmentParam = "PRODUCTION"; String username = "VISION"; String
	 * password = "Vision@123"; String jdbcUrlMain =
	 * "jdbc:sqlserver://10.16.1.41\\SQL2012:1450;databaseName=VISION"; //String
	 * classPath = "E:/Yogesh/CALBank/ADFCron/JARFILES/"; String classPath=
	 * "D:/MY WORKSPACES/WorkSpace_CAL/AdfAcquisition/lib";
	 */

	// String jdbcUrlMain = "jdbc:sqlserver://10.16.1.115:1450;databaseName=VISION";
	String jdbcUrl = "";
	private String serverName = "";
	private static String quote = "'";
	private static String inputDateFormat = "dd-MMM-yyyy";
	private static String inputDateFormatWithTime = "dd-MMM-yyyy HH:MI:SS";
	String successRecs = "";
	String failureRecs = "";
	boolean isValidCountry = false;
	boolean isValidLeBook = false;
	protected static String countryIn = "";
	protected static String leBookIn = "";
	protected static String businessDateIn = "";
	protected static String templateNameIn = "";
	private String dbSetParam1 = "";
	private String dbSetParam2 = "";
	private String dbSetParam3 = "";
	private String version = "";
	private String timeZone = "";
//	public final static String classPath = "/vision/java_execs/";

	/* String classPath="D:/lib/"; */
	public int doUploadData(String countryObj, String leBookObj, String businessDateObj, String templateNameObj) {
		try {
			countryIn = countryObj;
			leBookIn = leBookObj;
			businessDateIn = businessDateObj;
			templateNameIn = templateNameObj;
			// String environmentParam = "PRODUCTION";
			// System.out.println("JDBC_URL --> ["+jdbcUrlMain+"]");
			if (!isValid(jdbcUrlMain)) {
				if (environmentParam.equalsIgnoreCase("PRODUCTION")) {
					// jdbcUrlMain = "jdbc:oracle:thin:@10.100.20.145:1540:VISION";
					jdbcUrlMain = "jdbc\\:sqlserver\\://10.16.1.115\\SQL2012:1450;databaseName=VISION";
					// System.out.println("Not Valid DB URL for PRODUCTION DB:"+jdbcUrlMain);
					return DBCONNECTIONERROR;
				} else if (environmentParam.equalsIgnoreCase("UAT")) {
					// jdbcUrlMain = "jdbc:oracle:thin:@10.100.4.100:1521:VISIONUAT";
					jdbcUrlMain = "jdbc\\:sqlserver\\://10.16.1.115\\SQL2012:1450;databaseName=VISION";
					// System.out.println("Not Valid DB URL for UAT DB:"+jdbcUrlMain);
					/*
					 * username = "vision"; password = "visionprod";
					 */
					return DBCONNECTIONERROR;
				}
			}
			// System.out.println("GKR1");
			password = passwordDecrypt(password);
			// Hard code the connection detail in the below to test in eclipse
			if (!isValid(jdbcUrlMain)) {
				// System.out.println("GKR2");
				jdbcUrlMain = "jdbc:oracle:thin:@10.100.20.145:1540:VISION"; // Production UBA
				// System.out.println("Not Valid DB URL:"+jdbcUrlMain);
				// jdbcUrlMain = "jdbc:oracle:thin:@10.100.20.145:1540:VISION";

			}
			// System.out.println("GKR3");
			// System.out.println("**********"+jdbcUrlMain+":"+username+":"+password+":"+environmentParam+":"+environmentNode+":"+classPath+"**********");
			retVal = connnectToDatabase(jdbcUrlMain, username, password);
			if (retVal != SUCCESS_OPERATION) {
				doFinishingSteps();
				return DBCONNECTIONERROR;
			}

			// System.out.println("GKR4");
			getServerCredentials(environmentParam, environmentNode, "NODE_IP");
			//// System.out.println("&&&&&&&&START for Query Start
			//// &&&&&&&&&&&"+countryObj+":"+leBookObj+":"+businessDateObj+":"+templateNameObj+":");
			//// System.out.println("&&&&&&&&START for Query End &&&&&&&&&&&");

			// System.out.println("GKR5");
			int dataExitt = getProcessControlsData(countryObj, leBookObj, businessDateObj, templateNameObj);
			if (dataExitt != SUCCESS_OPERATION) {
				updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
				doFinishingSteps();
				return ERROR_OPERATION;
			}

			// System.out.println("GKR6");
			dataExitt = getExportFilePath(acquisitionProcessType);
			if (dataExitt != SUCCESS_OPERATION) {
				updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
				doFinishingSteps();
				return ERROR_OPERATION;
			}

			// System.out.println("GKR7");
			//// System.out.println("ftpFileExistingDir:"+ftpFileExistingDir);
			int value = getADFDelimiter();
			if (value != SUCCESS_OPERATION) {
				updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
				doFinishingSteps();
				return ERROR_OPERATION;
			}
			//// System.out.println("adfDelimiter:"+adfDelimiter);

			// System.out.println("GKR8");
			if (feedDate.length() == 0 || feedDate.equalsIgnoreCase(null))
				feedDate = getVisionBusinessDate(country + "-" + leBook);
			if ("SQL".equalsIgnoreCase(readinessScriptType) || "PLSQL".equalsIgnoreCase(readinessScriptType)
					|| "PLSQLF".equalsIgnoreCase(readinessScriptType) || "SQL".equalsIgnoreCase(sourceScriptType)
					|| "PLSQL".equalsIgnoreCase(sourceScriptType) || "PLSQLF".equalsIgnoreCase(sourceScriptType)
					|| "PLSQLB".equalsIgnoreCase(sourceScriptType) || "CREATE".equalsIgnoreCase(sourceScriptType)) {
				returnValue = doDBConnection();
				if (returnValue != SUCCESS_OPERATION) {
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return returnValue;
				}
			}

			// System.out.println("GKR9");
			// Change BY Prakash ON 1-Mar-2019
			if ("MACROVAR".equalsIgnoreCase(sourceScriptType)) {
				returnValue = doDBConnection();
				if (returnValue != SUCCESS_OPERATION) {
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return returnValue;
				}
			}
			//// System.out.println("Client DB connection Successful");
		} catch (ClassNotFoundException e) {
			// e.printStackTrace();
			InsetAuditTrialData("Error on Getting Init Params",
					"Error on getting the initial information to process the doUpload :" + e.getMessage());
			updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
			doFinishingSteps();
			return ERROR_OPERATION;
		}
		int readinessFlag = 0;
		if (!"NONE".equalsIgnoreCase(readinessScriptType)) {
			String scriptType = "";
			if ("MACROVAR".equalsIgnoreCase(readinessScriptType)) {
				List<String> hashVariableList = getDynamicHashVariable(acquisitionReadinessScripts);
				if (hashVariableList != null && !hashVariableList.isEmpty()) {
					acquisitionReadinessScripts = hashVariableList.get(0);
					scriptType = hashVariableList.get(1);
				}
			} else {
				scriptType = readinessScriptType;
			}
			// Call Procedure to check Readiness
			if ("PLSQL".equalsIgnoreCase(scriptType)) {
				String readinessStatus = callReadinessProc(acquisitionReadinessScripts);
				String[] array = readinessStatus.split("@");
				String status = array[0];
				String ErrorMessage = array[1];
				if (!"0".equalsIgnoreCase(status)) {
					updateStausOfEachProcess("ACQUISITION_STATUS", "READYERR");
					doFinishingSteps();
					return READINESS_ERRONEOUS_EXIT;
				}
				readinessFlag = Integer.parseInt(status);
			} else if ("PLSQLFUNC".equalsIgnoreCase(scriptType)) {
				String readinessStatus = callReadinessProcFunction(acquisitionReadinessScripts);
				String[] array = readinessStatus.split("@");
				String status = array[0];
				String ErrorMessage = array[1];
				if (!"0".equalsIgnoreCase(status)) {
					updateStausOfEachProcess("ACQUISITION_STATUS", "READYERR");
					doFinishingSteps();
					return READINESS_ERRONEOUS_EXIT;
				}
				readinessFlag = Integer.parseInt(status);
			} else if ("PLSQLB".equalsIgnoreCase(scriptType)) {
				/*
				 * String readinessStatus = callReadinessProcBlock(acquisitionReadinessScripts);
				 * String[] array = readinessStatus.split("@"); String status = array[0]; String
				 * ErrorMessage = array[1]; if(!"0".equalsIgnoreCase(status)){
				 * doFinishingSteps(); return READINESS_ERRONEOUS_EXIT; } readinessFlag =
				 * Integer.parseInt(status);
				 */
				retVal = InsetAuditTrialData("Readiness Script", "PLSQL Block is not allowed for Readiness script !");
				updateStausOfEachProcess("ACQUISITION_STATUS", "READYERR");
				doFinishingSteps();
				return READINESS_ERRONEOUS_EXIT;

			} else if ("SQL".equalsIgnoreCase(scriptType)) {
				String query = replaceMacroValues(acquisitionReadinessScripts);
				String readinessStatus = getAdfProcessReadiness(query);
				if (!readinessStatus.equalsIgnoreCase("0")) {
					updateStausOfEachProcess("ACQUISITION_STATUS", "READYERR");
					doFinishingSteps();
					return READINESS_ERRONEOUS_EXIT;
				}
				InsetAuditTrialData("Readiness Process : Execute Successfully ", "Execute Successfully");
				readinessFlag = Integer.parseInt(readinessStatus);
			} else if ("UNIXSCRIPT".equalsIgnoreCase(scriptType)) {
				String parseAcquisitionReadinessScripts = replaceMacroValuesInFilePattern(acquisitionReadinessScripts);
				InsetAuditTrialData("Readiness Process : Checking Readiness",
						"Readiness Process : Checking Readiness [" + parseAcquisitionReadinessScripts + "]  ");
				int uploadReturnValue = execUnxComAndGetResult(serverUser, serverPassword, serverIp, serverPort,
						parseAcquisitionReadinessScripts, unixScriptDir);
				if (uploadReturnValue != 0) {
					retVal = InsetAuditTrialData("Readiness  Script Execute Failed", "Readiness Script Execute Failed ["
							+ parseAcquisitionReadinessScripts + "] : Return Value[" + uploadReturnValue + "]");
					return ERROR_OPERATION;
				}
				InsetAuditTrialData("Readiness Process : Readiness Sucessfully",
						"Readiness Process : Readiness Sucessfully");
				readinessFlag = uploadReturnValue;
			}

		}
		if (readinessFlag == 0) {
			String scriptType = "PLSQL";
			scriptType = sourceScriptType;
			String sourceScriptName = sourceServerScripts;

			// System.out.println("sourceScriptName : "+sourceScriptName+" scriptType :
			// "+scriptType);
			if (isValid(sourceScriptName)) {
				if ("MACROVAR".equalsIgnoreCase(sourceScriptType)) {
					List<String> hashVariableList = getDynamicHashVariable(sourceServerScripts);
					if (hashVariableList != null && !hashVariableList.isEmpty()) {
						sourceScriptName = hashVariableList.get(0);
						scriptType = hashVariableList.get(1);
					}
				}
			}
			if ("EXTDIRECT".equalsIgnoreCase(sourceScriptType)) {
				//// System.out.println("***EXTDIRECT START***");
				DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
				Date date = new Date();
				//// System.out.println("START OF OPERATION:"+dateFormat.format(date));
				//// //2016/11/16 12:08:43
				String tableName = feedStgName;
				//// System.out.println("tableName:"+feedStgName);
				//// System.out.println("sourceScriptName:"+sourceScriptName);
				ArrayList macVarSrcAL = new ArrayList();
				Pattern patternSrc = Pattern.compile("#(.*?)#");
				Matcher matcherSrc = patternSrc.matcher(sourceScriptName);
				while (matcherSrc.find()) {
					// System.out.println(matcherSrc.group(1));
					macVarSrcAL.add(matcherSrc.group(1));
				}
				ArrayList macValSrcAL = new ArrayList<>();
				getMacVarValueFromProcessControl(macVarSrcAL, macValSrcAL);

				for (int ctr = 1; ctr <= macVarSrcAL.size(); ctr++) {
					Object actCol = "#" + macVarSrcAL.get(ctr - 1) + "#";
					Object actValue = macValSrcAL.get(ctr - 1);
					sourceScriptName = sourceScriptName.replace((CharSequence) actCol, quote + actValue + quote);
				}

				String exceptionColListStr = "";
				ArrayList tarTableColNameListAL = new ArrayList();
				ArrayList tarTableDateTypeListAL = new ArrayList();
				ArrayList tarTableDateLenListAL = new ArrayList();
				ArrayList tarTableDatePreListAL = new ArrayList();
				ArrayList tarTableDateScaleListAL = new ArrayList();
				ArrayList tarTableNullableListAL = new ArrayList();
				boolean isDateLastModified = false;
				boolean isDateCreated = false;
				try {
					if (isValid(tableName)) {
						String sql = "SELECT TABLE_NAME, COLUMN_NAME, NULLABLE, DATA_TYPE FROM USER_TAB_COLUMNS WHERE TABLE_NAME='"
								+ tableName + "' AND NULLABLE='N'";
						try {
							Statement stmt = connectionMain.createStatement();
							rs = stmt.executeQuery(sql);
							int i = 0;
							while (rs.next()) {
								if (isValid(exceptionColListStr))
									exceptionColListStr = exceptionColListStr + adfDelimiter
											+ (String) rs.getObject("COLUMN_NAME");
								else
									exceptionColListStr = (String) rs.getObject("COLUMN_NAME");
								i++;
							}
							stmt.close();
						} catch (Exception ex) {
							ex.printStackTrace();
						}
					}
					//// System.out.println("exceptionColListStr:"+exceptionColListStr);
					String[] exceptionColList = exceptionColListStr.split("\\" + adfDelimiter);
					String[] exceptionColValue = new String[exceptionColList.length];
					if (exceptionColList.length != 0) {
						for (int i = 0; i <= exceptionColList.length - 1; i++) {
							if ("COUNTRY".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = country;
							} else if ("LE_BOOK".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = leBook;
							} else if ("FEED_DATE".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = feedDate;
							} else if ("FEED_CATEGORY".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = feedCategory;
							} else if ("BUSINESS_DATE".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = businessDate;
							} else if ("FEED_STATUS".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = "N";
							} else if ("YEAR_MONTH".equalsIgnoreCase(exceptionColList[i])) {
								exceptionColValue[i] = yearMonth;
							} else {
								exceptionColValue[i] = "NO VALUE";
							}
						}
					}
					//// System.out.println("exceptionColList:"+exceptionColList);
					//// System.out.println("exceptionColValue:"+exceptionColValue);
					if (isValid(tableName)) {
						String sql = "SELECT COLUMN_NAME, DATA_TYPE, DATA_LENGTH, DATA_PRECISION, DATA_SCALE, NULLABLE FROM USER_TAB_COLUMNS WHERE TABLE_NAME='"
								+ tableName + "'";
						try {
							Statement stmt = connectionMain.createStatement();
							rs = stmt.executeQuery(sql);
							int i = 0;
							while (rs.next()) {
								tarTableColNameListAL.add(rs.getObject("COLUMN_NAME"));
								tarTableDateTypeListAL.add(rs.getObject("DATA_TYPE"));
								tarTableDateLenListAL.add(rs.getObject("DATA_LENGTH"));
								tarTableDatePreListAL.add(rs.getObject("DATA_PRECISION"));
								tarTableDateScaleListAL.add(rs.getObject("DATA_SCALE"));
								tarTableNullableListAL.add(rs.getObject("NULLABLE"));
								i++;
							}
							stmt.close();
						} catch (Exception ex) {
							ex.printStackTrace();
						}
					}
					//// System.out.println("tarTableColNameListAL:"+tarTableColNameListAL.size());
					//// System.out.println("tarTableDateTypeListAL:"+tarTableDateTypeListAL.size());
					//// System.out.println("tarTableDateLenListAL:"+tarTableDateLenListAL.size());
					//// System.out.println("tarTableDatePreListAL:"+tarTableDatePreListAL.size());
					//// System.out.println("tarTableDateScaleListAL:"+tarTableDateScaleListAL.size());
					//// System.out.println("tarTableNullableListAL:"+tarTableNullableListAL.size());
					if (isValid(tableName) && isValid(sourceScriptName)) {
						InsetAuditTrialData("Source Script Execution Successfully",
								"Pre Extraction Success [" + "SourceScriptName:" + sourceScriptName + "] ["
										+ "SourceScriptType:" + sourceScriptType + "]");
					} else {
						InsetAuditTrialData("Source Script Execution Failed",
								"Pre Extraction Error [" + "SourceScriptName:" + sourceScriptName + "] ["
										+ "SourceScriptType:" + sourceScriptType + "]");
						updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
						doFinishingSteps();
						return ERROR_OPERATION;
					}
					Statement stmt = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
							ResultSet.CONCUR_READ_ONLY);
					// System.out.println("sourceScript execution query:"+sourceScriptName);
					if (isValid(dbSetParam1))
						stmt.executeUpdate(dbSetParam1);
					if (isValid(dbSetParam2))
						stmt.executeUpdate(dbSetParam2);
					if (isValid(dbSetParam3))
						stmt.executeUpdate(dbSetParam3);
					ResultSet rs = stmt.executeQuery(sourceScriptName);
					// System.out.println("sourceScript execution successful");
					rs.last();
					int noOfRows = rs.getRow();
					//// System.out.println("Total Number of Row"+ ":" +noOfRows);
					rs.beforeFirst();
					int colCount = rs.getMetaData().getColumnCount();
					StringBuffer strBufPrepareInsertQuery = null;

					String targetQuery = targetServerScripts;

					/*
					 * targetQuery =
					 * "Insert Into FINANCIAL_FEED_STG (COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID, VISION_GL, VISION_OUC, TRAN_CCY, TRAN_TYPE, "
					 * +
					 * " TRAN_AMT_LCY, TRAN_AMT_FCY, TRAN_DATE, VALUE_DATE, SCHM_TYPE, FEED_DATE, FEED_CATEGORY, "
					 * +
					 * " FEED_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, COST_CENTER, PROFIT_CENTER, "
					 * +
					 * " VISION_GL_OLD, UPLOAD_STATUS, GL_TRANS_STATUS, VALUE_AMT, BUSINESS_DATE, BS_FLAG, BS_FLAG_AT) values ( "
					 * +
					 * " #COUNTRY#,#SQL_LE_BOOK#,#SQL_CUSTOMER_ID#, #SQL_CONTRACT_ID#, #SQL_VISION_GL#, #SQL_VISION_OUC#, #SQL_TRAN_CCY#, "
					 * +
					 * " #SQL_TRAN_TYPE#,#SQL_TRAN_AMT_LCY#, #SQL_TRAN_AMT_FCY#, Format(#SQL_TRAN_DATE#,'dd-MMM-yyyy'), "
					 * +
					 * " Format(#SQL_VALUE_DATE#,'dd-MMM-yyyy'), #SQL_SCHM_TYPE#, Format(#SQL_FEED_DATE#,'dd-MMM-yyyy'), #SQL_FEED_CATEGORY#, #SQL_FEED_STATUS#, "
					 * + " Format(#SQL_DATE_LAST_MODIFIED#,'dd-MMM-yyyy HH:MI:SS'), "+
					 * " Format(#SQL_DATE_CREATION#,'dd-MMM-yyyy HH:MI:SS'), #SQL_COST_CENTER#, #SQL_PROFIT_CENTER#, "
					 * +
					 * " #SQL_VISION_GL_OLD#, #SQL_UPLOAD_STATUS#, #SQL_GL_TRANS_STATUS#, #SQL_VALUE_AMT#, "
					 * + " Format(#BUSINESS_DATE#,'dd-MMM-yyyy'), #SQL_BS_FLAG#, #SQL_BS_FLAG_AT#)";
					 */

					ArrayList macVarTarAL = new ArrayList();

					ArrayList macValTarAL = new ArrayList<>();

					ArrayList sqlMacVarTarAL = new ArrayList();

//						ArrayList srcColNameAL = new ArrayList();

					if ("EXTDIRECT".equalsIgnoreCase(targetScriptType) && isValid(targetQuery)) {
						//// System.out.println("targetQuery:"+targetQuery);
						Pattern patternTar = Pattern.compile("#(.*?)#");
						Matcher matcherTar = patternTar.matcher(targetQuery);
						while (matcherTar.find()) {
							// System.out.println(matcherTar.group(1));
							macVarTarAL.add(matcherTar.group(1));
						}

						getMacVarValueFromProcessControl(macVarTarAL, macValTarAL);
						//// System.out.println("macVarTarAL:"+macVarTarAL);
						//// System.out.println("macVarTarALSize:"+macVarTarAL.size());
						//// System.out.println("macValTarAL:"+macValTarAL);
						//// System.out.println("macValTarALSize:"+macValTarAL.size());

						for (int ctr = 1; ctr <= macVarTarAL.size(); ctr++) {
							Object actCol = "#" + macVarTarAL.get(ctr - 1) + "#";
							Object actValue = macValTarAL.get(ctr - 1);
							if (String.valueOf(actValue).contains("#SQL_"))
								targetQuery = targetQuery.replace((CharSequence) actCol, String.valueOf(actValue));
							else if (isValid(String.valueOf(actValue)))
								targetQuery = targetQuery.replace((CharSequence) actCol, quote + actValue + quote);
							else
								targetQuery = targetQuery.replace((CharSequence) actCol, quote + quote);
						}
						// System.out.println("MacroVar changed target query:"+targetQuery);
						Pattern sqlPatternTar = Pattern.compile("#SQL_(.*?)#");
						Matcher sqlMatcherTar = sqlPatternTar.matcher(targetQuery);
						while (sqlMatcherTar.find()) {
							sqlMacVarTarAL.add(sqlMatcherTar.group(1));
						}
						//// System.out.println("sqlMacVarTarAL Size:"+sqlMacVarTarAL.size());
						/*
						 * if(rs.next()){ for (int columnIndex= 1 ;columnIndex <= colCount;
						 * columnIndex++){
						 * srcColNameAL.add(rs.getMetaData().getColumnName(columnIndex)); } }
						 * //System.out.println("srcColNameAL Size:"+srcColNameAL.size());
						 */
					} else {
						strBufPrepareInsertQuery = new StringBuffer("Insert into " + tableName + " (");
						try {
							for (int columnIndex = 1; columnIndex <= colCount; columnIndex++) {
								boolean isCoumnExtArr = isColumnNameExistsInArrayInSen(
										rs.getMetaData().getColumnName(columnIndex), exceptionColList);
								if (!isCoumnExtArr)
									strBufPrepareInsertQuery.append(rs.getMetaData().getColumnName(columnIndex));

								if (columnIndex != colCount && !isCoumnExtArr)
									strBufPrepareInsertQuery.append(",");
								else if (columnIndex == colCount) {
									if (!strBufPrepareInsertQuery.toString()
											.substring((strBufPrepareInsertQuery.toString().length() - 1),
													strBufPrepareInsertQuery.toString().length())
											.contains(","))
										strBufPrepareInsertQuery.append(",");
									for (int i = 0; i <= exceptionColList.length - 1; i++) {
										if (i == exceptionColList.length - 1) {
											strBufPrepareInsertQuery.append(exceptionColList[i]);
											if (!strBufPrepareInsertQuery.toString().toUpperCase()
													.contains("DATE_LAST_MODIFIED")
													&& getColumnIndexInSen("DATE_LAST_MODIFIED",
															tarTableColNameListAL) >= 0) {
												strBufPrepareInsertQuery.append(", DATE_LAST_MODIFIED");
												isDateLastModified = true;
											}
											if (!strBufPrepareInsertQuery.toString().toUpperCase()
													.contains("DATE_CREATION")
													&& getColumnIndexInSen("DATE_CREATION",
															tarTableColNameListAL) >= 0) {
												strBufPrepareInsertQuery.append(", DATE_CREATION");
												isDateCreated = true;
											}
											strBufPrepareInsertQuery.append(") values (");
										} else
											strBufPrepareInsertQuery.append(exceptionColList[i] + ",");
									}
								}
							}
						} catch (Exception e) {
							// e.printStackTrace();
							updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
							doFinishingSteps();
							return ERROR_OPERATION;
						}
						// System.out.println("Insert query column names
						// done:"+strBufPrepareInsertQuery.toString());
						noOfRows = 0;
						for (int columnIndex = 1; columnIndex <= colCount; columnIndex++) {
							try {
								// System.out.println("Insert query values
								// start:"+strBufPrepareInsertQuery.toString());
								String columnSpecificDataType = (String) tarTableDateTypeListAL.get(getColumnIndexInSen(
										rs.getMetaData().getColumnName(columnIndex), tarTableColNameListAL));
								// System.out.println("Data type column type:"+columnSpecificDataType);
								boolean isCoumnExtArr = isColumnNameExistsInArrayInSen(
										rs.getMetaData().getColumnName(columnIndex), exceptionColList);
								if (!isCoumnExtArr) {
									if (columnSpecificDataType.equalsIgnoreCase("DATE")) {
										if (rs.getMetaData().getColumnName(columnIndex)
												.equalsIgnoreCase("DATE_LAST_MODIFIED")
												|| rs.getMetaData().getColumnName(columnIndex)
														.equalsIgnoreCase("DATE_CREATION"))
											strBufPrepareInsertQuery.append(" ISNULL(sysdate,Format((?," + quote
													+ inputDateFormatWithTime + quote + "))");
										else
											strBufPrepareInsertQuery.append(" ISNULL(sysdate,Format((?," + quote
													+ inputDateFormat + quote + "))");
									} else
										strBufPrepareInsertQuery.append("?");
								}
								if (columnIndex != colCount && !isCoumnExtArr)
									strBufPrepareInsertQuery.append(",");
								else if (columnIndex == colCount) {
									if (!strBufPrepareInsertQuery.toString()
											.substring((strBufPrepareInsertQuery.toString().length() - 1),
													strBufPrepareInsertQuery.toString().length())
											.contains(","))
										strBufPrepareInsertQuery.append(",");
									for (int i = 0; i <= exceptionColList.length - 1; i++) {
										if (i == exceptionColList.length - 1) {
											strBufPrepareInsertQuery.append(quote + exceptionColValue[i] + quote);
											if (isDateLastModified)
												strBufPrepareInsertQuery
														.append(", Format(sysdate,'dd-MMM-yyyy HH:MI:SS')");
											if (isDateCreated)
												strBufPrepareInsertQuery
														.append(", Format(sysdate,'dd-MMM-yyyy HH:MI:SS')");
											strBufPrepareInsertQuery.append(")");
										} else
											strBufPrepareInsertQuery.append("'" + exceptionColValue[i] + "',");
									}
								}
							} catch (Exception e) {
								// e.printStackTrace();
								updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
								doFinishingSteps();
								return ERROR_OPERATION;
							}
						}
						// System.out.println("COMPLETE INSERT STATEMENT WITH NO OF ARGUMENTS :" +
						// strBufPrepareInsertQuery );

					}
					int rowCount = 0;
					int failCount = 0;
					if ("EXTDIRECT".equalsIgnoreCase(targetScriptType) && isValid(targetServerScripts)) {
						// System.out.println("EXTDIRECT Insert Start");
						rs.beforeFirst();
						Statement stmtExeIns = connectionMain.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
								ResultSet.CONCUR_READ_ONLY);
						int totalCount = 0;
						while (rs.next()) {
							String targetQueryForExe = targetQuery;
							totalCount++;
							for (int columnIndex = 1; columnIndex <= colCount; columnIndex++) {
								int indexOfMacVarTarAL = getColumnIndexCaseSen(
										rs.getMetaData().getColumnName(columnIndex), sqlMacVarTarAL);
								if (indexOfMacVarTarAL >= 0) {
									String replaceVal = String.valueOf(rs.getObject(columnIndex));
									try {
										boolean contains = false;
										if (replaceVal.contains("$")) {
											replaceVal = replaceVal.replaceAll("[$]", "|D|");
											contains = true;
										}
										if (isValid(replaceVal) && replaceVal != null
												&& !replaceVal.equalsIgnoreCase("null")) {
											targetQueryForExe = targetQueryForExe.replaceFirst(
													"(?i)#SQL_" + sqlMacVarTarAL.get(indexOfMacVarTarAL) + "#",
													quote + replaceVal + quote);
											if (contains)
												targetQueryForExe = targetQueryForExe.replaceAll("\\|D\\|", "\\$");
										} else
											targetQueryForExe = targetQueryForExe.replaceFirst(
													"(?i)#SQL_" + sqlMacVarTarAL.get(indexOfMacVarTarAL) + "#",
													quote + quote);
									} catch (Exception e) {
										// System.out.println("Exception in replace:"+e.getMessage());
										// System.out.println("(?i)#SQL_"+sqlMacVarTarAL.get(indexOfMacVarTarAL)+"#"+"Record
										// Count:"+totalCount);
										// System.out.println("replace
										// With:"+quote+String.valueOf(rs.getString(columnIndex))+quote);
										// System.out.println("replace With:"+quote+replaceVal+quote);
									}
								}
							}
							try {
								//// System.out.println("Record Count:"+DDCount+"TargetQuery for
								//// insertion:"+targetQueryForExe);
								stmtExeIns.executeUpdate(targetQueryForExe);
								rowCount++;
							} catch (Exception e) {
								failCount++;
								// e.printStackTrace();
								InsetAuditTrialData("Extraction Direct", "Error during executing query["
										+ targetQueryForExe + "] Record Count[" + totalCount + "]");
							}
						}
						InsetAuditTrialData("Extraction Direct Completed", "Success Count[" + rowCount + "]:Fail Count["
								+ failCount + "]:Total Count[" + totalCount + "]");
					} else {
						PreparedStatement preStatement = connectionMain
								.prepareStatement(strBufPrepareInsertQuery.toString());
						rs.beforeFirst();
						while (rs.next()) {
							int incColCount = 0; // included column count
							for (int columnIndex = 1; columnIndex <= colCount; columnIndex++) {
								boolean isCoumnExtArr = isColumnNameExistsInArrayInSen(
										rs.getMetaData().getColumnName(columnIndex), exceptionColList);

								if (!isCoumnExtArr) {
//										//System.out.println("index:"+columnIndex+":value:"+rs.getObject(columnIndex));
									incColCount++;
									preStatement.setObject(incColCount, rs.getObject(columnIndex));
								}
							}
							try {
//									//System.out.println("Column index is fine");
								preStatement.executeUpdate();
								rowCount++;
							} catch (Exception e) {
								failCount++;
								// e.printStackTrace();
							}
						}
					}
					// System.out.println("SUCCESS COUNT :" + rowCount);
					// System.out.println("FAIL COUNT :" + failCount);
					InsetAuditTrialData("Source Script Execution Successfully", "Direct upload Successfull. " + rowCount
							+ " records uploaded successfully, " + failCount + " records upload failed");
//						connectionMain.commit();
					doFinishingSteps();
					DateFormat dateFormat1 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
					Date date1 = new Date();
					// System.out.println("END OF OPERATION:"+dateFormat1.format(date1));
					// //2016/11/16 12:08:43
					return SUCCESS_OPERATION;
				} catch (SQLException e) {
					//// System.out.println("COUNTRY"+ country +""+ "LE_BOOK" + leBook);
					InsetAuditTrialData("Source Script Execution Failed", "Direct upload Failed [" + "SourceScriptName:"
							+ sourceScriptName + "] [" + "SourceScriptType:" + sourceScriptType + "]");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					//// System.out.println("COUNTRY"+ country +""+ "LE_BOOK" + leBook);
					// e.printStackTrace();
					doFinishingSteps();
					return ERROR_OPERATION;
				} catch (Exception e) {
					//// System.out.println("COUNTRY"+ country +""+ "LE_BOOK" + leBook);
					InsetAuditTrialData("Source Script Execution Failed", "Direct upload Failed [" + "SourceScriptName:"
							+ sourceScriptName + "] [" + "SourceScriptType:" + sourceScriptType + "]");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					//// System.out.println("COUNTRY"+ country +""+ "LE_BOOK" + leBook);
					// e.printStackTrace();
					doFinishingSteps();
					return ERROR_OPERATION;
				}
			} else if ("PLSQL".equalsIgnoreCase(scriptType)) {
				String sqlScriptExeReturn = callAdfPcoessProc();
				String[] array = sqlScriptExeReturn.split("@");
				String status = array[0];
				String ErrorMessage = array[1];
				if (!"0".equalsIgnoreCase(status)) {
					doFinishingSteps();
					return ERROR_OPERATION;
				}
				if ("-1".equalsIgnoreCase(status)) {
					InsetAuditTrialData("Source Script Execution Failed-PLQSL ",
							"Source Scipt execution failted for script type [" + scriptType + "]Error Msg["
									+ ErrorMessage + "]  ");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return ERROR_OPERATION;
				}
				doFinishingSteps();
				return SUCCESS_OPERATION;
			} else if ("UNIXSCRIPT".equalsIgnoreCase(scriptType)) {
				sourceScriptName = replaceMacroValues(sourceScriptName);
				retVal = InsetAuditTrialData("Source Script Starting Execution",
						"Source Script [" + sourceScriptName + "] Starting Execution");
				int retVal = execUnxComAndGetResult(serverUser, serverPassword, serverIp, serverPort, sourceScriptName,
						unixScriptDir);
				if (retVal == 0) {
					retVal = InsetAuditTrialData("Source Script Execution Successfully",
							"Source Script Execute Successfully");
					doFinishingSteps();
					return SUCCESS_OPERATION;
				} else {
					retVal = InsetAuditTrialData("Source Script Execution Failed",
							"Source Script Execute Failed [" + sourceScriptName + "]");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return ERROR_OPERATION;
				}
			} else if ("SQL".equalsIgnoreCase(scriptType)) {
				retVal = doRunSqlQuery(sourceScriptName);
				if (retVal != SUCCESS_OPERATION) {
					retVal = InsetAuditTrialData("Source Script Execution Failed",
							"Source Script Execute Failed Script Type[" + scriptType + "]script[" + sourceScriptName
									+ "] ");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return ERROR_OPERATION;
				} else {
					doFinishingSteps();
					return SUCCESS_OPERATION;
				}
			} else if ("CREATE".equalsIgnoreCase(scriptType)) {
				retVal = doCreateSqlQuery(sourceScriptName);
				if (retVal != SUCCESS_OPERATION) {
					retVal = InsetAuditTrialData("Source Script Execution Failed",
							"Source Script Execute Failed Script Type[" + scriptType + "]script[" + sourceScriptName
									+ "] ");
					updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
					doFinishingSteps();
					return ERROR_OPERATION;
				} else {
					doFinishingSteps();
					return SUCCESS_OPERATION;
				}
			}
		}
		/*
		 * else{ retVal = InsetAuditTrialData("Readiness Failed",
		 * "Readiness Check failed : ["+lastWorkingBusinessDate+"]");
		 * doFinishingSteps(); return READINESS_ERRONEOUS_EXIT; }
		 */
		doFinishingSteps();
		return SUCCESS_OPERATION;
	}

	private int execUnxComAndGetResult(String user, String password, String host, String ftpPort, String command,
			String scriptDir) {
		int returnVal = -1;
		int port = 22;
		if (isValid(serverPort)) {
			port = Integer.parseInt(serverPort);
		}

		try {
			JSch jsch = new JSch();
			Session session = jsch.getSession(user, host, port);
			session.setPassword(password);
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			InputStream in = channel.getInputStream();
			commander.println("cd " + scriptDir);
			StringBuilder cmd = new StringBuilder();
			cmd.append(command);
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
		} catch (Exception e) {
			// e.printStackTrace();
			return returnVal;
		}
		return returnVal;
	}

	private int doDBConnection() throws ClassNotFoundException {
		int retVal = 0;
		// System.out.println("Take DB connnectioon %%%%%%%%");
		if ("MACROVAR".equalsIgnoreCase(connectivityType)) {
			connectivityDetails = getDynamicHashVariableValue(connectivityDetails);
		}
		if ("MACROVAR".equalsIgnoreCase(databaseType)) {
			databaseConnectivityDetails = getDynamicHashVariableValue(databaseConnectivityDetails);
		}

		serverIp = getKeyValue(connectivityDetails, "SERVER_IP");
		serverHostName = getKeyValue(connectivityDetails, "SERVER_HOSTNAME");
		serverUser = getKeyValue(connectivityDetails, "SERVER_USER");
		serverPassword = getKeyValue(connectivityDetails, "SERVER_PWD");
		serverPort = getKeyValue(connectivityDetails, "SERVER_PORT");

		dbServiceName = getKeyValue(databaseConnectivityDetails, "SERVICE_NAME");
		dbOracleSid = getKeyValue(databaseConnectivityDetails, "SID");
		dbUserName = getKeyValue(databaseConnectivityDetails, "USER");
		dbPassWord = getKeyValue(databaseConnectivityDetails, "PWD");
		dbPassWord = passwordDecrypt(dbPassWord);
		dbPortNumber = getKeyValue(databaseConnectivityDetails, "DB_PORT");
		dbPostFix = getKeyValue(databaseConnectivityDetails, "SUFFIX");
		dbPreFix = getKeyValue(databaseConnectivityDetails, "PREFIX");
		dataBaseName = getKeyValue(databaseConnectivityDetails, "DB_NAME");
		dataBaseType = getKeyValue(databaseConnectivityDetails, "DATABASE_TYPE");
		dbInstance = getKeyValue(databaseConnectivityDetails, "DB_INSTANCE");
		dbIp = getKeyValue(databaseConnectivityDetails, "DB_IP");
		serverName = getKeyValue(databaseConnectivityDetails, "SERVER_NAME");
		dbSetParam1 = getKeyValue(databaseConnectivityDetails, "DB_SET_PARAM1");
		dbSetParam2 = getKeyValue(databaseConnectivityDetails, "DB_SET_PARAM2");
		dbSetParam3 = getKeyValue(databaseConnectivityDetails, "DB_SET_PARAM3");
		version = getKeyValue(databaseConnectivityDetails, "JAR_VERSION");

		timeZone = getKeyValue(databaseConnectivityDetails, "TIME_ZONE");

		String dbUrl = getKeyValue(databaseConnectivityDetails, "DB_URL");
		// System.out.println("DB URL --> ["+ dbUrl+"]");

		String hostName = dbServiceName;
		if (!isValid(hostName)) {
			hostName = dbOracleSid;
		}
		if (!isValid(serverIp)) {
			dbIP = serverIp;
		}
		if (isValid(dbIp))
			dbIP = dbIp;
		else
			dbIP = serverIp;

		retVal = InsetAuditTrialData("Connecting to source database",
				"Connecting to source [" + dataBaseType + "] database");
		getExtractionTimeout();

		if (isValid(dbUrl)) {

			jdbcUrl = dbUrl;
		} else {
			if ("ORACLE".equalsIgnoreCase(dataBaseType)) {
				jdbcUrl = "jdbc:oracle:thin:@" + dbIP + ":" + dbPortNumber + ":" + hostName;
			} else if ("MSSQL".equalsIgnoreCase(dataBaseType)) {
				if (isValid(dbInstance) && isValid(hostName)) {
					jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";instanceName=" + dbInstance
							+ ";databaseName=" + hostName;
				} else if (isValid(dbInstance) && !isValid(hostName)) {
					// jdbcUrl =
					// "jdbc:sqlserver://"+dbIP+":"+dbPortNumber+";instanceName="+dbInstance+";integratedSecurity=true;encrypt=true;trustServerCertificate=true";
					jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";instanceName=" + dbInstance;
				} else if (!isValid(dbInstance) && isValid(hostName)) {
					jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";databaseName=" + hostName;
				} else {
					jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";databaseName=" + hostName;
				}
			} else if ("MYSQL".equalsIgnoreCase(dataBaseType)) {
				if (isValid(dbInstance) && isValid(dataBaseName) && isValid(timeZone)) {
					jdbcUrl = "jdbc:mysql://" + dbIp + ":" + dbPortNumber + "//instanceName=" + dbInstance
							+ "//databaseName=" + dataBaseName + "?useTimezone=true&serverTimezone=" + timeZone;
				} else if (isValid(dbInstance) && !isValid(dataBaseName) && isValid(timeZone)) {
					jdbcUrl = "jdbc:mysql://" + dbIp + ":" + dbPortNumber + "//instanceName=" + dbInstance
							+ "?useTimezone=true&serverTimezone=" + timeZone;
				} else if (!isValid(dbInstance) && isValid(dataBaseName) && isValid(timeZone)) {
					jdbcUrl = "jdbc:mysql://" + dbIp + ":" + dbPortNumber + "/" + dataBaseName
							+ "?useTimezone=true&serverTimezone=" + timeZone;
				} else if (isValid(timeZone)) {
					jdbcUrl = "jdbc:mysql://" + dbIp + ":" + dbPortNumber + "?useTimezone=true&serverTimezone="
							+ timeZone;
				} else {
					jdbcUrl = "jdbc:mysql://" + dbIp + ":" + dbPortNumber;
				}
			} else if ("NUODB".equalsIgnoreCase(dataBaseName)) {
				jdbcUrl = "jdbc:com.nuodb://" + dbIP + ":" + dbPortNumber + ";databaseName=" + hostName;
				retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "NUODB", version);
			} else if ("POSTGRESQL".equalsIgnoreCase(dataBaseType)) {
				jdbcUrl = "jdbc:postgresql://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName;
				retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "POSTGRESQL", version);
			} else if ("SYBASE".equalsIgnoreCase(dataBaseType)) {
				/* jdbc:sybase:Tds:194.170.154.136:7834?ServiceName=PROD_RCB */
//				jdbcUrl="jdbc:jtds:sybase://"+dbIP+":"+dbPortNumber+"/"+dataBaseName;
				jdbcUrl = "jdbc:sybase:Tds:" + dbIP + ":" + dbPortNumber + "?ServiceName=" + hostName;
			} else if ("INFORMIX".equalsIgnoreCase(dataBaseType)) {
				jdbcUrl = "jdbc:informix-sqli://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName + ":informixserver="
						+ serverName;
			} else if ("DB2".equalsIgnoreCase(dataBaseType)) {
				jdbcUrl = "jdbc:db2://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName;
			}
		}
		if ("ORACLE".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "ORACLE", version);
		} else if ("MSSQL".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "MSSQL", version);
		} else if ("MYSQL".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "MYSQL", version);
		} else if ("POSTGRESQL".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "POSTGRESQL", version);
		} else if ("SYBASE".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "SYBASE", version);
		} else if ("INFORMIX".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "INFORMIX", version);
		} else if ("DB2".equalsIgnoreCase(dataBaseType)) {
			retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "DB2", version);
		}
		if (retVal == SUCCESS_OPERATION) {
			retVal = InsetAuditTrialData("Successfully Connected to source database",
					"Successfully Connected to source [" + dataBaseType + "] database");
			retVal = updateStausOfEachProcess("ACCESS_PERMISSION", "Y");
		} else {
			retVal = InsetAuditTrialData("Failed while connecting to source Data Base",
					"Data Base Connection Failure URL : [" + jdbcUrl + "] User Name : [" + dbUserName
							+ "] Password : [****]");
			return ERROR_OPERATION;
		}
		return SUCCESS_OPERATION;
	}

	private int getDbConnection(String jdbcUrl, String username, String password, String type, String version)
			throws ClassNotFoundException {
		try {
			if ("ORACLE".equalsIgnoreCase(type)) {
				URL ojdbcJar;
				// System.out.println("***ClassPath:"+classPath);
				if ("1".equalsIgnoreCase(version)) {
					ojdbcJar = new URL("file:" + classPath + "ojdbc7.jar");
				} else {
					ojdbcJar = new URL("file:" + classPath + "ojdbc14.jar");
				}
				// System.out.println("####### --> "+ojdbcJar);
				String classname = "oracle.jdbc.driver.OracleDriver";
				URLClassLoader ucl = new URLClassLoader(new URL[] { ojdbcJar });
				Driver d = (Driver) Class.forName(classname, true, ucl).newInstance();
				DriverManager.registerDriver(new DriverShim(d));
			} else if ("MSSQL".equalsIgnoreCase(type))
				Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			else if ("MYSQL".equalsIgnoreCase(type))
				Class.forName("com.mysql.jdbc.Driver");
			else if ("POSTGRESQL".equalsIgnoreCase(type))
				Class.forName("org.postgresql.Driver");
			else if ("SYBASE".equalsIgnoreCase(type))
				Class.forName("com.sybase.jdbc4.jdbc.SybDriver");
			else if ("INFORMIX".equalsIgnoreCase(type))
				Class.forName("com.informix.jdbc.IfxDriver");
			else if ("DB2".equalsIgnoreCase(type))
				Class.forName("com.ibm.db2.jcc.DB2Driver");
			else if ("NUODB".equalsIgnoreCase(type))
				Class.forName("com.nuodb.jdbc.Driver");
			connection = DriverManager.getConnection(jdbcUrl, username, password);
			return SUCCESS_OPERATION;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"1 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (SQLException e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"2 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (MalformedURLException e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"3 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (InstantiationException e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"4 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (IllegalAccessException e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"5 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (Exception e) {
			e.printStackTrace();
			InsetAuditTrialData("Error while connecting to the database",
					"6 - Errorconnecting to the database - " + e.getMessage());
			return ERROR_OPERATION;
		}
	}

	private String getDynamicHashVariableValue(String variableName) {
		String strSysdate = "";
		try {
			Statement stmt = connectionMain.createStatement();
			rs = stmt.executeQuery("SELECT VARIABLE_SCRIPT FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"
					+ variableName + "' AND VARIABLE_TYPE = 2");

			if (rs.next()) {
				strSysdate = rs.getString("VARIABLE_SCRIPT");
			}
			stmt.close();
			return strSysdate;
		} catch (Exception e) {
			// e.printStackTrace();
			return strSysdate;
		}
	}

	public int connnectToDatabase(String jdbcUrl, String username, String password) throws ClassNotFoundException {
		try {
			if (connectionMain == null || connectionMain.isClosed()) {
				connectionMain = DriverManager.getConnection(jdbcUrl, username, password);
				connectionMain.setAutoCommit(true);
			}
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			e.printStackTrace();
			return ERROR_OPERATION;
		} catch (Exception e) {
			e.printStackTrace();
			return ERROR_OPERATION;
		}
	}

	private int connnectToDatabaseReconnect(String jdbcUrl, String username, String password)
			throws ClassNotFoundException {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			connectionMain = DriverManager.getConnection("" + jdbcUrl + "", "" + username + "", "" + password + "");
			connectionMain.setAutoCommit(true);
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			// e.printStackTrace();
			//// System.out.println("Error connecting to the database !!!!!!-"
			// +e.getMessage());
			return ERROR_OPERATION;
		}
	}

	private String getKeyValue(String source, String key) {
		String returnValue = "";
		try {
//			logger.info("key : "+key+" source : "+source);
//			Matcher regexMatcher = Pattern.compile(key+"(.*?\\$@!)(.*?)#\\}").matcher(source);
			Matcher regexMatcher = Pattern.compile("\\{" + key + ":#(.*?)\\$@!(.*?)\\#}").matcher(source); // Changed to
																											// overcome
																											// partially
																											// similar
																											// pattern
																											// in script
																											// - DD
			String findValue = regexMatcher.find() ? regexMatcher.group(2) : "";
//			logger.info("key : "+key+" findValue : "+findValue);
			returnValue = isValid(findValue) ? findValue : "";
			return passwordDecrypt(returnValue);
		} catch (Exception e) {
			return returnValue;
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
		//// System.out.println("&&&&&&&&START for Query&&&&&&&&&&&");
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
				+ "' AND T1.LE_BOOK = '" + leBookObj + "'" + "  AND T1.BUSINESS_DATE = format(convert(datetime,'"
				+ businessDateObj + "'),'dd-MMM-yyyy') " + " AND T1.TEMPLATE_NAME = '" + templateNameObj + "' AND "
				+ " T1.ADF_NUMBER = T3.ADF_NUMBER AND T1.COUNTRY = T4.COUNTRY COLLATE SQL_Latin1_General_CP1_CI_AS "
				+ " AND T1.LE_BOOK = T4.LE_BOOK COLLATE SQL_Latin1_General_CP1_CI_AS "
				+ " ORDER BY T1.BUSINESS_DATE, T1.COUNTRY, T1.LE_BOOK, T1.PROCESS_SEQUENCE ";
		try {
			//// System.out.println("&&&&&&&& Query &&&&&&&&&&&"+query);
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			int count = 0;
			while (rs.next()) {
				// System.out.println("Record Exists in ADF_PROCESS_CONTROL");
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
				if (rs.getString("FILE_PATTERN") != null)
					filePattern = rs.getString("FILE_PATTERN");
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
				if (rs.getString("ACQUISITION_STATUS") != null)
					acquisitionStatus = rs.getString("ACQUISITION_STATUS");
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

				if (rs.getString("RTT_BUSINESS_DATE") != null) {
					rttBusinessDate = rs.getString("RTT_BUSINESS_DATE");
				}
				if (rs.getString("RTT_FEED_DATE") != null) {
					rttFeedDate = rs.getString("RTT_FEED_DATE");
				}

				count = 1;
			}
			stmt.close();
			rs.close();
			if (count == 0) {
				InsetAuditTrialData("Process Control-No Record",
						"No Record found to begin the Process for Country[" + countryObj + "]LE Book[" + leBookObj
								+ "]Business Date[" + businessDateObj + "]Template Name[" + templateNameObj + "] ");
				return ERROR_OPERATION;
			}
			return SUCCESS_OPERATION;
		} catch (Exception ex) {
			ex.printStackTrace();
			InsetAuditTrialData("Process Control Fetch",
					"Data Fetch Error on Process Control at the begining to process!!  ");
			return ERROR_OPERATION;
		}
	}

	private List<String> getDynamicHashVariable(String variableName) {
		String strQuery = new String(
				"SELECT VARIABLE_SCRIPT, SCRIPT_TYPE FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"
						+ variableName + "' ");
		List<String> commonVbs = new ArrayList<String>();
		try {
			connnectToDatabase(jdbcUrlMain, username, password);
			Statement stmt = connectionMain.createStatement();
			//// System.out.println(" DynamicHashVariable : "+strQuery);
			ResultSet rs = stmt.executeQuery(strQuery);
			while (rs.next()) {
				commonVbs.add(rs.getString("VARIABLE_SCRIPT"));
				commonVbs.add(rs.getString("SCRIPT_TYPE"));
			}
			rs.close();
			stmt.close();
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

			connnectToDatabase(jdbcUrlMain, username, password);
			procedure = replaceMacroValues(acquisitionReadinessScripts);
			int outPrams = 2;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			InsetAuditTrialData("Readiness Process : Checking Readiness",
					"Readiness Procedure : Checking Readiness [" + procedure + "]  ");
			//// System.out.println("ReadinessProc Procedure : "+procedure);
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
			//// System.out.println("Readiness Script Return : "+status);
			if (!"0".equalsIgnoreCase(status)) {
				InsetAuditTrialData("Readiness Process : Readiness Failed", "Readiness Process : Execute "
						+ sourceScriptType + " Failed : [" + procedure + "]  Error : " + errorMsg.trim());
			} else {
				updateStausOfEachProcess("ACQUISITION_READINESS_FLAG", "Y");
				InsetAuditTrialData("Readiness Process : Execute   " + sourceScriptType + " Successfully ",
						"Execute " + sourceScriptType + " Successfully : [" + procedure + "]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			InsetAuditTrialData("Execute Procedure Failed ", ex.getMessage().trim());
			return "-1" + "@" + ex.getMessage();
		}
		return status + "@" + errorMsg;
	}

	private String callReadinessProcFunction(String acquisitionReadinessScripts) {
		CallableStatement cs = null;
		String procedure = "";
		String status = "0";
		String errorMsg = "";
		try {

			connnectToDatabase(jdbcUrlMain, username, password);
			procedure = replaceMacroValues(acquisitionReadinessScripts);
			int outPrams = 1;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
//			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			InsetAuditTrialData("Readiness Process : Checking Readiness",
					"Readiness Function : Checking Readiness [" + procedure + "]  ");
			//// System.out.println("ReadinessProc Procedure : "+procedure);
			cs = connectionMain.prepareCall("{?=call " + procedure + "}");
			for (int idx = 1; idx <= outPrams; idx++) {
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			ResultSet rs = cs.executeQuery();
			for (int idx = 1; idx <= outPrams; idx++) {
				if (idx == 1)
					status = cs.getString(1);
			}
			rs.close();
			//// System.out.println("Readiness Script Return : "+status);
			if (!"0".equalsIgnoreCase(status)) {
				InsetAuditTrialData("Readiness Process : Readiness Failed", "Readiness Process : Execute "
						+ sourceScriptType + " Failed : [" + procedure + "]  Error : " + errorMsg.trim());
			} else {
				updateStausOfEachProcess("ACQUISITION_READINESS_FLAG", "Y");
				InsetAuditTrialData("Readiness Process : Execute   " + sourceScriptType + " Successfully ",
						"Execute " + sourceScriptType + " Successfully : [" + procedure + "]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			InsetAuditTrialData("Execute Procedure Failed ", ex.getMessage().trim());
			return "-1" + "@" + ex.getMessage();
		}
		return status + "@" + errorMsg;
	}

	private String callReadinessProcBlock(String acquisitionReadinessScripts) {
		CallableStatement cs = null;
		String procedure = "";
		String status = "0";
		String errorMsg = "";
		try {

			connnectToDatabase(jdbcUrlMain, username, password);
			procedure = replaceMacroValues(acquisitionReadinessScripts);
			int outPrams = 1;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			InsetAuditTrialData("Readiness Process : Execute " + sourceScriptType + " is done ",
					"Readiness Procedure Block : [" + procedure + "]  ");
			cs = connectionMain.prepareCall("begin " + procedure + "; end;");
			for (int idx = 1; idx <= outPrams; idx++) {
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			ResultSet rs = cs.executeQuery();
			for (int idx = 1; idx <= outPrams; idx++) {
				if (idx == 1)
					status = cs.getString(1);
			}
			rs.close();
			//// System.out.println("Readiness Script Return : "+status);
			if ("-1".equalsIgnoreCase(status)) {
				InsetAuditTrialData("Readiness Failed", "Readiness Process : Execute Execute " + sourceScriptType
						+ " Failed : [" + procedure + "]  Error : " + errorMsg.trim());
			} else {
				updateStausOfEachProcess("ACQUISITION_READINESS_FLAG", "Y");
				InsetAuditTrialData("Readiness Process : Execute   " + sourceScriptType + " Successfully ",
						"Execute " + sourceScriptType + " Successfully : [" + procedure + "]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			InsetAuditTrialData("Execute Procedure Failed ", ex.getMessage().trim());
			return "-1" + "@" + ex.getMessage();
		}
		return status + "@" + errorMsg;
	}

	private String callAdfPcoessProc() {
		CallableStatement cs = null;
		String status = "0";
		String errorMsg = "";
		String procedure = "";
		try {
			connnectToDatabase(jdbcUrlMain, username, password);
			procedure = replaceMacroValues(sourceServerScripts);
//			int outPrams = StringUtils.countMatches(procedure, "OUTPUT_");
			int outPrams = 2;
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			//// System.out.println("procedure : "+procedure);
			cs = connectionMain.prepareCall("{call " + procedure + "}");
			for (int idx = 1; idx <= outPrams; idx++) {
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			retVal = InsetAuditTrialData("Source Script Starting Execution",
					"Source Script [" + procedure + "] Starting Execution");
			// ResultSet rs = cs.executeQuery();
			cs.execute();
			status = cs.getString(1);
			errorMsg = cs.getString(2);
			cs.close();
			// rs.close();
			if ("-1".equalsIgnoreCase(status)) {
				InsetAuditTrialData("Source Script Execution Failed", "Execute " + sourceScriptType + " Failed : ["
						+ procedure + "] Status :[" + status + "] Error : " + errorMsg.trim());
				status = "-1";
				return status + "@" + errorMsg;
			} else {
				InsetAuditTrialData("Execute " + sourceScriptType + " Successfully ", "Execute " + sourceScriptType
						+ " Successfully : [" + procedure + "] Status : [" + status + "] Message : [" + errorMsg + "]");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			errorMsg = ex.getMessage().trim();
			InsetAuditTrialData("Source Script Execution Failed - Exception", "Execute " + sourceScriptType
					+ " Failed : [" + procedure + "]  Status :[" + status + "] Error : " + ex.getMessage().trim());
			status = "-1" + "@" + errorMsg;
		}
		return status + "@" + errorMsg;
	}

	private int InsetAuditTrialData(String description, String detailDesc) {
		int maxSeq = getMaxSequence();
		int intValue = 0;
		try {
			intValue = insetAuditTrailAdfProcessData(maxSeq + 1, description, detailDesc);
		} catch (Exception ex) {
			return ERROR_OPERATION;
		}
		return intValue;
	}

	private int insetAuditTrailAdfProcessData(int auditTrailSequenceId, String description, String detailDesc) {
		detailDesc = detailDesc.replaceAll("'", "''");
		int retVal = 0;
		String businessDateTmp = "";
		String feedDateTmp = "";
		if (!isValid(feedDate)) {
			feedDate = businessDateIn;
		}
		if ("RTT".equalsIgnoreCase(acquisitionProcessType)) {
			businessDateTmp = rttBusinessDate;
			feedDateTmp = rttFeedDate;
		} else {
			businessDateTmp = businessDateIn;
			feedDateTmp = feedDate;
		}
		String query = "Insert Into ADF_AUDIT_TRAIL (COUNTRY, LE_BOOK, BUSINESS_DATE, FEED_DATE, TEMPLATE_NAME, AUDIT_TRAIL_SEQUENCE_ID, "
				+ " DATETIME_STAMP, AUDIT_DESCRIPTION, AUDIT_DESCRIPTION_DETAIL, TYPE_OF_ALERT_AT, TYPE_OF_ALERT, "
				+ " ALERT_TYPE_NT, ALERT_TYPE, ACTION_STATUS_NT, ACTION_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"
				+ " Values ('" + countryIn + "', '" + leBookIn + "', format(convert(datetime,'" + businessDateTmp
				+ "'),'dd-MMM-yyyy'), " + " Convert(varchar, Convert(Datetime, '" + feedDateTmp + "'), 120), '"
				+ templateNameIn + "', '" + auditTrailSequenceId + "', GetDate(), " + "'" + description + "', '"
				+ detailDesc + "', 1075, 'NA', " + "1007, 9999, 1008, 9999, GetDate(), GetDate() ) ";
		try {
			Statement stmt = connectionMain.createStatement();
			retVal = stmt.executeUpdate(query);
			// connectionMain.commit();
			stmt.close();
		} catch (SQLException e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		}
		return retVal;
	}

	private int getMaxSequence() {
		int count = 1000;
		int retVal = 0;
		if (!isValid(feedDate)) {
			feedDate = businessDateIn;
		}
		String strQuery = new String("SELECT ISNULL(MAX(AUDIT_TRAIL_SEQUENCE_ID), 1000) MAX_COUNT "
				+ "FROM ADF_AUDIT_TRAIL WHERE COUNTRY = '" + countryIn + "' AND LE_BOOK = '" + leBookIn + "' "
				+ "AND BUSINESS_DATE = format(convert(datetime,'" + businessDateIn + "'),'dd-MMM-yyyy')"
				+ "AND FEED_DATE = format(convert(datetime,'" + feedDate + "'),'dd-MMM-yyyy') AND TEMPLATE_NAME = '"
				+ templateNameIn + "' ");
		try {
			connnectToDatabase(jdbcUrlMain, username, password);
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt.executeQuery(strQuery);
			if (rs.next()) {
				count = rs.getInt("MAX_COUNT");
			}
			rs.close();
			stmt.close();
			return count;
		} catch (SQLException e) {
			// System.out.println("***Error in getMaxSequence***"+e.getErrorCode()+":
			// Msg:"+e.getMessage());
			if (e.getMessage().contains("Connection timed out") || e.getMessage().contains("Connection is closed")
					|| e.getMessage().contains("Closed Connection") || e.getErrorCode() == 17002) {
				try {
					// System.out.println("Attempting to Reconnect"+String.format("%s URL, %s User
					// Name, %s Password", jdbcUrlMain, username, password));
					connnectToDatabaseReconnect(jdbcUrlMain, username, password);
					// System.out.println("Reconnect Attempt success");
					count = getMaxSequence();
				} catch (Exception exc) {
					// System.out.println("Reconnect Attempt Failed");
					exc.printStackTrace();
				}
			}
			return count;
		} catch (Exception ex) {
			ex.printStackTrace();
			return count;
		}
	}

	private int updateStausOfEachProcess(String columnName, String value) {
		int result = ERROR_OPERATION;
		String query = "UPDATE ADF_PROCESS_CONTROL set " + columnName + " = '" + value + "' WHERE COUNTRY = '"
				+ countryIn + "' AND LE_BOOK = '" + leBookIn + "' " + "AND BUSINESS_DATE = format(convert(datetime,'"
				+ businessDateIn + "'),'dd-MMM-yyyy')  AND TEMPLATE_NAME = '" + templateNameIn + "' ";
		try {
			Statement stmt = connectionMain.createStatement();
			if ("N".equalsIgnoreCase(value)) {
				query = "UPDATE ADF_PROCESS_CONTROL set " + columnName + " = '" + value + "', NEXT_PROCESS_TIME = "
						+ "(SELECT NEXT_PROCESS_TIME+((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE =  'ADF_IDLE_TIME') /60)/1440 "
						+ "FROM ADF_PROCESS_CONTROL WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook + "' "
						+ "AND BUSINESS_DATE = format(convert(datetime,'" + businessDate
						+ "'),'dd-MM-yyyy') AND TEMPLATE_NAME = '" + templateName + "')  " + "WHERE COUNTRY = '"
						+ country + "' AND LE_BOOK = '" + leBook + "' AND BUSINESS_DATE =  format(convert(datetime,'"
						+ businessDate + "'),'dd-MMM-yyyy') " + "AND TEMPLATE_NAME = '" + templateName + "' ";
				retVal = stmt.executeUpdate(query);
			} else {
				retVal = stmt.executeUpdate(query);
			}
			stmt.close();
//			connectionMain.commit();
		} catch (SQLException e) {
			// System.out.println("***Error in
			// updateStausOfEachProcess***"+e.getErrorCode()+": Msg:"+e.getMessage());
			if (e.getMessage().contains("Connection timed out") || e.getMessage().contains("Connection is closed")
					|| e.getMessage().contains("Closed Connection") || e.getErrorCode() == 17002) {
				try {
					// System.out.println("Attempting to Reconnect"+String.format("%s URL, %s User
					// Name, %s Password", jdbcUrlMain, username, password));
					connnectToDatabaseReconnect(jdbcUrlMain, username, password);
					// System.out.println("Reconnect Attempt success");
					result = updateStausOfEachProcess(columnName, value);
				} catch (Exception exc) {
					exc.printStackTrace();
				}
			}
			return result;
		} catch (Exception e) {
			// e.printStackTrace();
			return ERROR_OPERATION;
		}
		return SUCCESS_OPERATION;
	}

	/*
	 * private int updateAcqVesionStatus( String columnName, String columnValue){
	 * String query = "UPDATE ACQ_VERSION_NO set "+columnName+" = Format('"
	 * +columnValue+"', 'dd-MMM-yyyy HH24:MI:SS')  WHERE COUNTRY = '"
	 * +country+"' AND LE_BOOK = '"+leBook+"' AND " + "BUSINESS_DATE = Format('"
	 * +businessDate+"', 'dd-MMM-yyyy') AND FEED_DATE = Format('"
	 * +feedDate+"', 'dd-MMM-yyyy') " +
	 * "AND TEMPLATE_NAME = '"+templateName+"' AND VERSION_NO = '"+versionNo+"'  ";
	 * try { retVal = stmt.executeUpdate(query); } catch (SQLException e) {
	 * //e.printStackTrace(); } return retVal; }
	 */
	private int updateExtractionErrorCount() {
		String query = "UPDATE ADF_PROCESS_CONTROL SET  EXT_ITERATION_COUNT = (SELECT ISNULL(MAX(EXT_ITERATION_COUNT), 0)+1 FROM ADF_PROCESS_CONTROL "
				+ "WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook + "' AND TEMPLATE_NAME = '"
				+ templateName + "' AND BUSINESS_DATE = format(convert(datetime,'" + businessDate
				+ "'),'dd-MM-yyyy'))  " + "WHERE COUNTRY = '" + country + "' AND LE_BOOK = '" + leBook
				+ "' AND TEMPLATE_NAME = '" + templateName + "' AND BUSINESS_DATE = format(convert(datetime,'"
				+ businessDate + "'),'dd-MM-yyyy')";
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
		String query = "Select format(convert(datetime,BUSINESS_DATE),'dd-MMM-yyyy') from Vision_Business_Day  WHERE COUNTRY ||'-'|| LE_BOOK= '"
				+ countryLeBook + "'";
		String feedDate = "";
		try {
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			if (rs.next()) {
				feedDate = rs.getString("BUSINESS_DATE");
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			InsetAuditTrialData("Get Vision Business date",
					"Exception on getting Vision Business Date for [" + countryLeBook + "]:  " + e.getMessage());
			// e.printStackTrace();
		}
		return feedDate;
	}

	private String getAdfProcessReadiness(String readinessQuery) {
		String currentExeQuery = "";
		String readinessValue = "-1";
		int retVal;
		try {
			if (connection == null && connection.isClosed()) {
				retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, dataBaseType, version);
				if (retVal != SUCCESS_OPERATION) {
					return "2";
				}
			}
			InsetAuditTrialData("Readiness Process : Checking Readiness",
					"Readiness SQL : Checking Readiness [" + readinessQuery + "]  ");
//			PreparedStatement preStatement = connection.prepareStatement(readinessQuery);
			Statement stmt = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			if (isValid(dbSetParam1)) {
				currentExeQuery = dbSetParam1;
				stmt.executeUpdate(currentExeQuery);
			}
			if (isValid(dbSetParam2)) {
				currentExeQuery = dbSetParam2;
				stmt.executeUpdate(currentExeQuery);
			}
			if (isValid(dbSetParam3)) {
				currentExeQuery = dbSetParam3;
				stmt.executeUpdate(currentExeQuery);
			}
			currentExeQuery = readinessQuery;
			ResultSet rs = stmt.executeQuery(currentExeQuery);
			while (rs.next()) {
				readinessValue = rs.getString(1);
			}
			if (!isValid(readinessValue) || "-1".equalsIgnoreCase(readinessValue)) {
				retVal = InsetAuditTrialData("Readiness Process : Readiness Failed",
						"Readiness Check failed : There is no data found");
				readinessValue = "2";
			}
			rs.close();
			stmt.close();

		} catch (ClassNotFoundException e) {
			// e.printStackTrace();
			retVal = InsetAuditTrialData("Readiness Process : Readiness Failed", "Readiness Script Execution failed :"
					+ e.getMessage() + "Executeing Query : [" + currentExeQuery + "]");
			readinessValue = "2";
		} catch (SQLException e) {
			// e.printStackTrace();
			retVal = InsetAuditTrialData("Readiness Process : Readiness Failed", "Readiness Script Execution failed :"
					+ e.getMessage() + "Executeing Query : [" + currentExeQuery + "]");
			readinessValue = "2";
		}
		return readinessValue;
	}

	private boolean isValid(String pInput) {
		return !((pInput == null) || (pInput.trim().length() == 0) || ("".equals(pInput)));
	}

	private String passwordDecrypt(String ciphertext) {
		try {

			byte[] secret = (SECRET.hashCode() + "").substring(0, 8).getBytes();
			Cipher des = Cipher.getInstance("DES");
			des.init(Cipher.DECRYPT_MODE, new SecretKeySpec(secret, "DES"));
			byte[] plaintext = des.doFinal(Base64.decode(ciphertext));
			return new String(plaintext);
		} catch (Exception e) {
			// e.printStackTrace();
		}
		return ciphertext;
	}

	private String replaceMacroValues(String procedureValue) {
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
		return procedureValue;
	}

	private int doRunSqlQuery(String sourceScriptName) {
		String currentExeQuery = "";
		FileWriter fwData = null;
		PrintWriter outData = null;
		FileWriter fwCtrl = null;
		PrintWriter outCtrl = null;
		FileWriter fwHeader = null;
		PrintWriter outHeader = null;

		String query = replaceMacroValues(sourceScriptName);
		String filePat = filePattern;
		filePat = replaceMacroValuesInFilePattern(filePattern);
		String file = "";
		if (filePat.indexOf(".") > 0)
			filePat = filePat.substring(0, filePat.indexOf("."));
		file = filePat;
		String dataFileName = file + ".dat";
		String headerFileName = file + ".hdr";
		String controlFileName = file + ".ctl";

		File fileData = null;
		File fileHeader = null;
		File fileCtrl = null;

		InsetAuditTrialData("Executing query ", "Executing query [" + query + "]");
		long startTime = 0;
		long difference = 0;
		try {
			if (connection == null && connection.isClosed()) {
				int retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, databaseType, version);
				if (retVal == ERROR_OPERATION) {
					return ERROR_OPERATION;
				}
			}
			PreparedStatement pstmt = connection.prepareStatement(query);
//			Statement stmt= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			pstmt.setQueryTimeout(connectionTestTimeout);
			if (isValid(dbSetParam1)) {
				currentExeQuery = dbSetParam1;
				pstmt = connection.prepareStatement(currentExeQuery);
				pstmt.executeUpdate();
			}
			if (isValid(dbSetParam2)) {
				currentExeQuery = dbSetParam2;
				pstmt = connection.prepareStatement(currentExeQuery);
				pstmt.executeUpdate();
			}
			if (isValid(dbSetParam3)) {
				currentExeQuery = dbSetParam3;
				pstmt = connection.prepareStatement(currentExeQuery);
				pstmt.executeUpdate();
			}
			startTime = System.nanoTime();
			currentExeQuery = query;
			pstmt = connection.prepareStatement(currentExeQuery);
			ResultSet result = pstmt.executeQuery();
			difference = TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - startTime);
			long hours = difference / 3600;
			long remainder = difference - hours * 3600;
			long mins = remainder / 60;
			long seconds = remainder - mins * 60;
			ResultSetMetaData metadata = result.getMetaData();
			int columnCount = metadata.getColumnCount();
			InsetAuditTrialData("Query Excution Success",
					"Query Execution Time :" + String.format("%d hour, %d mins, %d sec", hours, mins, seconds));
			InsetAuditTrialData("Writing Data into file", "Writing Data into file[" + dataFileName + "]");
			String filePath = ftpFileExistingDir; // "G:\\EXTRACTION_DATA";
			// String filePath = "E:\\VisionDev"; /*Deepak Change comment this line*/
			fileData = new File(filePath + dataFileName);
			// if file doesnt exists, then create it
			if (!fileData.exists()) {
				fileData.createNewFile();
			}
			fwData = new FileWriter(fileData.getAbsoluteFile());
			outData = new PrintWriter(fwData);

			int noOfRows = 0;
			while (result.next()) {
				StringBuilder rowStringBuilder = new StringBuilder();
				for (int colIndx = 1; colIndx <= columnCount; colIndx++) {
					String fetchData = result.getString(colIndx);
					fetchData = replaceNewLineChar(fetchData);
					if (columnCount != colIndx) {
						rowStringBuilder.append((!isValid(fetchData) ? "" : fetchData) + adfDelimiter);
					} else {
						rowStringBuilder.append((!isValid(fetchData) ? "" : fetchData));
					}
				}
				outData.println(rowStringBuilder.toString());
				noOfRows++;
				if (noOfRows % 5000 == 0) {
					outData.flush();
				}
			}
			outData.flush();
			outData.close();
			fwData.close();
			InsetAuditTrialData("Writing Data into file - Successful",
					"Writing Data into file[" + dataFileName + "]- Successful with RowCount [" + noOfRows + "]");
			updateStausOfEachProcess("RECORDS_FETCHED_COUNT", "" + noOfRows);
			// file Transfer from FPT to Unix server
			InsetAuditTrialData("Writing Headers into file", "Writing Headers into file[" + headerFileName + "]");
			fileHeader = new File(filePath + headerFileName);
			if (!fileHeader.exists()) {
				fileHeader.createNewFile();
			}
			fwHeader = new FileWriter(fileHeader.getAbsoluteFile());
			outHeader = new PrintWriter(fwHeader);
			for (int i = 1; i <= columnCount; i++) {
				if (columnCount != i) {
					outHeader.print(metadata.getColumnName(i) + adfDelimiter);
				} else {
					outHeader.print(metadata.getColumnName(i));
				}
			}
			outHeader.flush();
			outHeader.close();
			fwHeader.close();

			fileCtrl = new File(filePath + controlFileName);
			if (!fileCtrl.exists()) {
				fileCtrl.createNewFile();
			}
			fwCtrl = new FileWriter(fileCtrl.getAbsoluteFile());
			outCtrl = new PrintWriter(fwCtrl);
			outCtrl.print("Data Write - Success......");
			try {
				outCtrl.flush();
				outCtrl.close();
				fwCtrl.close();
				if (pstmt != null) {
					pstmt.close();
				}
				if (connection != null) {
					connection.close();
				}
			} catch (Exception e) {
				// System.out.println("Not to worry messages Start :"+e.getMessage());
				// e.printStackTrace();
				// System.out.println("Not to worry messages End");
			}
		} catch (ClassNotFoundException e) {
			if (fileData != null && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			// e.printStackTrace();
			InsetAuditTrialData("Error while executing query", "Error while executing query - " + e.getMessage());
			return ERROR_OPERATION;
		} catch (SQLException e) {
			if (fileData != null && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			// e.printStackTrace();
			if (e.getErrorCode() == 1013) {
				// Never change the below error log as it is being used as a condition for
				// backend reporting - DD & Faraz
				difference = TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - startTime);
				long hours = difference / 3600;
				long remainder = difference - hours * 3600;
				long mins = remainder / 60;
				long seconds = remainder - mins * 60;
				InsetAuditTrialData("Timed out while executing query",
						"Query Execution Time :" + String.format("%d hour, %d mins, %d sec", hours, mins, seconds)
								+ " - Timed out while executing query - Query : " + currentExeQuery + " Error : "
								+ e.getMessage());
			} else {
				InsetAuditTrialData("Error while executing query",
						"Error while executing query - Query : " + currentExeQuery + " Error : " + e.getMessage());
			}
			return ERROR_OPERATION;
		} catch (IOException e) {
			if (fileData != null && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			// e.printStackTrace();
			InsetAuditTrialData("Error while executing query", "Error while executing query - " + e.getMessage());
			return ERROR_OPERATION;
		} finally {
			if (outCtrl != null) {
				outCtrl.flush();
				outCtrl.close();
			}
			if (outData != null) {
				outData.flush();
				outData.close();
			}
			if (outHeader != null) {
				outHeader.flush();
				outHeader.close();
			}
		}
		return SUCCESS_OPERATION;
	}

	private String replaceNewLineChar(String str) {
		try {
			if (!str.isEmpty()) {
				return str.replaceAll("\r", "").replaceAll("\n", "").replaceAll("\t", "").replaceAll("$@!", "")
						.replaceAll("null", "").replaceAll("NULL", "").replaceAll(System.lineSeparator(), "");
			}
			return str;
		} catch (Exception e) {
			// Log this exception
			return str;
		}
	}

	private String replaceMacroValuesInFilePattern(String procedureValue) {
		if (procedureValue.contains("#COUNTRY#")) {
//			if(ValidationUtil.isValid(vObject.getLeBook()))
			procedureValue = procedureValue.replaceAll("#COUNTRY#", country);
		}
		/*
		 * if(procedureValue.contains("#ORACLE_SCHEMA#")){ procedureValue =
		 * procedureValue.replaceAll("#ORACLE_SCHEMA#", vObject.getDbSchema()); }
		 * if(procedureValue.indexOf("#DB_LINK#") > 0){ procedureValue =
		 * procedureValue.replaceAll("#DB_LINK#",vObject.getDbLinnk()); }
		 * if(procedureValue.contains("#SCHEMA#")){ procedureValue =
		 * procedureValue.replaceAll("#SCHEMA#", vObject.getDbSchema()); }
		 */
		if (procedureValue.indexOf("#LE_BOOK#") > 0) {
//			if(ValidationUtil.isValid(vObject.getLeBook()))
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

	private int getExportFilePath(String acquisitionProcessTypeStr) {
		try {
			Statement stmt = connectionMain.createStatement();
			// System.out.println("INFO :
			// acquisitionProcessTypeStr:"+acquisitionProcessTypeStr);
			ResultSet rs = stmt.executeQuery("select VALUE FROM VISION_VARIABLES WHERE VARIABLE = (case when 'ADF' = '"
					+ acquisitionProcessTypeStr + "' then 'ADF_FILE_UPLOAD_PATH' when 'RTT' = '"
					+ acquisitionProcessTypeStr + "' then 'REALTIME_ADF_FILE_UPLOAD_PATH' end )");
			while (rs.next())
				ftpFileExistingDir = rs.getString("VALUE");

			// ftpFileExistingDir = "C:\\xlupload\\";
			rs.close();
			stmt.close();
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			//// System.out.println("Error reading values for parameter
			//// [VISION_XLUPL_LOG_FILE_PATH] !!\n");
			//// System.out.println(e.getMessage());
			InsetAuditTrialData("Export File Path Error",
					"Error on getting the export File path for the process type[" + acquisitionProcessTypeStr + "]  ");
			return ERROR_OPERATION;
		}
	}

	private int getADFDelimiter() {
		try {
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE = 'ADF_DELIMITER'");
			while (rs.next())
				adfDelimiter = rs.getString("VALUE");
			rs.close();
			stmt.close();
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			//// System.out.println("Error reading values for parameter
			//// [VISION_XLUPL_LOG_FILE_PATH] !!\n");
			//// System.out.println(e.getMessage());
			InsetAuditTrialData("ADF Delimiter extract",
					"ADF Delimiter is not maintained in VISION_VARIABLES for variable [ADF_DELIMITER]  ");
			return ERROR_OPERATION;
		}
	}

	private void doFinishingSteps() {
		try {
			if (connectionPool != null)
				connectionPool.shutdown();
			if (connection != null && !connection.isClosed())
				connection.close();
			if (connectionMain != null && !connectionMain.isClosed())
				connectionMain.close();
		} catch (Exception e) {
			//// System.out.println("Error Closing Connection:" +e.getMessage());
		}
	}

	// Created by DD
	// Get timeout value for query execution
	private int getExtractionTimeout() {
		//// System.out.println("Timeout Call");
		try {
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt
					.executeQuery("SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE='ADF_EXTRACTION_TIMEOUT'");
			while (rs.next()) {
				connectionTestTimeout = Integer.valueOf(rs.getString("VALUE"));
				connectionTestTimeout = connectionTestTimeout * 60;
				//// System.out.println("connectionTestTimeout:"+connectionTestTimeout);
			}
			rs.close();
			stmt.close();
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			//// System.out.println("Error reading values for parameter
			//// [VISION_XLUPL_LOG_FILE_PATH] !!\n");
			//// System.out.println(e.getMessage());
			return ERROR_OPERATION;
		}
	}

	public int getServerCredentials(String enironmentVariable, String node, String columnName) {
		if (!isValid(enironmentVariable)) {
			enironmentVariable = "UAT";
		}
		if (!isValid(node)) {
			node = "U1";
		}
		String sql = "SELECT Top 1* ," + columnName + " FROM VISION_NODE_CREDENTIALS WHERE SERVER_ENVIRONMENT='"
				+ enironmentVariable + "' AND NODE_NAME='" + node + "' ";
		try {
			Statement stmt = connectionMain.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				appFtpHostName = rs.getString(columnName);
			}
			if (!isValid(appFtpHostName)) {
				InsetAuditTrialData("Error while executing query",
						"Execute query Failed : [" + sql + "]  Error : No Valid Credential Available");
				return ERROR_OPERATION;
			}
			rs.close();
			stmt.close();
			return SUCCESS_OPERATION;
		} catch (SQLException e) {
			InsetAuditTrialData("Error while executing query",
					"Execute query Failed : [" + sql + "]  Error : " + e.getMessage().trim());
			updateStausOfEachProcess("ACQUISITION_STATUS", "EXTERR");
			return ERROR_OPERATION;
		}
	}

	public boolean isColumnNameExistsInListInSen(String s, List<String> listColumnNames) {
		for (String string : listColumnNames) {
			if (string.equalsIgnoreCase(s)) {
				return true;
			}
		}
		return false;
	}

	public boolean isColumnNameExistsInArrayInSen(String s, String[] columnNames) {
		for (String string : columnNames) {
			if (string.equalsIgnoreCase(s)) {
				return true;
			}
		}
		return false;
	}

	public int getColumnIndexInSen(String s, List<String> listColumnNames) {
		for (int i = 0; i < listColumnNames.size(); i++) {
			if (listColumnNames.get(i).equalsIgnoreCase(s)) {
				return i;
			}
		}
		return -1;
	}

	public boolean isColumnNameExistsInListCaseSen(String s, List<String> listColumnNames) {
		for (String string : listColumnNames) {
			if (string.equalsIgnoreCase(s)) {
				return true;
			}
		}
		return false;
	}

	public boolean isColumnNameExistsInArrayCaseSen(String s, String[] columnNames) {
		for (String string : columnNames) {
			if (string.equalsIgnoreCase(s)) {
				return true;
			}
		}
		return false;
	}

	public int getColumnIndexCaseSen(String s, List<String> listColumnNames) {
		for (int i = 0; i < listColumnNames.size(); i++) {
			if (listColumnNames.get(i).equalsIgnoreCase(s)) {
				return i;
			}
		}
		return -1;
	}

	public synchronized ArrayList getMacVarValueFromProcessControl(ArrayList<String> colNameAL,
			ArrayList<Object> colValueAL) {
		for (int ctr = 1; ctr <= colNameAL.size(); ctr++) {
			String colDataType = "";
			String query = "SELECT DATA_TYPE FROM USER_TAB_COLUMNS WHERE TABLE_NAME = 'ADF_PROCESS_CONTROL' AND COLUMN_NAME = '"
					+ colNameAL.get(ctr - 1) + "'";
			try {
				Statement stmt = connectionMain.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				while (rs.next()) {
					if (rs.getObject("DATA_TYPE") != null) {
						colDataType = String.valueOf(rs.getString("DATA_TYPE"));
					}
				}
				rs.close();
				stmt.close();
			} catch (Exception ex) {
				ex.printStackTrace();
				InsetAuditTrialData("Failed during data migration",
						"E Upload Failed : Error getting Datatype From Process Ctrl: " + ex.getMessage());
			}
			if (colDataType.equalsIgnoreCase("DATE"))
				query = "SELECT format(convert(datetime," + colNameAL.get(ctr - 1)
						+ "),'dd-MMM-yyyy')  from ADF_PROCESS_CONTROL Where Country ='" + countryIn + "' AND LE_BOOK ='"
						+ leBookIn + "' AND BUSINESS_DATE ='" + businessDateIn + "' AND TEMPLATE_NAME ='"
						+ templateNameIn + "'";
			else
				query = "SELECT " + colNameAL.get(ctr - 1) + " from ADF_PROCESS_CONTROL Where Country ='" + countryIn
						+ "' AND LE_BOOK ='" + leBookIn + "' AND BUSINESS_DATE ='" + businessDateIn
						+ "' AND TEMPLATE_NAME ='" + templateNameIn + "'";
			try {
				Statement stmt = connectionMain.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				int i = 0;
				if (rs.next()) {
					Object Value = rs.getObject((i + 1));
					//// System.out.println("Value" +Value);
					colValueAL.add(Value);
					//// System.out.println("valueArrayList"+ colValueAL);
					i++;
				}
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				colValueAL.add("#" + colNameAL.get(ctr - 1) + "#");
			} catch (Exception e) {
				colValueAL.add("#" + colNameAL.get(ctr - 1) + "#");
			}
		}
		return colValueAL;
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

	private int doCreateSqlQuery(String sourceScriptName) {
		String currentExeQuery = "";
		String query = replaceMacroValues(sourceScriptName);
		PreparedStatement pstmt = null;
		try {
			if (connection == null && connection.isClosed()) {
				int retVal = getDbConnection(jdbcUrl, dbUserName, dbPassWord, databaseType, version);
				if (retVal == ERROR_OPERATION) {
					return ERROR_OPERATION;
				}
			}
			int retVal = 0;
			try {
				pstmt = connection.prepareStatement(query);
				pstmt.setQueryTimeout(connectionTestTimeout);
				retVal = pstmt.executeUpdate();
			} catch (Exception e) {
				InsetAuditTrialData("Create script Errored", "Create script Execution Errored:" + e.getMessage());
				return ERROR_OPERATION; // e.printStackTrace();
			}
			if (retVal == 1) {
				InsetAuditTrialData("Create script Success", "Create script Execution completed");
			} else {
				InsetAuditTrialData("Create script Not Success", "Create script not completed");
			}
			return SUCCESS_OPERATION;
		} catch (Exception e) {
			InsetAuditTrialData("Create script Errored", "Create script Execution Errored:" + e.getMessage());
			return ERROR_OPERATION;
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

}
