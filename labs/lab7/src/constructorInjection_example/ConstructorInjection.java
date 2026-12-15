package constructorInjection_example;
import java.io.File;

public class ConstructorInjection {

	// extracted interface: the only thing LogAnalyzer needs to know about the file system.
	// this is the seam, tests plug a stub in here instead of the real disk
	public interface IFileSystem {
		boolean exists(String fileName);
	}

	// the real implementation. it's the old new File(fileName).exists() that used to sit inside LogAnalyzer
	public class FileSystem implements IFileSystem {
		public boolean exists(String fileName) {
			return new File(fileName).exists();
		}
	}

	public class LogAnalyzer
	{
		private IFileSystem fileSystem;

		// constructor injection: whoever creates the LogAnalyzer decides which file system it uses
		public LogAnalyzer(IFileSystem fileSystem) {
			this.fileSystem = fileSystem;
		}

		public boolean IsValidLogFileName(String fileName) throws Exception {
			if (! fileSystem.exists(fileName)) {	// it was new File(fileName).exists()
			throw new Exception("No log file with that name exists");
			}
			if( !fileName.toLowerCase().endsWith(".docx")) {
				return false;
			}
			return true;
		}
	}
}
