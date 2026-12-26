import java.util.Scanner;


public class ConsoleInput {

    private static final ConsoleInput INSTANCE = new ConsoleInput();

    private final Scanner in = new Scanner(System.in);

    private ConsoleInput() {
    }

    public static ConsoleInput getInstance() {
        return INSTANCE;
    }

    // Keeps asking until the player types a free slot
    public int readSlot(Board board) {
        while (true) {
            String input = in.nextLine().trim();

            if (!input.matches("[1-9]")) {
                System.out.println("Invalid input; re-enter slot number:");
                continue;
            }

            int slot = Integer.parseInt(input);
            if (board.isFree(slot)) {
                return slot;
            }
            System.out.println("Slot already taken; re-enter slot number:");
        }
    }
}

