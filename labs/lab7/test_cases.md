Case: "IsValidLogFileName() (constructor injection)".
--- Scenario 1 --- (an existing file with the supported extension)
EXISTS - StubFileSystem (every file exists)
INPUT - "test.docx"
EXPECTED OUTPUT - true

--- Scenario 2 --- (the extension check ignores upper / lower case)
EXISTS - StubFileSystem (every file exists)
INPUT - "TEST.DOCX"
EXPECTED OUTPUT - true

--- Scenario 3 --- (an existing file with a different extension)
EXISTS - StubFileSystem (every file exists)
INPUT - "test.pdf"
EXPECTED OUTPUT - false

--- Scenario 4 --- (an existing file with the ".doc" extension, which is not ".docx")
EXISTS - StubFileSystem (every file exists)
INPUT - "test.doc"
EXPECTED OUTPUT - false

--- Scenario 5 --- (an existing file with no extension)
EXISTS - StubFileSystem (every file exists)
INPUT - "test"
EXPECTED OUTPUT - false

--- Scenario 6 --- (a file that doesn't exist, with the supported extension)
EXISTS - StubFileSystem (no file exists)
INPUT - "test.docx"
EXPECTED OUTPUT - ERROR (Exception: "No log file with that name exists")

--- Scenario 7 --- (a file that doesn't exist, with a different extension. existence is checked first)
EXISTS - StubFileSystem (no file exists)
INPUT - "test.pdf"
EXPECTED OUTPUT - ERROR (Exception: "No log file with that name exists")


Case: "IsValidLogFileName() (property injection)".
--- Scenario 1 --- (no file system was set, the real one is the default)
EXISTS - new LogAnalyzer, setFileSystem() was never called
INPUT - getFileSystem()
EXPECTED OUTPUT - a FileSystem object (the real one)

--- Scenario 2 --- (an existing file whose extension is the one that was asked for)
EXISTS - StubFileSystem (every file exists)
INPUT - "test.docx", extName "docx"
EXPECTED OUTPUT - true

--- Scenario 3 --- (the extension is taken from extName and isn't hard coded, it used to be ".pdf")
EXISTS - StubFileSystem (every file exists)
INPUT - "test.pdf", extName "pdf"
EXPECTED OUTPUT - true

--- Scenario 4 --- (an existing file whose extension is not the one that was asked for)
EXISTS - StubFileSystem (every file exists)
INPUT - "test.pdf", extName "docx"
EXPECTED OUTPUT - false

--- Scenario 5 --- (the extension check ignores upper / lower case, in the name and in extName)
EXISTS - StubFileSystem (every file exists)
INPUT - "TEST.DOCX", extName "docx" and "test.docx", extName "DOCX"
EXPECTED OUTPUT - true, true

--- Scenario 6 --- (a file name that ends with the letters of the extension but has no dot before them)
EXISTS - StubFileSystem (every file exists)
INPUT - "testdocx", extName "docx"
EXPECTED OUTPUT - false

--- Scenario 7 --- (a file that doesn't exist, with the right extension)
EXISTS - StubFileSystem (no file exists)
INPUT - "test.docx", extName "docx"
EXPECTED OUTPUT - ERROR (Exception: "No log file with that name exists")

--- Scenario 8 --- (a file that doesn't exist, with a different extension. existence is checked first)
EXISTS - StubFileSystem (no file exists)
INPUT - "test.pdf", extName "docx"
EXPECTED OUTPUT - ERROR (Exception: "No log file with that name exists")

--- Scenario 9 --- (replacing the file system with the setter after it was already set)
EXISTS - StubFileSystem (no file exists), then setFileSystem() with StubFileSystem (every file exists)
INPUT - "test.docx", extName "docx" (the same call, twice)
EXPECTED OUTPUT - ERROR (Exception: "No log file with that name exists") the first time, true the second time


Case: "Analyze() (mock object)".
--- Scenario 1 --- (a file name that is too short, shorter than 8 characters)
EXISTS - MockWebService (nothing logged yet)
INPUT - "abc.ext"
EXPECTED OUTPUT - mock received "File name too short: abc.ext", exactly 1 call

--- Scenario 2 --- (boundary, a file name of exactly 8 characters)
EXISTS - MockWebService (nothing logged yet)
INPUT - "abcd.txt"
EXPECTED OUTPUT - mock received nothing (0 calls)

--- Scenario 3 --- (a long file name)
EXISTS - MockWebService (nothing logged yet)
INPUT - "my_long_log_file.txt"
EXPECTED OUTPUT - mock received nothing (0 calls)

--- Scenario 4 --- (an empty file name)
EXISTS - MockWebService (nothing logged yet)
INPUT - ""
EXPECTED OUTPUT - mock received "File name too short: ", exactly 1 call

--- Scenario 5 --- (two too short file names in a row)
EXISTS - MockWebService (nothing logged yet)
INPUT - "a.txt", then "b.txt"
EXPECTED OUTPUT - mock received 2 calls, the last one is "File name too short: b.txt"