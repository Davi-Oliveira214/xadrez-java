package pieces;

import enums.TeamEnum;
import utils.SizesGame;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class Bishop extends Piece {
    public Bishop(int boardX, int boardY, TeamEnum team) {
        super(3, SizesGame.TILES, boardX, boardY, team);
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();

        this.addLinearMoves(board, moves, -1, -1);
        this.addLinearMoves(board, moves, 1, 1);
        this.addLinearMoves(board, moves, 1, -1);
        this.addLinearMoves(board, moves, -1, 1);

        return moves;
    }

    @Override
    public boolean move(Piece[][] board, int newX, int newY) {
        for (Point move : this.moves(board)) {
            if (this.verifyNumber(move.x) && this.verifyNumber(move.y) && move.x == newX && move.y == newY) {
                this.tradePiece(board, move);
                
                return true;
            }
        }
        return false;
    }
}
