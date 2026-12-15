package constructorInjection_example;

import java.io.File;
import java.nio.file.Files;

import constructorInjection_example.ConstructorInjection.LogAnalyzer;

public class MainConstructorInjection {

	public static void main(String[] args) throws Exception {
		ConstructorInjection cIE = new ConstructorInjection();

		// main is the only place that knows about the real file system now, so it's the one that injects it
		LogAnalyzer logA = cIE.new LogAnalyzer(cIE.new FileSystem());

		// fixed: the file was "k:\\test.doc". that drive doesn't exist (and .doc isn't .docx anyway)
		// so main() always crashed. now we create real temp files and run against them
		File dir = Files.createTempDirectory("lab7").toFile();
		File docx = new File(dir, "test.docx");
		File pdf = new File(dir, "test.pdf");
		dir.deleteOnExit(); // registered first so it's deleted last
		docx.createNewFile();
		docx.deleteOnExit();
		pdf.createNewFile();
		pdf.deleteOnExit();

		check(logA, docx); // exists + .docx -> true
		check(logA, pdf); // exists + .pdf -> false
		check(logA, new File(dir, "missing.docx")); // doesn't exist -> exception
	}

	private static void check(LogAnalyzer logA, File file) {
		try {
			System.out.println(file.getName() + " -> " + logA.IsValidLogFileName(file.getPath()));
		} catch (Exception e) {
			System.out.println(file.getName() + " -> " + e.getMessage());
		}
	}

}
