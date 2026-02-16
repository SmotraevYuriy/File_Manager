import fileSystem.FileSystemService;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.nio.file.*;

import static org.junit.Assert.*;

public class FileSystemServiceTest {

    private FileSystemService fs;
    private Path testDir;

    @Before
    public void setUp() throws Exception {
        fs = new FileSystemService();
        testDir = Paths.get("testDir");
        Files.createDirectories(testDir);
        fs.changeDirectory("testDir");
    }

    @After
    public void tearDown() throws Exception {
        if (Files.exists(testDir)) {
            Files.walk(testDir)
                    .sorted((a, b) -> b.compareTo(a))
                    .forEach(p -> {
                        try {
                            Files.deleteIfExists(p);
                        } catch (Exception ignored) {
                        }
                    });
        }
    }

    @Test
    public void testListFiles() throws Exception {
        Files.createFile(testDir.resolve("a.txt"));
        Files.createFile(testDir.resolve("b.txt"));

        String result = fs.listFiles();

        assertTrue(result.contains("a.txt"));
        assertTrue(result.contains("b.txt"));
    }

    @Test
    public void testPrintWorkingDirectory() {
        String result = fs.printWorkingDirectory();
        assertTrue(result.endsWith("testDir"));
    }


    @Test
    public void testChangeDirectorySuccess() throws Exception {
        Files.createDirectory(testDir.resolve("sub"));
        String result = fs.changeDirectory("sub");

        assertTrue(result.contains("Moved to"));
        assertTrue(fs.printWorkingDirectory().endsWith("sub"));
    }

    @Test
    public void testChangeDirectoryNotExists() {
        Path expectedPath = testDir.resolve("missing").toAbsolutePath();
        String result = fs.changeDirectory("missing");
        assertEquals("Directory does not exist: " + expectedPath, result);
    }

    @Test
    public void testChangeDirectoryNotADirectory() throws Exception {
        Path file = testDir.resolve("file.txt");
        Files.createFile(file);
        String result = fs.changeDirectory("file.txt");
        assertEquals("Not a directory: " + file.toAbsolutePath(), result);
    }

    @Test
    public void testReadFileSuccess() throws Exception {
        Path file = testDir.resolve("a.txt");
        Files.writeString(file, "hello");

        String result = fs.readFile("a.txt");
        assertEquals("hello", result);
    }

    @Test
    public void testReadFileMissing() {
        String result = fs.readFile("missing.txt");
        assertEquals("File not found: missing.txt", result);
    }

    @Test
    public void testReadFileNotText() throws Exception {
        Path file = testDir.resolve("bin.dat");
        Files.write(file, new byte[]{1, 2, 3});

        String result = fs.readFile("bin.dat");
        assertEquals("File is not a text file", result);
    }

    @Test
    public void testCopySuccess() throws Exception {
        Files.writeString(testDir.resolve("src.txt"), "hello");

        String result = fs.copy("src.txt", "dest.txt");

        assertTrue(Files.exists(testDir.resolve("dest.txt")));
        assertEquals("Copied src.txt -> dest.txt", result);
    }

    @Test
    public void testCopyMissingSource() {
        String result = fs.copy("missing.txt", "dest.txt");
        assertTrue(result.startsWith("Copy failed:"));
    }

    @Test
    public void testMoveSuccess() throws Exception {
        Files.writeString(testDir.resolve("src.txt"), "hello");

        String result = fs.move("src.txt", "moved.txt");

        assertFalse(Files.exists(testDir.resolve("src.txt")));
        assertTrue(Files.exists(testDir.resolve("moved.txt")));
        assertEquals("Moved src.txt -> moved.txt", result);
    }

    @Test
    public void testMoveMissingSource() {
        String result = fs.move("missing.txt", "dest.txt");
        assertTrue(result.startsWith("Move failed:"));
    }

    @Test
    public void testCreateFileSuccess() {
        String result = fs.createFile("new.txt");

        assertTrue(Files.exists(testDir.resolve("new.txt")));
        assertEquals("File created: new.txt", result);
    }

    @Test
    public void testCreateFileAlreadyExists() throws Exception {
        Files.createFile(testDir.resolve("a.txt"));

        String result = fs.createFile("a.txt");
        assertEquals("File already exists: a.txt", result);
    }

    @Test
    public void testDeleteFileSuccess() throws Exception {
        Files.createFile(testDir.resolve("a.txt"));

        String result = fs.deleteFile("a.txt");

        assertFalse(Files.exists(testDir.resolve("a.txt")));
        assertEquals("File deleted: a.txt", result);
    }

    @Test
    public void testDeleteFileMissing() {
        String result = fs.deleteFile("missing.txt");
        assertEquals("File not found: missing.txt", result);
    }
}
