import java.util.List;

public class Game {
    private Board _board;
    private Player _player1;
    private Player _player2;


    public Game(Player player1, Player player2) {
        this._player1 = player1;
        this._player2 = player2;
    }
    public void play(){
        Player current = _player1;
        while (true) {
            System.out.println(current.getName() + "'s turn; enter a slot number to place "
                    + current.getSymbol() + " in:");

//            int slot = ConsoleInput.getInstance().readSlot(_board);
//            _board.Place(slot, current.getSymbol());

            if (hasWon(current)) {
                System.out.println("Congratulations! " + current.getName() + " has won! Thanks for playing.");
                return;
            }
            if (_board.isFull()) {
                System.out.println("It's a draw! Thanks for playing.");
                return;
            }

            current = (current == _player1) ? _player2 : _player1;
        }
    }

   private boolean hasWon(Player player){
        return true;

    }

}
