package Move;

import BoardFactory.Board;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
}