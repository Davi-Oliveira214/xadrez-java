package pieces;

import enums.TeamEnum;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class Horse extends Piece {
    private final int[][] offsets = {
            {-2, -1}, {-2, 1},
            {2, -1}, {2, 1},
            {-1, -2}, {-1, 2},
            {1, -2}, {1, 2}
    };

    public Horse(int boardX, int boardY, TeamEnum team) {
        super(3, 3, boardX, boardY, team);
    }

    @Override
    public List<Point> moves(Piece[][] board) {
        List<Point> moves = new ArrayList<>();

        int x = this.getBoardX();
        int y = this.getBoardY();

        for (int[] offset : offsets) {
            int realX = x + offset[0];
            int realY = y + offset[1];

            if (this.verifyNumber(realX) && this.verifyNumber(realY) && this.verifyBoardIsNull(board, realX, realY))
                moves.add(new Point(realX, realY));
        }

        return moves;
    }

    @Override
    protected boolean verifyBoardIsNull(Piece[][] board, int x, int y) {
        return board[x][y] == null || board[x][y].getTEAM() != this.getTEAM();
    }
}
