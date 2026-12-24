import BoardFactory.Board;
import BoardFactory.ConcreteCreator.InternationalMode;
import Move.*;
import java.time.Duration;
import java.time.Instant;

void main() {
        Board board = new InternationalMode().createBoard();
        MovementAvailable available = new MovementAvailable(board);
        Moves moves = new Moves(board);
        Strategies strategies = new Strategies(board, available, moves);
        MinMax ai = new MinMax(moves, strategies::evaluatePieceCount);

        long startTime = System.nanoTime();

        int depth = 5;

        for (int i = 0; i < 100; i++) {
                Move bestWhite = ai.findBestWhiteMove(depth);
                if (bestWhite == null) {
                        System.out.println("Victoire des Noirs au tour " + i);
                        break;
                }
                moves.toggleWhiteMove(bestWhite);

                Move bestBlack = ai.findBestBlackMove(depth);
                if (bestBlack == null) {
                        System.out.println("Victoire des Blancs au tour " + i);
                        break;
                }
                moves.toggleBlackMove(bestBlack);
                board.display();
        }

        long stopTime = System.nanoTime();
        System.out.println("Execution Time : " + ((stopTime - startTime) / 1_000_000) + " ms");
}