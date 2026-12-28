public class DiagonalWin implements WinStrategy {

    @Override
    public boolean hasWon(Board board, String symbol) {
        return board.hasLine(1, 5, 9, symbol)
                || board.hasLine(3, 5, 7, symbol);
    }
}