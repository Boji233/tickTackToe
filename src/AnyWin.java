import java.util.List;

// Composite pattern: a group of win strategies that acts as one win strategy
public class AnyWin implements WinStrategy {

    private final List<WinStrategy> strategies;

    public AnyWin(List<WinStrategy> strategies) {
        this.strategies = strategies;
    }

    @Override
    public boolean hasWon(Board board, String symbol) {
        for (WinStrategy strategy : strategies) {
            if (strategy.hasWon(board, symbol)) {
                return true;
            }
        }
        return false;
    }
}