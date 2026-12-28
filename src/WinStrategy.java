// Strategy pattern: one way to win the game
public interface WinStrategy {
    boolean hasWon(Board board, String symbol);
}