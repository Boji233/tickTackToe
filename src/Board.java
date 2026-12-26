public class Board {

    private String[] _slots = new String[9];

    public Board(){
        for(int i= 0 ; i < 9 ; i ++) {
            _slots[i] = String.valueOf(i + 1 );
        }
    }
    public String getSlot(int slot){
        return _slots[slot - 1];
    }

    public boolean isFree(int slot){
        return _slots[slot - 1].equals(String.valueOf(slot));
    }

    public void Place ( int slot , String symbol){
        _slots[slot-1] = symbol;
    }
    //checks whether 3 given slots have the same sybmbol not just a row
    public boolean hasLine(int a , int b , int c , String symbol){
        return getSlot(a).equals(symbol)&&
                getSlot(b).equals(symbol)&&
                getSlot(c).equals(symbol);
    }

    public int countMoves(){
        int moves = 0;
        for( int i= 1; i <= 9 ; i ++){
            if(!isFree(i)){
                moves++;
            }
        }
        return moves;
    }

    public boolean isFull(){
        return countMoves() == 9;
    }




}
