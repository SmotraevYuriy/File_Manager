package fileSystem;

import java.io.IOException;
import java.nio.file.*;

public class FileSystemService {

    private Path currentDir = Paths.get(System.getProperty("user.dir"));

    public String listFiles() {
        try {
            StringBuilder sb = new StringBuilder();
            Files.list(currentDir).forEach(p -> sb.append(p.getFileName()).append("\n"));
            return sb.toString();
        } catch (IOException e) {
            return "Cannot list files: " + e.getMessage();
        }
    }

    public String printWorkingDirectory() {
        return currentDir.toString();
    }

    public String changeDirectory(String path) {
        Path newPath = currentDir.resolve(path).normalize();

        if (!Files.exists(newPath)) {
            return "Directory does not exist: " + newPath;
        }
        if (!Files.isDirectory(newPath)) {
            return "Not a directory: " + newPath;
        }

        currentDir = newPath;
        return "Moved to " + currentDir;
    }

    public String readFile(String filename) {
        Path file = currentDir.resolve(filename);

        if (!Files.exists(file)) {
            return "File not found: " + filename;
        }

        try {
            String type = Files.probeContentType(file);
            if (type == null || !type.startsWith("text")) {
                return "File is not a text file";
            }
            return Files.readString(file);
        } catch (IOException e) {
            return "Cannot read file: " + e.getMessage();
        }
    }

    public String copy(String src, String dest) {
        Path source = currentDir.resolve(src);
        Path target = currentDir.resolve(dest);

        try {
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            return "Copied " + src + " -> " + dest;
        } catch (IOException e) {
            return "Copy failed: " + e.getMessage();
        }
    }

    public String move(String src, String dest) {
        Path source = currentDir.resolve(src);
        Path target = currentDir.resolve(dest);

        try {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
            return "Moved " + src + " -> " + dest;
        } catch (IOException e) {
            return "Move failed: " + e.getMessage();
        }
    }

    public String createFile(String filename) {
        Path file = currentDir.resolve(filename);

        try {
            Files.createFile(file);
            return "File created: " + filename;
        } catch (FileAlreadyExistsException e) {
            return "File already exists: " + filename;
        } catch (IOException e) {
            return "Cannot create file: " + e.getMessage();
        }
    }

    public String deleteFile(String filename) {
        Path file = currentDir.resolve(filename);

        try {
            Files.delete(file);
            return "File deleted: " + filename;
        } catch (NoSuchFileException e) {
            return "File not found: " + filename;
        } catch (IOException e) {
            return "Cannot delete file: " + e.getMessage();
        }
    }
}
