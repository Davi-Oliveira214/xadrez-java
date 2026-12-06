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
        int direction = this.verifyDirectionTeam();

        int nextY = this.getBoardY() + direction;
        int nextRightX = this.getBoardX() + direction;
        int nextLeftX = this.getBoardX() - direction;

        if (this.verifyNumber(nextY) && this.verifyBoardIsNull(board, this.getBoardX(), nextY))
            moves.add(new Point(this.getBoardX(), nextY));

        if (firstMove && this.verifyNumber(nextY) && this.verifyBoardIsNull(board, this.getBoardX(), nextY))
            moves.add(new Point(this.getBoardX(), (nextY + direction)));

        if (this.verifyNumber(nextRightX) && !this.verifyBoardIsNull(board, nextRightX, nextY))
            moves.add(new Point(nextRightX, nextY));

        if (this.verifyNumber(nextLeftX) && !this.verifyBoardIsNull(board, nextLeftX, nextY))
            moves.add(new Point(nextLeftX, nextY));

        return moves;
    }

    @Override
    public boolean move(Piece[][] board, int newX, int newY) {
        for (Point move : moves(board)) {
            if (this.verifyNumber(move.x) && newX == move.x && newY == move.y) {
                this.tradePiece(board, move);

                if (firstMove) firstMove = false;

                return true;
            }
        }

        return false;
    }
}