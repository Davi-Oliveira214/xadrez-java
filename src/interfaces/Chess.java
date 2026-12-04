package interfaces;

import entity.TeamEnum;

import java.awt.*;

import static utils.SizesGame.TILE_SCALE;

public abstract class Chess {
    private final int HOMES;
    private final int POINTS;

    private int boardX;
    private int boardY;

    private final double SUBTRACTION = 1.2;

    private boolean visibleRange = false;

    private final TeamEnum team;

    public Chess(int HOMES, int points, int boardX, int boardY, TeamEnum teamEnum) {
        this.HOMES = HOMES;
        this.POINTS = points;
        this.boardX = boardX;
        this.boardY = boardY;
        this.team = teamEnum;
    }

    public int getHOMES() {
        return HOMES;
    }

    public int getPOINTS() {
        return POINTS;
    }

    public TeamEnum getTeam() {
        return team;
    }

    public int getWidth() {
        return (int) (TILE_SCALE / SUBTRACTION);
    }

    public int getHeight() {
        return (int) (TILE_SCALE / SUBTRACTION);
    }

    public void stepsWalkVertical() {
        if (team == TeamEnum.BLACK) boardY += HOMES;
        else boardY -= HOMES;
    }

    public void stepsWalkHorizontal() {
        if (team == TeamEnum.BLACK) boardX += HOMES;
        else boardX -= HOMES;
    }

    public int getBoardX() {
        return boardX;
    }

    public int getBoardY() {
        return boardY;
    }

    public int getMinX() {
        return ((TILE_SCALE - getWidth()) / 2) + (TILE_SCALE * boardX);
    }

    public int getMaxX() {
        return getMinX() + getWidth();
    }

    public int getMinY() {
        return ((TILE_SCALE - getHeight()) / 2) + (TILE_SCALE * boardY);
    }

    public int getMaxY() {
        return getMinY() + getHeight();
    }

    public int getMinNextPosition() {
        int nextY = team == TeamEnum.BLACK ? boardY + HOMES : boardY - HOMES;
        return ((TILE_SCALE - getHeight()) / 2) + (TILE_SCALE * (nextY)) + (getHeight() / 3);
    }

    public int getMaxNextPosition() {
        return getMinNextPosition() + getHeight() / 2;
    }

    public boolean isVisibleRange() {
        return visibleRange;
    }

    public void setVisibleRange(boolean visibleRange) {
        this.visibleRange = visibleRange;
    }

    public Rectangle getCircle() {
        int x = getMinX() + (getWidth() / 4);

        int y = this.getMinNextPosition();

        int width = getWidth() / 2;
        int height = getHeight() / 2;

        return new Rectangle(x, y, width, height);
    }
}