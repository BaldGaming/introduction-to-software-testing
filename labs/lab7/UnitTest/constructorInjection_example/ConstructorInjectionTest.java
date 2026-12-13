package constructorInjection_example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import constructorInjection_example.ConstructorInjection.IFileSystem;
import constructorInjection_example.ConstructorInjection.LogAnalyzer;

public class ConstructorInjectionTest {

    private ConstructorInjection cIE;
    private LogAnalyzer existingFileAnalyzer; // its file system says every file exists
    private LogAnalyzer missingFileAnalyzer; // its file system says no file exists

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
        cIE = new ConstructorInjection();
        existingFileAnalyzer = cIE.new LogAnalyzer(new StubFileSystem(true));
        missingFileAnalyzer = cIE.new LogAnalyzer(new StubFileSystem(false));
    }

    // checking functionality: an existing file with the supported extension is valid
    // input: "test.docx" (file exists)
    // expected: true
    @Test
    public void testIsValidLogFileName_docxExtension() throws Exception {
        assertTrue(existingFileAnalyzer.IsValidLogFileName("test.docx"));
    }

    // checking functionality: the extension check ignores upper / lower case
    // input: "TEST.DOCX" (file exists)
    // expected: true
    @Test
    public void testIsValidLogFileName_upperCaseExtension() throws Exception {
        assertTrue(existingFileAnalyzer.IsValidLogFileName("TEST.DOCX"));
    }

    // checking functionality: an existing file with a different extension is not valid
    // input: "test.pdf" (file exists)
    // expected: false
    @Test
    public void testIsValidLogFileName_wrongExtension() throws Exception {
        assertFalse(existingFileAnalyzer.IsValidLogFileName("test.pdf"));
    }

    // checking functionality: ".doc" is not ".docx" (the name that main() used to run with)
    // input: "test.doc" (file exists)
    // expected: false
    @Test
    public void testIsValidLogFileName_docExtension() throws Exception {
        assertFalse(existingFileAnalyzer.IsValidLogFileName("test.doc"));
    }

    // checking functionality: a file name with no extension at all is not valid
    // input: "test" (file exists)
    // expected: false
    @Test
    public void testIsValidLogFileName_noExtension() throws Exception {
        assertFalse(existingFileAnalyzer.IsValidLogFileName("test"));
    }

    // checking functionality: a file that doesn't exist throws, even when its extension is the supported one
    // input: "test.docx" (file does not exist)
    // expected: Exception with the message "No log file with that name exists"
    @Test
    public void testIsValidLogFileName_fileDoesNotExist() {
        Exception e = assertThrows(Exception.class, () -> missingFileAnalyzer.IsValidLogFileName("test.docx"));

        assertEquals("No log file with that name exists", e.getMessage());
    }

    // checking functionality: the file is checked for existence before its extension
    // input: "test.pdf" (file does not exist)
    // expected: Exception with the message "No log file with that name exists" (and not false)
    @Test
    public void testIsValidLogFileName_fileDoesNotExistWrongExtension() {
        Exception e = assertThrows(Exception.class, () -> missingFileAnalyzer.IsValidLogFileName("test.pdf"));

        assertEquals("No log file with that name exists", e.getMessage());
    }
}
