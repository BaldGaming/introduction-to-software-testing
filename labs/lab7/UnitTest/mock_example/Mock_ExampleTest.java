package mock_example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mock_example.Mock_Example.IWebService;
import mock_example.Mock_Example.LogAnalyzer;

public class Mock_ExampleTest {

    private LogAnalyzer analyzer;
    private MockWebService mockService;

    // mock: remembers what LogAnalyzer sent to it, and the test asserts on the mock itself
    // (it's the mock that decides if the test passed, not the LogAnalyzer)
    private static class MockWebService implements IWebService {
        private String lastError = null; // stays null if LogError was never called
        private int timesCalled = 0;

        @Override
        public void LogError(String message) {
            lastError = message;
            timesCalled++;
        }
    }

    @BeforeEach
    protected void setUp() throws Exception {
        mockService = new MockWebService();
        analyzer = new Mock_Example().new LogAnalyzer(mockService);
    }

    // checking functionality: a file name that is too short is reported to the web service
    // input: "abc.ext" (7 characters)
    // expected: mock got "File name too short: abc.ext", exactly once
    @Test
    public void testAnalyze_tooShortName() throws Exception {
        analyzer.Analyze("abc.ext");

        assertEquals("File name too short: abc.ext", mockService.lastError);
        assertEquals(1, mockService.timesCalled);
    }

    // checking functionality: boundary, a file name of exactly 8 characters is not too short
    // input: "abcd.txt" (8 characters)
    // expected: mock was never called
    @Test
    public void testAnalyze_exactlyEightCharacters() throws Exception {
        analyzer.Analyze("abcd.txt");

        assertNull(mockService.lastError);
        assertEquals(0, mockService.timesCalled);
    }

    // checking functionality: a long file name is not reported
    // input: "my_long_log_file.txt"
    // expected: mock was never called
    @Test
    public void testAnalyze_longName() throws Exception {
        analyzer.Analyze("my_long_log_file.txt");

        assertNull(mockService.lastError);
        assertEquals(0, mockService.timesCalled);
    }

    // checking functionality: an empty file name is too short
    // input: "" (0 characters)
    // expected: mock got "File name too short: ", exactly once
    @Test
    public void testAnalyze_emptyName() throws Exception {
        analyzer.Analyze("");

        assertEquals("File name too short: ", mockService.lastError);
        assertEquals(1, mockService.timesCalled);
    }

    // checking functionality: every too short name is reported, the mock keeps the latest one
    // input: "a.txt" and then "b.txt"
    // expected: mock got 2 calls, the last message is "File name too short: b.txt"
    @Test
    public void testAnalyze_twoShortNames() throws Exception {
        analyzer.Analyze("a.txt");
        analyzer.Analyze("b.txt");

        assertEquals("File name too short: b.txt", mockService.lastError);
        assertEquals(2, mockService.timesCalled);
    }
}
