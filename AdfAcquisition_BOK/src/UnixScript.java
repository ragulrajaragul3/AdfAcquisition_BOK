
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

public class UnixScript {

	public static void main(String[] args) {
		UnixScript unixScripRun = new UnixScript();
		String user = "vision";
		String password = "vision123";
		String host = "10.16.1.101";
		String command = "JavaUnixTest";
		String scriptDir = "/home/vision/app/";
		int outPut = unixScripRun.execNixComAndGetRez(user, password, host, command, scriptDir);
		System.out.println("Filan return OutPut : " + outPut);
	}

	public int execNixComAndGetRez(String user, String password, String host, String command, String scriptDir) {
		int returnVal = -1;
		int port = 22;

		try {
			JSch jsch = new JSch();
			Session session = jsch.getSession(user, host, port);
			session.setPassword(password);
			session.setConfig("StrictHostKeyChecking", "no");
			System.out.println("Establishing Connection...");
			session.connect();
			System.out.println("Connection established.");
			Channel channel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			InputStream in = channel.getInputStream();
			commander.println("cd " + scriptDir);
			StringBuilder cmd = new StringBuilder();
			cmd.append(command);
			System.out.println("cmd : " + cmd);
			commander.println(cmd);
			commander.println("exit");
			commander.close();
			byte[] tmp = new byte[1024];
			while (true) {
				while (in.available() > 0) {
					int i = in.read(tmp, 0, 1024);
					if (i < 0)
						break;
					// System.out.print("Reading : "+new String(tmp, 0, i));
					// rez = new String(tmp, 0, i);
				}
				if (channel.isClosed()) {
					returnVal = channel.getExitStatus();
					// System.out.println("Exit-status : "+channel.getExitStatus());
					break;
				}
				try {
					Thread.sleep(1000);
				} catch (Exception e) {
					// rez = e.toString();
					return returnVal;
				}
			}
			// System.out.println("Final Out put : "+channel.getExitStatus());
			channel.disconnect();
			session.disconnect();
		}

		catch (Exception e) {
			e.printStackTrace();
			// rez = e.toString();
			return returnVal;
		}
		return returnVal;
	}
}
