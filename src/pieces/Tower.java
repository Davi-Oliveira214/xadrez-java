package pieces;

import enums.TeamEnum;
import utils.SizesGame;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class Tower extends Piece {
    public Tower(int boardX, int boardY, TeamEnum team) {
        super(5, SizesGame.TILES, boardX, boardY, team);
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();

        this.addLinearMoves(board, moves, -1, 0);
        this.addLinearMoves(board, moves, 1, 0);
        this.addLinearMoves(board, moves, 0, -1);
        this.addLinearMoves(board, moves, 0, 1);

        return moves;
    }

    @Override
    public boolean move(Piece[][] board, int newX, int newY) {
        for (Point move : moves(board)) {
            if (this.verifyNumber(move.x) && newX == move.x && newY == move.y) {
                this.tradePiece(board, move);

                return true;
            }
        }

        return false;
    }
}