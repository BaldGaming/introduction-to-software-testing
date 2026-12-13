package mock_example;

// fixed: removed "import javax.jws.WebService;". it isn't used (the WebService class below is the one
// LogAnalyzer sees) and javax.jws doesn't exist since java 11, so the project didn't even compile

public class Mock_Example {

	// extracted interface: LogAnalyzer talks to this instead of the concrete web service.
	// this is the seam, tests plug a mock in here so they can check what LogAnalyzer sent
	public interface IWebService {
		void LogError(String message);
	}

	public class LogAnalyzer
	{
		private IWebService service;

		// constructor injection: whoever creates the LogAnalyzer decides which web service it reports to
		public LogAnalyzer(IWebService service) {
			this.service = service;
		}

		public void Analyze(String fileName) throws Exception {
			// fixed: it was new File(fileName).length() < 8, that's the size of the file on the disk and
			// not the length of its name (so it also needed the disk). the message says "File name too short"
			if (fileName.length() < 8) {
				service.LogError("File name too short: "+fileName);
			}
		}
	}
	public class WebService implements IWebService {
		public void LogError(String message) {
			System.out.print(message);
		}
	}
}
