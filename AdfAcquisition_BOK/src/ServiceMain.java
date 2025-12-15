import java.util.Date;

public class ServiceMain {

	public static void main(String[] args) {
		int INVALIDARGSPASS = 4;
		AdfExtraction adfExtraction = new AdfExtraction();
		AdfOtherProcess adfOtherProcess = new AdfOtherProcess();
		if (args.length < 4) {
			System.out.println("Status:" + INVALIDARGSPASS);
			// System.out.println("Sample arg UploadaData:\"KE\", \"01\", \"01-JAN-2020\",
			// \"STAFFID\"");
			// System.out.println("Sample arg Activity Process:\"KE\", \"01\",
			// \"01-JAN-2020\", \"STAFFID\", \"I\"");
			System.exit(INVALIDARGSPASS);
		}
		int returnValue = 100;
		if (!"E".equalsIgnoreCase(args[4])) {
			returnValue = adfOtherProcess.doAdfActivityProcess(args[0], args[1], args[2], args[3], args[4]);
		} else {
			returnValue = adfExtraction.doUploadData(args[0], args[1], args[2], args[3]);
		}
		System.out.println("Status:" + returnValue);
		System.exit(returnValue);
	}
}