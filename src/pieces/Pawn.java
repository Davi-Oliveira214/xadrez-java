package pieces;

import enums.TeamEnum;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class Pawn extends Piece {
    private boolean firstMove;

    public Pawn(int boardX, int boardY, TeamEnum team) {
        super(1, 1, boardX, boardY, team);
        this.firstMove = true;
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();
        int direction = this.getTEAM() == TeamEnum.FIRST ? -this.getHOMES() : this.getHOMES();

        int nextY = this.getBoardY() + direction;

        if (this.verifyNumber(nextY) && this.verifyBoardIsNull(board, this.getBoardX(), nextY)) {
            moves.add(new Point(this.getBoardX(), nextY));

            int doubleY = nextY + direction;

            if (firstMove && verifyNumber(doubleY) && this.verifyBoardIsNull(board, this.getBoardX(), doubleY))
                moves.add(new Point(this.getBoardX(), doubleY));
        }

        for (int side : new int[]{1, -1}) {
            int attackX = this.getBoardX() + side;

            if (this.verifyNumber(attackX) && !verifyBoardIsNull(board, attackX, nextY) && this.isOpponentPiece(board, attackX, nextY))
                moves.add(new Point(attackX, nextY));
        }

        return moves;
    }

    @Override
    public boolean move(Piece[][] board, int newX, int newY) {
        for (Point move : moves(board)) {
            if (this.verifyNumber(move.x) && newX == move.x && newY == move.y) {
                this.movePiece(board, move);

                if (firstMove) firstMove = false;

                return true;
            }
        }

        return false;
    }
}