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

        int[] arr = {0, 1};
        int len = arr.length;

        while (len > 0) {
            int rand = ThreadLocalRandom.current().nextInt(len);
            switch (arr[rand]) {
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
            len--;
            arr[rand] = arr[len];
        }
    }

    public void blackMove() {
        blackAttack();
        if (!blackMoves.isEmpty()) {
            return;
        }

        int[] arr = {0, 1};
        int len = arr.length;

        while (len > 0) {
            int rand = ThreadLocalRandom.current().nextInt(len);
            switch (arr[rand]) {
                case 0 -> {
                    if (movementAvailable.canBlackMoveBotLeft()) {
                        this.blackSimpleMovesBotLeft();
                        return;
                    }
                }
                case 1 -> {
                    if (movementAvailable.canBlackMoveBotRight()) {
                        this.blackSimpleMovesBotRight();
                        return;
                    }
                }
            }
            len--;
            arr[rand] = arr[len];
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

    // =========================================================================
    // MÉTHODES POUR LE MINMAX (GÉNÉRATION COMPLÈTE + XOR RÉVERSIBLE)
    // =========================================================================

    public List<Move> generateWhiteMoves() {
        List<Move> legalMoves = new ArrayList<>();
        long even = board.getEven();
        long odd  = board.getOdd();

        // 1. Prises obligatoires (4 directions)
        addCaptures(legalMoves, movementAvailable.whiteAttackersTopLeft(),  even, odd, 0);
        addCaptures(legalMoves, movementAvailable.whiteAttackersTopRight(), even, odd, 1);
        addCaptures(legalMoves, movementAvailable.whiteAttackersBotLeft(),  even, odd, 2);
        addCaptures(legalMoves, movementAvailable.whiteAttackersBotRight(), even, odd, 3);

        if (!legalMoves.isEmpty()) {
            return legalMoves;
        }

        // 2. Déplacements simples (uniquement vers le haut pour les pions blancs)
        long white = board.getWhitePawns();
        long empty = board.getEmptySquares();

        long targetsTL = (((white & even) >>> 6) | ((white & odd) >>> 7)) & empty;
        while (targetsTL != 0L) {
            long target = targetsTL & -targetsTL;
            long origin = ((target & even) << 7) | ((target & odd) << 6);
            legalMoves.add(new Move(origin | target, 0L));
            targetsTL ^= target;
        }

        long targetsTR = (((white & even) >>> 5) | ((white & odd) >>> 6)) & empty;
        while (targetsTR != 0L) {
            long target = targetsTR & -targetsTR;
            long origin = ((target & even) << 6) | ((target & odd) << 5);
            legalMoves.add(new Move(origin | target, 0L));
            targetsTR ^= target;
        }

        return legalMoves;
    }

    public List<Move> generateBlackMoves() {
        List<Move> legalMoves = new ArrayList<>();
        long even = board.getEven();
        long odd  = board.getOdd();

        // 1. Prises obligatoires (4 directions)
        addCaptures(legalMoves, movementAvailable.blackAttackersTopLeft(),  even, odd, 0);
        addCaptures(legalMoves, movementAvailable.blackAttackersTopRight(), even, odd, 1);
        addCaptures(legalMoves, movementAvailable.blackAttackersBotLeft(),  even, odd, 2);
        addCaptures(legalMoves, movementAvailable.blackAttackersBotRight(), even, odd, 3);

        if (!legalMoves.isEmpty()) {
            return legalMoves;
        }

        // 2. Déplacements simples (uniquement vers le bas pour les pions noirs)
        long black = board.getBlackPawns();
        long empty = board.getEmptySquares();

        long targetsBL = (((black & even) << 6) | ((black & odd) << 5)) & empty;
        while (targetsBL != 0L) {
            long target = targetsBL & -targetsBL;
            long origin = ((target & even) >>> 5) | ((target & odd) >>> 6);
            legalMoves.add(new Move(origin | target, 0L));
            targetsBL ^= target;
        }

        long targetsBR = (((black & even) << 7) | ((black & odd) << 6)) & empty;
        while (targetsBR != 0L) {
            long target = targetsBR & -targetsBR;
            long origin = ((target & even) >>> 6) | ((target & odd) >>> 7);
            legalMoves.add(new Move(origin | target, 0L));
            targetsBR ^= target;
        }

        return legalMoves;
    }

    private void addCaptures(List<Move> list, long attackers, long even, long odd, int dir) {
        while (attackers != 0L) {
            long origin = attackers & -attackers;
            long enemy = switch (dir) {
                case 0 -> ((origin & even) >>> 6) | ((origin & odd) >>> 7);
                case 1 -> ((origin & even) >>> 5) | ((origin & odd) >>> 6);
                case 2 -> ((origin & even) << 6)  | ((origin & odd) << 5);
                case 3 -> ((origin & even) << 7)  | ((origin & odd) << 6);
                default -> 0L;
            };
            long landing = switch (dir) {
                case 0 -> origin >>> 13;
                case 1 -> origin >>> 11;
                case 2 -> origin << 11;
                case 3 -> origin << 13;
                default -> 0L;
            };
            list.add(new Move(origin | landing, enemy));
            attackers ^= origin;
        }
    }

    // Joue le coup au 1er appel, l'annule exactement au 2e appel
    public void toggleWhiteMove(Move move) {
        board.setWhitePawns(board.getWhitePawns() ^ move.pieceDelta());
        if (move.isCapture()) {
            board.setBlackPawns(board.getBlackPawns() ^ move.capturedMask());
        }
    }

    public void toggleBlackMove(Move move) {
        board.setBlackPawns(board.getBlackPawns() ^ move.pieceDelta());
        if (move.isCapture()) {
            board.setWhitePawns(board.getWhitePawns() ^ move.capturedMask());
        }
    }

}