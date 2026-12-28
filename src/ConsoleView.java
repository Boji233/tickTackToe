public class ConsoleView implements BoardView {

    @Override
    public void print(Board board) {
        System.out.println(" ___ ___ ___ ");
        for (int slot = 1; slot <= 9; slot += 3) {
            System.out.println("| " + board.getSlot(slot)
                    + " | " + board.getSlot(slot + 1)
                    + " | " + board.getSlot(slot + 2) + " |");
            System.out.println("|___|___|___|");
        }
    }
}
