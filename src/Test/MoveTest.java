package Test;

import BoardFactory.Board;
import BoardFactory.ConcreteCreator.InternationalMode;
import BoardFactory.GameMode;
import Move.Moves;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveTest {

    private static final long CENTER_PIECE = 0b000000_000000_001000_000000_000000_000000_000000_000000_000000_000000L;

    private static final long TOP_LEFT  = 0b000000_000000_000000_000100_000000_000000_000000_000000_000000_000000L;
    private static final long TOP_RIGHT = 0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L;
    private static final long BOT_LEFT  = 0b000000_000100_000000_000000_000000_000000_000000_000000_000000_000000L;
    private static final long BOT_RIGHT = 0b000000_001000_000000_000000_000000_000000_000000_000000_000000_000000L;

    private static final long LANDING_TOP_LEFT = 0b000000_000000_000000_000000_000100_000000_000000_000000_000000_000000L;

    private Board createEmptyBoard() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        board.setWhitePawns(0L);
        board.setBlackPawns(0L);
        return board;
    }

    @Test
    void whiteAttackTest() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L);
        board.setBlackPawns(0b000000_000000_011000_000000_011000_000000_000000_000000_000000_000000L);
        moves.whiteAttack();

        assertEquals(4, moves.getWhiteMoves().size(),
                "Size different, supposed to be 4 but is " + moves.getWhiteMoves().size());
    }

    @Test
    void whiteAttackTest2() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(0b001000_000000_000000_000000_000000_000000_000000_000000_000000_000000L);
        board.setBlackPawns(0b000000_001100_000000_000000_000000_000000_000000_000000_000000_000000L);
        moves.whiteAttack();

        assertEquals(2, moves.getWhiteMoves().size(),
                "Size different, supposed to be 2 but is " + moves.getWhiteMoves().size());
    }

    @Test
    void blackAttackTest() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setBlackPawns(0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L);
        board.setWhitePawns(0b000000_000000_011000_000000_011000_000000_000000_000000_000000_000000L);
        moves.blackAttack();

        assertEquals(4, moves.getBlackMoves().size(),
                "Size different, supposed to be 4 but is " + moves.getBlackMoves().size());
    }

    @Test
    void blackAttackTest2() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setBlackPawns(0b000100_000000_000000_000000_000000_000000_000000_000000_000000_000000L);
        board.setWhitePawns(0b000000_000110_000000_000000_000000_000000_000000_000000_000000_000000L);
        moves.blackAttack();

        assertEquals(2, moves.getBlackMoves().size(),
                "Size different, supposed to be 2 but is " + moves.getBlackMoves().size());
    }

    @Test
    void pickRandomBitTest() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        assertEquals(CENTER_PIECE, moves.pickRandomBit(CENTER_PIECE));

        long mask = TOP_LEFT | TOP_RIGHT | BOT_LEFT | BOT_RIGHT;
        long picked = moves.pickRandomBit(mask);
        assertEquals(1, Long.bitCount(picked));
        assertNotEquals(0L, picked & mask);
    }

    @Test
    void whiteSimpleMovesTopLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.whiteSimpleMovesTopLeft();
        assertEquals(TOP_LEFT, board.getWhitePawns());

        board.setBlackPawns(LANDING_TOP_LEFT);
        moves.whiteSimpleMovesTopLeft();
        assertEquals(TOP_LEFT, board.getWhitePawns());
    }

    @Test
    void whiteSimpleMovesTopRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.whiteSimpleMovesTopRight();
        assertEquals(TOP_RIGHT, board.getWhitePawns());
    }

    @Test
    void whiteSimpleMovesBotLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.whiteSimpleMovesBotLeft();
        assertEquals(BOT_LEFT, board.getWhitePawns());
    }

    @Test
    void whiteSimpleMovesBotRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.whiteSimpleMovesBotRight();
        assertEquals(BOT_RIGHT, board.getWhitePawns());
    }

    @Test
    void blackSimpleMovesTopLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.blackSimpleMovesTopLeft();
        assertEquals(TOP_LEFT, board.getBlackPawns());
    }

    @Test
    void blackSimpleMovesTopRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.blackSimpleMovesTopRight();
        assertEquals(TOP_RIGHT, board.getBlackPawns());
    }

    @Test
    void blackSimpleMovesBotLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.blackSimpleMovesBotLeft();
        assertEquals(BOT_LEFT, board.getBlackPawns());

        board.setBlackPawns(CENTER_PIECE);
        board.setWhitePawns(BOT_LEFT);
        moves.blackSimpleMovesBotLeft();
        assertEquals(CENTER_PIECE, board.getBlackPawns());
    }

    @Test
    void blackSimpleMovesBotRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        Moves moves = new Moves(board);

        moves.blackSimpleMovesBotRight();
        assertEquals(BOT_RIGHT, board.getBlackPawns());
    }

    @Test
    void simpleMovesEvenRowParityTest() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(TOP_LEFT);
        moves.whiteSimpleMovesTopLeft();
        assertEquals(LANDING_TOP_LEFT, board.getWhitePawns());

        board.setWhitePawns(0L);
        board.setBlackPawns(TOP_LEFT);
        moves.blackSimpleMovesBotRight();
        assertEquals(CENTER_PIECE, board.getBlackPawns());
    }

    @Test
    void whiteMoveTest() {
        Board board = createEmptyBoard();
        Moves moves = new Moves(board);

        board.setWhitePawns(CENTER_PIECE);
        board.setBlackPawns(TOP_LEFT | LANDING_TOP_LEFT);
        moves.whiteMove();
        assertEquals(TOP_RIGHT, board.getWhitePawns());

        Board attackBoard = createEmptyBoard();
        Moves attackMoves = new Moves(attackBoard);
        attackBoard.setWhitePawns(CENTER_PIECE);
        attackBoard.setBlackPawns(TOP_LEFT);
        attackMoves.whiteMove();
        assertEquals(1, attackMoves.getWhiteMoves().size());
        assertEquals(CENTER_PIECE, attackBoard.getWhitePawns());
    }
}