package Test;

import BoardFactory.Board;
import BoardFactory.ConcreteCreator.InternationalMode;
import BoardFactory.GameMode;
import Move.MovementAvailable;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovementAvailableTest {

    private static final long CENTER_PIECE = 0b000000_000000_001000_000000_000000_000000_000000_000000_000000_000000L;

    private static final long TARGET_TOP_LEFT  = 0b000000_000000_000000_000100_000000_000000_000000_000000_000000_000000L; // index 38
    private static final long TARGET_TOP_RIGHT = 0b000000_000000_000000_001000_000000_000000_000000_000000_000000_000000L; // index 39
    private static final long TARGET_BOT_LEFT  = 0b000000_000100_000000_000000_000000_000000_000000_000000_000000_000000L; // index 50
    private static final long TARGET_BOT_RIGHT = 0b000000_001000_000000_000000_000000_000000_000000_000000_000000_000000L; // index 51

    private static final long LANDING_TOP_LEFT  = 0b000000_000000_000000_000000_000100_000000_000000_000000_000000_000000L; // index 32
    private static final long LANDING_TOP_RIGHT = 0b000000_000000_000000_000000_010000_000000_000000_000000_000000_000000L; // index 34
    private static final long LANDING_BOT_LEFT  = 0b000100_000000_000000_000000_000000_000000_000000_000000_000000_000000L; // index 56
    private static final long LANDING_BOT_RIGHT = 0b010000_000000_000000_000000_000000_000000_000000_000000_000000_000000L; // index 58

    private Board createEmptyBoard() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        board.setWhitePawns(0L);
        board.setBlackPawns(0L);
        return board;
    }

    @Test
    void canWhiteMoveTopLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canWhiteMoveTopLeft());

        board.setBlackPawns(TARGET_TOP_LEFT);
        assertFalse(movement.canWhiteMoveTopLeft());
    }

    @Test
    void canWhiteMoveTopRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canWhiteMoveTopRight());

        board.setBlackPawns(TARGET_TOP_RIGHT);
        assertFalse(movement.canWhiteMoveTopRight());
    }

    @Test
    void canWhiteMoveBotLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canWhiteMoveBotLeft());

        board.setBlackPawns(TARGET_BOT_LEFT);
        assertFalse(movement.canWhiteMoveBotLeft());
    }

    @Test
    void canWhiteMoveBotRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canWhiteMoveBotRight());

        board.setBlackPawns(TARGET_BOT_RIGHT);
        assertFalse(movement.canWhiteMoveBotRight());
    }

    @Test
    void whiteAttackersTopLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.whiteAttackersTopLeft());

        board.setBlackPawns(TARGET_TOP_LEFT);
        assertEquals(CENTER_PIECE, movement.whiteAttackersTopLeft());

        board.setBlackPawns(TARGET_TOP_LEFT | LANDING_TOP_LEFT);
        assertEquals(0L, movement.whiteAttackersTopLeft());
    }

    @Test
    void whiteAttackersTopRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.whiteAttackersTopRight());

        board.setBlackPawns(TARGET_TOP_RIGHT);
        assertEquals(CENTER_PIECE, movement.whiteAttackersTopRight());

        board.setBlackPawns(TARGET_TOP_RIGHT | LANDING_TOP_RIGHT);
        assertEquals(0L, movement.whiteAttackersTopRight());
    }

    @Test
    void whiteAttackersBotLeftTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.whiteAttackersBotLeft());

        board.setBlackPawns(TARGET_BOT_LEFT);
        assertEquals(CENTER_PIECE, movement.whiteAttackersBotLeft());

        board.setBlackPawns(TARGET_BOT_LEFT | LANDING_BOT_LEFT);
        assertEquals(0L, movement.whiteAttackersBotLeft());
    }

    @Test
    void whiteAttackersBotRightTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.whiteAttackersBotRight());

        board.setBlackPawns(TARGET_BOT_RIGHT);
        assertEquals(CENTER_PIECE, movement.whiteAttackersBotRight());

        board.setBlackPawns(TARGET_BOT_RIGHT | LANDING_BOT_RIGHT);
        assertEquals(0L, movement.whiteAttackersBotRight());
    }

    @Test
    void canBlackMoveTopLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canBlackMoveTopLeft());

        board.setWhitePawns(TARGET_TOP_LEFT);
        assertFalse(movement.canBlackMoveTopLeft());
    }

    @Test
    void canBlackMoveTopRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canBlackMoveTopRight());

        board.setWhitePawns(TARGET_TOP_RIGHT);
        assertFalse(movement.canBlackMoveTopRight());
    }

    @Test
    void canBlackMoveBotLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canBlackMoveBotLeft());

        board.setWhitePawns(TARGET_BOT_LEFT);
        assertFalse(movement.canBlackMoveBotLeft());
    }

    @Test
    void canBlackMoveBotRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);
        assertTrue(movement.canBlackMoveBotRight());

        board.setWhitePawns(TARGET_BOT_RIGHT);
        assertFalse(movement.canBlackMoveBotRight());
    }

    @Test
    void blackAttackersTopLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.blackAttackersTopLeft());

        board.setWhitePawns(TARGET_TOP_LEFT);
        assertEquals(CENTER_PIECE, movement.blackAttackersTopLeft());

        board.setWhitePawns(TARGET_TOP_LEFT | LANDING_TOP_LEFT);
        assertEquals(0L, movement.blackAttackersTopLeft());
    }

    @Test
    void blackAttackersTopRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.blackAttackersTopRight());

        board.setWhitePawns(TARGET_TOP_RIGHT);
        assertEquals(CENTER_PIECE, movement.blackAttackersTopRight());

        board.setWhitePawns(TARGET_TOP_RIGHT | LANDING_TOP_RIGHT);
        assertEquals(0L, movement.blackAttackersTopRight());
    }

    @Test
    void blackAttackersBotLeftTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.blackAttackersBotLeft());

        board.setWhitePawns(TARGET_BOT_LEFT);
        assertEquals(CENTER_PIECE, movement.blackAttackersBotLeft());

        board.setWhitePawns(TARGET_BOT_LEFT | LANDING_BOT_LEFT);
        assertEquals(0L, movement.blackAttackersBotLeft());
    }

    @Test
    void blackAttackersBotRightTest() {
        Board board = createEmptyBoard();
        board.setBlackPawns(CENTER_PIECE);
        MovementAvailable movement = new MovementAvailable(board);

        assertEquals(0L, movement.blackAttackersBotRight());

        board.setWhitePawns(TARGET_BOT_RIGHT);
        assertEquals(CENTER_PIECE, movement.blackAttackersBotRight());

        board.setWhitePawns(TARGET_BOT_RIGHT | LANDING_BOT_RIGHT);
        assertEquals(0L, movement.blackAttackersBotRight());
    }


    @Test
    void evenRowParityMovesTest() {
        Board board = createEmptyBoard();
        board.setWhitePawns(TARGET_TOP_LEFT);
        MovementAvailable movement = new MovementAvailable(board);

        assertTrue(movement.canWhiteMoveTopLeft());
        assertTrue(movement.canWhiteMoveTopRight());
        assertTrue(movement.canWhiteMoveBotLeft());
        assertTrue(movement.canWhiteMoveBotRight());

        board.setBlackPawns(LANDING_TOP_LEFT);
        assertFalse(movement.canWhiteMoveTopLeft());
    }
}