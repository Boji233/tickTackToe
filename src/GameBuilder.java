import java.util.ArrayList;
import java.util.List;

    // Builder pattern: sets up a game step by step
    public class GameBuilder {

        private Player player1;
        private Player player2;

        private final List<GameObserver> observers = new ArrayList<>();

        public GameBuilder withPlayers(Player player1, Player player2) {
            this.player1 = player1;
            this.player2 = player2;
            return this;
        }


        public GameBuilder addObserver(GameObserver observer) {
            observers.add(observer);
            return this;
        }

        public Game build() {
            return new Game(player1, player2, observers);
        }
    }
