public class ColumnWin implements WinStrategy {

    @Override
    public boolean hasWon(Board board, String symbol) {
        return board.hasLine(1, 4, 7, symbol)
                || board.hasLine(2, 5, 8, symbol)
                || board.hasLine(3, 6, 9, symbol);
    }
}