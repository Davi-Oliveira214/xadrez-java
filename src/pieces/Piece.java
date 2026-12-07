package pieces;

import enums.TeamEnum;
import utils.SizesGame;

import java.awt.*;
import java.util.List;

public sealed abstract class Piece permits Pawn, Tower, Bishop, Horse {
    private int boardX;
    private int boardY;

    private final int POINTS;
    private final int HOMES;
    private final TeamEnum TEAM;

    public Piece(final int POINTS, final int HOMES, int boardX, int boardY, final TeamEnum team) {
        this.POINTS = POINTS;
        this.HOMES = HOMES;
        this.boardY = boardY;
        this.boardX = boardX;
        this.TEAM = team;
    }

    /**
     * Verifica se o número é maior que ou igual a 0 e menor que o máximo de TIJOLOS (TILES)
     */
    protected boolean verifyNumber(int number) {
        return (number >= 0) && (number < SizesGame.TILES);
    }

    /**
     * Verifica se a posição do X e Y do tabuleiro é vazia (null)
     */
    protected boolean verifyBoardIsNull(Piece[][] board, int x, int y) {
        return board[x][y] == null || board[x][y].getTEAM() != this.getTEAM();
    }

    /**
     * Verifica qual time é a direção
     */
    protected int verifyDirectionTeam() {
        return this.getTEAM() == TeamEnum.FIRST ? -this.getHOMES() : this.getHOMES();
    }

    protected void tradePiece(Piece[][] board, Point move) {
        int oldX = this.getBoardX();
        int oldY = this.getBoardY();

        board[move.x][move.y] = board[oldX][oldY];
        board[oldX][oldY] = null;

        board[move.x][move.y].setBoardX(move.x);
        board[move.x][move.y].setBoardY(move.y);
    }

    protected void addLinearMoves(Piece[][] board, List<Point> moves, int newX, int newY) {
        int x = this.getBoardX() + newX;
        int y = this.getBoardY() + newY;

        while (x >= 0 && x < 8 && y >= 0 && y < 8) {
            if (board[x][y] == null) {
                moves.add(new Point(x, y));
            } else {
                if (board[x][y].getTEAM() != this.getTEAM()) {
                    moves.add(new Point(x, y));
                }

                break;
            }

            x += newX;
            y += newY;
        }
    }

    public abstract List<Point> moves(Piece[][] board);

    public abstract boolean move(Piece[][] board, int newX, int newY);

    public int getBoardX() {
        return boardX;
    }

    public void setBoardX(int boardX) {
        this.boardX = boardX;
    }

    public int getBoardY() {
        return boardY;
    }

    public void setBoardY(int boardY) {
        this.boardY = boardY;
    }

    public int getPOINTS() {
        return POINTS;
    }

    public int getHOMES() {
        return HOMES;
    }

    public TeamEnum getTEAM() {
        return TEAM;
    }

    public int getSize() {
        return (int) (SizesGame.TILE_SCALE / 1.2);
    }
}