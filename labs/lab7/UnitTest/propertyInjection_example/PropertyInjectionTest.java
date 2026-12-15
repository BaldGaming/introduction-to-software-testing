package propertyInjection_example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import propertyInjection_example.PropertyInjection.FileSystem;
import propertyInjection_example.PropertyInjection.IFileSystem;
import propertyInjection_example.PropertyInjection.LogAnalyzer;

public class PropertyInjectionTest {

    private PropertyInjection pI;
    private LogAnalyzer analyzer;

    // stub: always gives the answer it was created with, so the tests never touch the real disk.
    // the asserts are on LogAnalyzer, never on the stub (that's what makes it a stub and not a mock)
    private static class StubFileSystem implements IFileSystem {
        private final boolean fileExists;

        StubFileSystem(boolean fileExists) {
            this.fileExists = fileExists;
        }

        @Override
        public boolean exists(String fileName) {
            return fileExists;
        }
    }

    @BeforeEach
    protected void setUp() throws Exception {
        pI = new PropertyInjection();
        analyzer = pI.new LogAnalyzer();
    }

    // checking functionality: without setting the property the analyzer uses the real file system
    // input: nothing was injected, getFileSystem()
    // expected: a FileSystem object
    @Test
    public void testFileSystem_defaultIsRealFileSystem() {
        assertTrue(analyzer.getFileSystem() instanceof FileSystem);
    }

    // checking functionality: an existing file whose extension is the one that was asked for is valid
    // input: "test.docx" (file exists), extName "docx"
    // expected: true
    @Test
    public void testIsValidLogFileName_matchingExtension() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(true));

        assertTrue(analyzer.IsValidLogFileName("test.docx", "docx"));
    }

    // checking functionality: extName is really used and not a hard coded extension (this used to be ".pdf")
    // input: "test.pdf" (file exists), extName "pdf"
    // expected: true
    @Test
    public void testIsValidLogFileName_matchingExtensionPdf() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(true));

        assertTrue(analyzer.IsValidLogFileName("test.pdf", "pdf"));
    }

    // checking functionality: an existing file whose extension is not the one that was asked for is not valid
    // input: "test.pdf" (file exists), extName "docx"
    // expected: false
    @Test
    public void testIsValidLogFileName_differentExtension() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(true));

        assertFalse(analyzer.IsValidLogFileName("test.pdf", "docx"));
    }

    // checking functionality: the extension check ignores upper / lower case, in the name and in extName
    // input: "TEST.DOCX" (file exists), extName "docx"  and  "test.docx" (file exists), extName "DOCX"
    // expected: true, true
    @Test
    public void testIsValidLogFileName_ignoresCase() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(true));

        assertTrue(analyzer.IsValidLogFileName("TEST.DOCX", "docx"));
        assertTrue(analyzer.IsValidLogFileName("test.docx", "DOCX"));
    }

    // checking functionality: a file name that only ends with the letters of the extension, with no dot, is not valid
    // input: "testdocx" (file exists), extName "docx"
    // expected: false
    @Test
    public void testIsValidLogFileName_noDotBeforeExtension() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(true));

        assertFalse(analyzer.IsValidLogFileName("testdocx", "docx"));
    }

    // checking functionality: a file that doesn't exist throws, even when its extension is the right one
    // input: "test.docx" (file does not exist), extName "docx"
    // expected: Exception with the message "No log file with that name exists"
    @Test
    public void testIsValidLogFileName_fileDoesNotExist() {
        analyzer.setFileSystem(new StubFileSystem(false));

        Exception e = assertThrows(Exception.class, () -> analyzer.IsValidLogFileName("test.docx", "docx"));

        assertEquals("No log file with that name exists", e.getMessage());
    }

    // checking functionality: the file is checked for existence before its extension
    // input: "test.pdf" (file does not exist), extName "docx"
    // expected: Exception with the message "No log file with that name exists" (and not false)
    @Test
    public void testIsValidLogFileName_fileDoesNotExistWrongExtension() {
        analyzer.setFileSystem(new StubFileSystem(false));

        Exception e = assertThrows(Exception.class, () -> analyzer.IsValidLogFileName("test.pdf", "docx"));

        assertEquals("No log file with that name exists", e.getMessage());
    }

    // checking functionality: the property can be set again, and the analyzer uses the latest one
    // input: "test.docx", extName "docx" with a file system that has no files, then again after setting one that has
    // expected: Exception first, true second
    @Test
    public void testFileSystem_setterReplacesFileSystem() throws Exception {
        analyzer.setFileSystem(new StubFileSystem(false));
        assertThrows(Exception.class, () -> analyzer.IsValidLogFileName("test.docx", "docx"));

        analyzer.setFileSystem(new StubFileSystem(true));
        assertTrue(analyzer.IsValidLogFileName("test.docx", "docx"));
    }
}
