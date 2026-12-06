package pieces;

import enums.TeamEnum;
import utils.SizesGame;

import java.awt.*;
import java.util.List;

public sealed abstract class Piece permits Pawn {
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
        return board[x][y] == null;
    }

    /**
     * Verifica qual time é a direção
     */
    protected int verifyDirectionTeam() {
        return this.getTEAM() == TeamEnum.FIRST ? -this.getHOMES() : this.getHOMES();
    }

    public abstract List<Point> moves(Piece[][] board);

    public abstract boolean mover(Piece[][] board, int newClick);

    public abstract boolean eat(Piece[][] board, int newX, int newY);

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