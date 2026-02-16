package consoleApp;

import controller.CommandExecutor;

import java.util.Scanner;

public class Console {

    private final CommandExecutor executor;
    private final Scanner scanner = new Scanner(System.in);

    public Console(CommandExecutor executor) {
        this.executor = executor;
    }

    public void start() {
        System.out.println("File Manager started. Type 'help' for commands.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Bye!");
                break;
            }

            String result = executor.execute(input);
            System.out.println(result);
        }
    }
}

