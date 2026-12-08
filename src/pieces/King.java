package pieces;

import enums.TeamEnum;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class King extends Piece {
    private final int[][] offsets = {
            {1, 1}, {1, -1},
            {-1, 1}, {-1, -1},
            {0, 1}, {0, -1},
            {1, 0}, {-1, 0}
    };

    public King(int boardX, int boardY, TeamEnum team) {
        super(0, 1, boardX, boardY, team);
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();

        int x = this.getBoardX();
        int y = this.getBoardY();

        for (int[] offset : this.offsets) {
            int realX = x + offset[0];
            int realY = y + offset[1];

            if (this.verifyNumber(realX) && this.verifyNumber(realY)) {
                if (this.verifyBoardIsNull(board, realX, realY)) {
                    moves.add(new Point(realX, realY));
                } else if (this.isOpponentPiece(board, realX, realY)) {
                    moves.add(new Point(realX, realY));
                }
            }
        }

        return moves;
    }
}