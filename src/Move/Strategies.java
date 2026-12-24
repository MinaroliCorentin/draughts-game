package Move;

import BoardFactory.Board;

public class Strategies {

    private final Board board;
    private MovementAvailable movementAvailable ;
    private Moves moves ;

    public Strategies(Board board, MovementAvailable movementAvailable, Moves moves){
        this.board = board ;
        this.movementAvailable = movementAvailable ;
        this.moves = moves ;
    }

    public int evaluatePieceCount() {

        return board.getNumberOfWhite() - board.getNumberOfBlack() ;

    }
}
