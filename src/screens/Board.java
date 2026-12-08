package screens;

import enums.TeamEnum;
import pieces.*;
import utils.Generations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static utils.SizesGame.DIMENSION;
import static utils.SizesGame.TILE_SCALE;

public class Board extends JPanel {
    private final Piece[][] board = new Piece[8][8];
    private Piece selectPiece = null;
    private int mousePositionX = 0;
    private int mousePositionY = 0;
    private TeamEnum teamOn = TeamEnum.FIRST;
    public static boolean gameOver;

    public Board(Screen screen) {
        this.setPreferredSize(DIMENSION);
        gameOver = false;

        Generations.forEachTile((x, y) -> {
            if (y == 1) board[x][y] = new Pawn(x, y, TeamEnum.SECOND);
            if (y == 6) board[x][y] = new Pawn(x, y, TeamEnum.FIRST);

            if (y == 0 || y == 7) {
                TeamEnum team = y == 0 ? TeamEnum.SECOND : TeamEnum.FIRST;

                if (x == 0 || x == 7) board[x][y] = new Tower(x, y, team);
                else if (x == 1 || x == 6) board[x][y] = new Horse(x, y, team);
                else if (x == 2 || x == 5) board[x][y] = new Bishop(x, y, team);
                else if (x == 3) board[x][y] = new Queen(x, y, team);
                else if (x == 4) board[x][y] = new King(x, y, team);
            }
        });

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();

                mousePositionX = mouseX / TILE_SCALE;
                mousePositionY = mouseY / TILE_SCALE;

                if (verifyPiece(board[mousePositionX][mousePositionY], teamOn)) {
                    selectPiece = board[mousePositionX][mousePositionY];
                }

                if (selectPiece != null) {
                    if (selectPiece.move(board, mousePositionX, mousePositionY)) {
                        teamOn = teamOn == TeamEnum.FIRST ? TeamEnum.SECOND : TeamEnum.FIRST;
                        selectPiece = null;
                    }
                }

                if (gameOver) screen.reloadScreen();

                repaint();
            }
        });
    }

    private boolean verifyPiece(Piece piece, TeamEnum teamOn) {
        return piece != null && piece.getTEAM() == teamOn;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        Generations.generationBlocks(g2d);

        Generations.generationPieces(g2d, board);

        Generations.generationMoves(g2d, this.board, this.mousePositionX, this.mousePositionY, this.selectPiece, this.teamOn);
    }
}
