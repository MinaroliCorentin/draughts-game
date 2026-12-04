package BoardFactory.ConcreteProduct;

import BoardFactory.Board;

public class InternationalBoard implements Board {

    private static final long INITIAL_WHITE_PAWNS = 0b011111_011111_011111_011111_000000_000000_000000_000000_000000_000000L;
    private static final long INITIAL_BLACK_PAWNS = 0b000000_000000_000000_000000_000000_000000_011111_011111_011111_011111L;
    private static final long EVEN_ROWS = 0b000000_011111_000000_011111_000000_011111_000000_011111_000000_011111L;
    private static final long ODD_ROWS  = 0b011111_000000_011111_000000_011111_000000_011111_000000_011111_000000L;

    private long whitePawns;
    private long blackPawns;
    private long even ;
    private long odd ;
    private long Valid_Squares ;
    private long kings;

    public InternationalBoard() {
        this.whitePawns = INITIAL_WHITE_PAWNS;
        this.blackPawns = INITIAL_BLACK_PAWNS;
        this.even = EVEN_ROWS ;
        this.odd = ODD_ROWS ;
        this.Valid_Squares = 0b011111_011111_011111_011111_011111_011111_011111_011111_011111_011111L ;
        this.kings = 0L;
    }

    @Override
    public void display() {
        int row = 0;
        for (int i = 0; i <= 59; i++) {

            if (i % 6 == 5) {
                System.out.println();
                row++;
                continue;
            }

            if (row % 2 == 0) {
                System.out.print("   ");
            }

            long isBlack = (this.blackPawns >>> i) & 1L;
            long isWhite = (this.whitePawns >>> i) & 1L;
            long isKing  = (this.kings >>> i) & 1L;

            if (isBlack == 1L) {
                System.out.print((isKing == 1L ? '⛁' : '⛀') + " ");
            } else if (isWhite == 1L) {
                System.out.print((isKing == 1L ? '⛃' : '⛂') + " ");
            } else {
                System.out.print('\u25A1' + " ");
            }

            if (row % 2 != 0) {
                System.out.print("   ");
            }
        }
    }

    public long getKings() {
        return kings;
    }

    public long getBlackPawns() {
        return blackPawns;
    }

    public long getWhitePawns() {
        return whitePawns;
    }

    public long getValid_Squares() {
        return Valid_Squares;
    }

    @Override
    public long getEmptySquares() {
        return ~(getBlackPawns() | getWhitePawns()) & getValid_Squares();
    }

    @Override
    public void setBlackPawns(long black) {
        this.blackPawns = black ;
    }

    @Override
    public void setWhitePawns(long white) {
        this.whitePawns = white;
    }

    public long getEven() {
        return even;
    }

    public long getOdd() {
        return odd;
    }

    public int getNumberOfWhite(){
        return Long.bitCount(getWhitePawns() & getValid_Squares());
    }

    public int getNumberOfBlack(){
        return Long.bitCount(getBlackPawns() & getValid_Squares());
    }

}