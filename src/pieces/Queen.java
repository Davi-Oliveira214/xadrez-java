package pieces;

import enums.TeamEnum;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static utils.SizesGame.TILES;

public final class Queen extends Piece {
    public Queen(int boardX, int boardY, TeamEnum team) {
        super(9, TILES, boardX, boardY, team);
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();

        this.addLinearMoves(board, moves, -1, 0);
        this.addLinearMoves(board, moves, 1, 0);
        this.addLinearMoves(board, moves, 0, -1);
        this.addLinearMoves(board, moves, 0, 1);

        this.addLinearMoves(board, moves, 1, 1);
        this.addLinearMoves(board, moves, 1, -1);
        this.addLinearMoves(board, moves, -1, -1);
        this.addLinearMoves(board, moves, -1, 1);

        return moves;
    }
}
