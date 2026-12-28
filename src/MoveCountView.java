public class MoveCountView implements BoardView {

    private final BoardView view;       // the view inside the wrapper

    public MoveCountView(BoardView view) {
        this.view = view;
    }

    @Override
    public void print(Board board) {
        view.print(board);              // 1. let the inner view do its job
        System.out.println("Moves played: " + board.countMoves());  // 2. add the extra
    }
}
