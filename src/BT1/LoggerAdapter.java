package BT1;

public class LoggerAdapter implements Logger {

	private OldLogger oldlogger;

	public LoggerAdapter(OldLogger oldLogger) {
		this.oldlogger = oldLogger;
	}

	@Override
	public void log(String message) {
		if (message.equalsIgnoreCase("INFOR")) {
			oldlogger.writeLog("INFOR", 1);
		}
		if (message.equalsIgnoreCase("WARNING")) {
			oldlogger.writeLog("WARNING", 2);
		}
		if (message.equalsIgnoreCase("ERROR")) {
			oldlogger.writeLog("ERROR", 3);
		}

	}

}
