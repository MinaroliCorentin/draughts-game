package Move;

import java.util.List;
import java.util.function.IntSupplier;

public class MinMax {

    private final Moves moves;
    private final IntSupplier evaluator;

    public MinMax(Moves moves, IntSupplier evaluator) {
        this.moves = moves;
        this.evaluator = evaluator;
    }

    public Move findBestWhiteMove(int depth) {
        Move bestMove = null;
        int bestScore = Integer.MIN_VALUE;

        for (Move move : moves.generateWhiteMoves()) {
            moves.toggleWhiteMove(move);
            int score = minmax(depth - 1, false);
            moves.toggleWhiteMove(move);

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    public Move findBestBlackMove(int depth) {
        Move bestMove = null;
        int bestScore = Integer.MAX_VALUE;

        for (Move move : moves.generateBlackMoves()) {
            moves.toggleBlackMove(move);
            int score = minmax(depth - 1, true);
            moves.toggleBlackMove(move);

            if (score < bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    private int minmax(int depth, boolean isWhiteTurn) {
        if (depth == 0) {
            return evaluator.getAsInt();
        }

        if (isWhiteTurn) {
            List<Move> whiteMoves = moves.generateWhiteMoves();
            if (whiteMoves.isEmpty()) {
                return -10_000 - depth;
            }

            int maxEval = Integer.MIN_VALUE;
            for (Move move : whiteMoves) {
                moves.toggleWhiteMove(move);
                maxEval = Math.max(maxEval, minmax(depth - 1, false));
                moves.toggleWhiteMove(move);
            }
            return maxEval;
        } else {
            List<Move> blackMoves = moves.generateBlackMoves();
            if (blackMoves.isEmpty()) {
                return 10_000 + depth;
            }

            int minEval = Integer.MAX_VALUE;
            for (Move move : blackMoves) {
                moves.toggleBlackMove(move);
                minEval = Math.min(minEval, minmax(depth - 1, true));
                moves.toggleBlackMove(move);
            }
            return minEval;
        }
    }
}