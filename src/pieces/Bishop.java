package pieces;

import enums.TeamEnum;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static utils.SizesGame.TILES;

public final class Bishop extends Piece {
    public Bishop(int boardX, int boardY, TeamEnum team) {
        super(3, TILES, boardX, boardY, team);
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
}
