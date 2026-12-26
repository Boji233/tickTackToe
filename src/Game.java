import java.util.List;

public class Game {
    private Board _board;
    private Player _player1;
    private Player _player2;
    private  List<GameObserver> _observers;

    public Game(Player player1, Player player2 , List<GameObserver> observers ) {
        this._player1 = player1;
        this._player2 = player2;
    }
    public void play() {
        Player current = _player1;


        while (true) {
            System.out.println(current.getName() + "'s turn; enter a slot number to place "
                    + current.getSymbol() + " in:");

            int slot = ConsoleInput.getInstance().readSlot(_board);
            _board.Place(slot, current.getSymbol());


//            if (winStrategy.hasWon(board, current.getSymbol())) {
//                notifyObservers("Congratulations! " + current.getName() + " has won!");
//                return;
//            }
            if (_board.isFull()) {
                notifyObservers("It's a draw!");
                return;
            }

            current = (current == _player1) ? _player2 : _player1;
        }
    }

    private void notifyObservers(String message) {
        for (GameObserver observer : _observers) {
            observer.update(message);
        }
    }

}
