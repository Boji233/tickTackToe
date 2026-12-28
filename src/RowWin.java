public class RowWin implements WinStrategy {

    @Override
    public boolean hasWon(Board board, String symbol) {
        return board.hasLine(1, 2, 3, symbol)
                || board.hasLine(4, 5, 6, symbol)
                || board.hasLine(7, 8, 9, symbol);
    }
}