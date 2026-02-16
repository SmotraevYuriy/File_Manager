package controller;


import fileSystem.FileSystemService;

public class CommandExecutor {

    private final FileSystemService fs;

    public CommandExecutor(FileSystemService fs) {
        this.fs = fs;
    }

    public String execute(String input) {
        if (input.isBlank()) return "";

        String[] parts = input.split(" ");
        String command = parts[0];

        try {
            return switch (command) {
                case "help" -> help();
                case "ls" -> fs.listFiles();
                case "pwd" -> fs.printWorkingDirectory();
                case "cd" -> fs.changeDirectory(parts[1]);
                case "cat" -> fs.readFile(parts[1]);
                case "cp" -> fs.copy(parts[1], parts[2]);
                case "mv" -> fs.move(parts[1], parts[2]);
                case "touch" -> fs.createFile(parts[1]);
                case "rm" -> fs.deleteFile(parts[1]);
                default -> "Unknown command: " + command;
            };
        } catch (ArrayIndexOutOfBoundsException e) {
            return "Not enough arguments for command: " + command;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private String help() {
        return """
                Available commands:
                ls                - list files
                pwd               - show current directory
                cd <dir>          - change directory
                cat <file>        - read file
                cp <src> <dest>   - copy file
                mv <src> <dest>   - move file
                touch <file>      - create file
                rm <file>         - delete file
                exit              - quit
                """;
    }
}

