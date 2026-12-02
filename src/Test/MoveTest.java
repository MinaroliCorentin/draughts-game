package Test;

import BoardFactory.Board;
import BoardFactory.ConcreteCreator.InternationalMode;
import BoardFactory.GameMode;
import Move.Moves;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoveTest {

    @Test
    void whiteAttackTest() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L);
        board.setBlackPawns(0b000000_000000_011000_000000_011000_000000_000000_000000_000000_000000L);
        moves.whiteAttack();

        assertEquals(4, moves.getWhiteMoves().size(),
                "Size different, supposed to be 4 but is " + moves.getWhiteMoves().size());
    }

    @Test
    void whiteAttackTest2() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(0b001000_000000_000000_000000_000000_000000_000000_000000_000000_000000L);
        board.setBlackPawns(0b000000_001100_000000_000000_000000_000000_000000_000000_000000_000000L);
        moves.whiteAttack();

        assertEquals(2, moves.getWhiteMoves().size(),
                "Size different, supposed to be 2 but is " + moves.getWhiteMoves().size());
    }

    @Test
    void blackAttackTest() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        Moves moves = new Moves(board);

        board.setBlackPawns(0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L);
        board.setWhitePawns(0b000000_000000_011000_000000_011000_000000_000000_000000_000000_000000L);
        moves.blackAttack();

        assertEquals(4, moves.getBlackMoves().size(),
                "Size different, supposed to be 4 but is " + moves.getBlackMoves().size());
    }

    @Test
    void blackAttackTest2() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        Moves moves = new Moves(board);

        board.setBlackPawns(0b000100_000000_000000_000000_000000_000000_000000_000000_000000_000000L);
        board.setWhitePawns(0b000000_000110_000000_000000_000000_000000_000000_000000_000000_000000L);
        moves.blackAttack();

        assertEquals(2, moves.getBlackMoves().size(),
                "Size different, supposed to be 2 but is " + moves.getBlackMoves().size());
    }
}