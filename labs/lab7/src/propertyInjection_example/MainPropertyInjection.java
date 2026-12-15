package propertyInjection_example;

import java.io.File;
import java.nio.file.Files;

import propertyInjection_example.PropertyInjection.LogAnalyzer;

public class MainPropertyInjection {

	public static void main(String[] args) throws Exception {
		PropertyInjection pI = new PropertyInjection();

		// nothing to inject here, the LogAnalyzer uses the real file system by default
		LogAnalyzer logA = pI.new LogAnalyzer();

		// fixed: the file name was "" so the "No log file with that name exists" exception was thrown
		// every single time. now we create real temp files and run against them
		File dir = Files.createTempDirectory("lab7").toFile();
		File docx = new File(dir, "test.docx");
		File pdf = new File(dir, "test.pdf");
		dir.deleteOnExit(); // registered first so it's deleted last
		docx.createNewFile();
		docx.deleteOnExit();
		pdf.createNewFile();
		pdf.deleteOnExit();

		check(logA, docx, "docx"); // exists + .docx, extension docx -> true
		check(logA, pdf, "docx"); // exists + .pdf, extension docx -> false
		check(logA, pdf, "pdf"); // exists + .pdf, extension pdf -> true
		check(logA, new File(dir, "missing.docx"), "docx"); // doesn't exist -> exception
	}

	private static void check(LogAnalyzer logA, File file, String extension) {
		try {
			System.out.println(file.getName() + " (" + extension + ") -> " + logA.IsValidLogFileName(file.getPath(), extension));
		} catch (Exception e) {
			System.out.println(file.getName() + " (" + extension + ") -> " + e.getMessage());
		}
	}
}
