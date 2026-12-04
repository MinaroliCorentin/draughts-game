package Move;

import BoardFactory.Board;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class Moves {

    private final Board board;
    private final MovementAvailable movementAvailable;
    private List<Long> whiteMoves;
    private List<Long> blackMoves ;

    public Moves(Board board) {
        this.board = Objects.requireNonNull(board, "Le plateau ne peut pas être null");
        this.movementAvailable = new MovementAvailable(this.board);
        this.whiteMoves = new ArrayList<>();
        this.blackMoves = new ArrayList<>();
    }

    public List<Long> getWhiteMoves() {
        return whiteMoves;
    }

    public List<Long> getBlackMoves() {
        return blackMoves;
    }

    public long pickRandomBit(long bitboard) {
        int count = Long.bitCount(bitboard);
        int rand = ThreadLocalRandom.current().nextInt(count);
        for (int i = 0; i < rand; i++) {
            bitboard &= (bitboard - 1);
        }
        return bitboard & -bitboard;
    }

    public void whiteAttack() {
        long attackersTL = movementAvailable.whiteAttackersTopLeft();
        long attackersTR = movementAvailable.whiteAttackersTopRight();
        long attackersBR = movementAvailable.whiteAttackersBotRight();
        long attackersBL = movementAvailable.whiteAttackersBotLeft();

        long moves = attackersTL | attackersTR | attackersBR | attackersBL;

        while (moves != 0L) {

            long pieceMask = moves & -moves;

            if ((pieceMask & attackersTL) != 0L) {
                this.whiteMoves.add(pieceMask);
            }
            if ((pieceMask & attackersTR) != 0L) {
                this.whiteMoves.add(pieceMask);
            }
            if ((pieceMask & attackersBR) != 0L) {
                this.whiteMoves.add(pieceMask);
            }
            if ((pieceMask & attackersBL) != 0L) {
                this.whiteMoves.add(pieceMask);
            }
            moves ^= pieceMask;
        }
    }

    public void whiteMove() {
        whiteAttack();
        if (!whiteMoves.isEmpty()) {
            return;
        }

        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0, 1));
        Collections.shuffle(arr);

        while (!arr.isEmpty()) {
            switch (arr.removeFirst()) {
                case 0 -> {
                    if (movementAvailable.canWhiteMoveTopLeft()) {
                        this.whiteSimpleMovesTopLeft();
                        return;
                    }
                }
                case 1 -> {
                    if (movementAvailable.canWhiteMoveTopRight()) {
                        this.whiteSimpleMovesTopRight();
                        return;
                    }
                }
            }
        }
    }

    public void blackAttack() {
        long attackersTL = movementAvailable.blackAttackersTopLeft();
        long attackersTR = movementAvailable.blackAttackersTopRight();
        long attackersBR = movementAvailable.blackAttackersBotRight();
        long attackersBL = movementAvailable.blackAttackersBotLeft();

        long moves = attackersTL | attackersTR | attackersBR | attackersBL;

        while (moves != 0L) {

            long pieceMask = moves & -moves;

            if ((pieceMask & attackersTL) != 0L) {
                this.blackMoves.add(pieceMask);
            }
            if ((pieceMask & attackersTR) != 0L) {
                this.blackMoves.add(pieceMask);
            }
            if ((pieceMask & attackersBR) != 0L) {
                this.blackMoves.add(pieceMask);
            }
            if ((pieceMask & attackersBL) != 0L) {
                this.blackMoves.add(pieceMask);
            }
            moves ^= pieceMask;
        }
    }

    public void whiteSimpleMovesTopLeft() {
        long white = board.getWhitePawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((white & even) >>> 6) | ((white & odd) >>> 7)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) << 7) | ((targetMask & odd) << 6);

        board.setWhitePawns(white ^ (originMask | targetMask));
    }

    public void whiteSimpleMovesBotRight() {
        long white = board.getWhitePawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((white & even) << 7) | ((white & odd) << 6)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) >>> 6) | ((targetMask & odd) >>> 7);

        board.setWhitePawns(white ^ (originMask | targetMask));
    }

    public void whiteSimpleMovesTopRight() {
        long white = board.getWhitePawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((white & even) >>> 5) | ((white & odd) >>> 6)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) << 6) | ((targetMask & odd) << 5);

        board.setWhitePawns(white ^ (originMask | targetMask));
    }

    public void whiteSimpleMovesBotLeft() {
        long white = board.getWhitePawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((white & even) << 6) | ((white & odd) << 5)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) >>> 5) | ((targetMask & odd) >>> 6);

        board.setWhitePawns(white ^ (originMask | targetMask));
    }

    public void blackSimpleMovesBotRight() {
        long black = board.getBlackPawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((black & even) << 7) | ((black & odd) << 6)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) >>> 6) | ((targetMask & odd) >>> 7);

        board.setBlackPawns(black ^ (originMask | targetMask));
    }

    public void blackSimpleMovesTopRight() {
        long black = board.getBlackPawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((black & even) >>> 5) | ((black & odd) >>> 6)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) << 6) | ((targetMask & odd) << 5);

        board.setBlackPawns(black ^ (originMask | targetMask));
    }

    public void blackSimpleMovesBotLeft() {
        long black = board.getBlackPawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((black & even) << 6) | ((black & odd) << 5)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) >>> 5) | ((targetMask & odd) >>> 6);

        board.setBlackPawns(black ^ (originMask | targetMask));
    }

    public void blackSimpleMovesTopLeft() {
        long black = board.getBlackPawns();
        long even  = board.getEven();
        long odd   = board.getOdd();

        long targets = (((black & even) >>> 6) | ((black & odd) >>> 7)) & board.getEmptySquares();
        if (targets == 0L) {
            return;
        }

        long targetMask = pickRandomBit(targets);
        long originMask = ((targetMask & even) << 7) | ((targetMask & odd) << 6);

        board.setBlackPawns(black ^ (originMask | targetMask));
    }

}