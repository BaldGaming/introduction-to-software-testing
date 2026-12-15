package propertyInjection_example;

import java.io.File;

public class PropertyInjection {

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
		// the real file system is the default, so nobody has to set the property unless they want a fake one
		private IFileSystem fileSystem = new FileSystem();

		// property injection: getter + setter for the dependency
		public IFileSystem getFileSystem() {
			return fileSystem;
		}

		public void setFileSystem(IFileSystem fileSystem) {
			this.fileSystem = fileSystem;
		}

		public boolean IsValidLogFileName(String fileName, String extName) throws Exception {
			if (! fileSystem.exists(fileName)) {	// it was new File(fileName).exists()
			throw new Exception("No log file with that name exists");
			}
			// fixed: extName was never used, the extension was hard coded to ".pdf".
			// so "test.docx" with extName "docx" returned false and "test.pdf" with extName "docx" returned true
			if( !fileName.toLowerCase().endsWith("." + extName.toLowerCase())) {
				return false;
			}
			return true;
		}
	}
}
