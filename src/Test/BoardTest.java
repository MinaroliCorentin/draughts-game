package Test;

import BoardFactory.Board;
import BoardFactory.ConcreteCreator.InternationalMode;
import BoardFactory.GameMode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void getEmptySquareTest() {
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        assertEquals(
                0b000000_000000_000000_000000_011111_011111_000000_000000_000000_000000L,
                board.getEmptySquares()
        );
    }

    @Test
    void getNumberOfWhiteTest(){
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        assertEquals(20, board.getNumberOfWhite());
    }

    @Test
    void getNumberOfBlackTest(){
        GameMode gameMode = new InternationalMode();
        Board board = gameMode.createBoard();
        assertEquals(20, board.getNumberOfBlack());
    }


}