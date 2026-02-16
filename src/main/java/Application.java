import consoleApp.Console;
import controller.CommandExecutor;
import fileSystem.FileSystemService;

public class Application {
    public static void main(String[] args) {
        FileSystemService fs = new FileSystemService();
        CommandExecutor executor = new CommandExecutor(fs);
        Console console = new Console(executor);

        console.start();
    }
}

