package Move;

import BoardFactory.Board;

public class MovementAvailable {

    private final Board board;

    public MovementAvailable(Board board) {
        this.board = board;
    }

    public boolean canWhiteMove(){
        return this.canWhiteMoveTopLeft() || this.canWhiteMoveTopRight() || this.canWhiteMoveBotRight() || this.canWhiteMoveBotLeft();
    }

    public boolean canBlackMove(){
        return this.canBlackMoveTopLeft() || this.canBlackMoveTopRight() || this.canBlackMoveBotRight() || this.canBlackMoveBotLeft();
    }

    public boolean canWhiteMoveTopLeft() {
        long white = board.getWhitePawns();
        long targets = ((white & board.getEven()) >>> 6) | ((white & board.getOdd()) >>> 7);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canWhiteMoveTopRight() {
        long white = board.getWhitePawns();
        long targets = ((white & board.getEven()) >>> 5) | ((white & board.getOdd()) >>> 6);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canWhiteMoveBotLeft() {
        long white = board.getWhitePawns();
        long targets = ((white & board.getEven()) << 6) | ((white & board.getOdd()) << 5);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canWhiteMoveBotRight() {
        long white = board.getWhitePawns();
        long targets = ((white & board.getEven()) << 7) | ((white & board.getOdd()) << 6);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public long whiteAttackersTopLeft() {
        long empty = board.getEmptySquares();
        long black = board.getBlackPawns();
        long white = board.getWhitePawns();

        long jumpableEnemies = (((empty & board.getEven()) << 7) | ((empty & board.getOdd()) << 6)) & black;
        return (((jumpableEnemies & board.getEven()) << 7) | ((jumpableEnemies & board.getOdd()) << 6)) & white;
    }

    public long whiteAttackersTopRight() {
        long empty = board.getEmptySquares();
        long black = board.getBlackPawns();
        long white = board.getWhitePawns();

        long jumpableEnemies = (((empty & board.getEven()) << 6) | ((empty & board.getOdd()) << 5)) & black;
        return (((jumpableEnemies & board.getEven()) << 6) | ((jumpableEnemies & board.getOdd()) << 5)) & white;
    }

    public long whiteAttackersBotLeft() {
        long empty = board.getEmptySquares();
        long black = board.getBlackPawns();
        long white = board.getWhitePawns();

        long jumpableEnemies = (((empty & board.getEven()) >>> 5) | ((empty & board.getOdd()) >>> 6)) & black;
        return (((jumpableEnemies & board.getEven()) >>> 5) | ((jumpableEnemies & board.getOdd()) >>> 6)) & white;
    }

    public long whiteAttackersBotRight() {
        long empty = board.getEmptySquares();
        long black = board.getBlackPawns();
        long white = board.getWhitePawns();

        long jumpableEnemies = (((empty & board.getEven()) >>> 6) | ((empty & board.getOdd()) >>> 7)) & black;
        return (((jumpableEnemies & board.getEven()) >>> 6) | ((jumpableEnemies & board.getOdd()) >>> 7)) & white;
    }

    public boolean canBlackMoveTopLeft() {
        long black = board.getBlackPawns();
        long targets = ((black & board.getEven()) >>> 6) | ((black & board.getOdd()) >>> 7);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canBlackMoveTopRight() {
        long black = board.getBlackPawns();
        long targets = ((black & board.getEven()) >>> 5) | ((black & board.getOdd()) >>> 6);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canBlackMoveBotLeft() {
        long black = board.getBlackPawns();
        long targets = ((black & board.getEven()) << 6) | ((black & board.getOdd()) << 5);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public boolean canBlackMoveBotRight() {
        long black = board.getBlackPawns();
        long targets = ((black & board.getEven()) << 7) | ((black & board.getOdd()) << 6);
        return (targets & board.getEmptySquares()) != 0L;
    }

    public long blackAttackersTopLeft() {
        long empty = board.getEmptySquares();
        long white = board.getWhitePawns();
        long black = board.getBlackPawns();

        long jumpableEnemies = (((empty & board.getEven()) << 7) | ((empty & board.getOdd()) << 6)) & white;
        return (((jumpableEnemies & board.getEven()) << 7) | ((jumpableEnemies & board.getOdd()) << 6)) & black;
    }

    public long blackAttackersTopRight() {
        long empty = board.getEmptySquares();
        long white = board.getWhitePawns();
        long black = board.getBlackPawns();

        long jumpableEnemies = (((empty & board.getEven()) << 6) | ((empty & board.getOdd()) << 5)) & white;
        return (((jumpableEnemies & board.getEven()) << 6) | ((jumpableEnemies & board.getOdd()) << 5)) & black;
    }

    public long blackAttackersBotLeft() {
        long empty = board.getEmptySquares();
        long white = board.getWhitePawns();
        long black = board.getBlackPawns();

        long jumpableEnemies = (((empty & board.getEven()) >>> 5) | ((empty & board.getOdd()) >>> 6)) & white;
        return (((jumpableEnemies & board.getEven()) >>> 5) | ((jumpableEnemies & board.getOdd()) >>> 6)) & black;
    }

    public long blackAttackersBotRight() {
        long empty = board.getEmptySquares();
        long white = board.getWhitePawns();
        long black = board.getBlackPawns();

        long jumpableEnemies = (((empty & board.getEven()) >>> 6) | ((empty & board.getOdd()) >>> 7)) & white;
        return (((jumpableEnemies & board.getEven()) >>> 6) | ((jumpableEnemies & board.getOdd()) >>> 7)) & black;
    }


}