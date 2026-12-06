package screens;

import enums.TeamEnum;
import pieces.Pawn;
import pieces.Piece;
import utils.Generations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static utils.SizesGame.DIMENSION;
import static utils.SizesGame.TILE_SCALE;

public class Board extends JPanel {
    private final Piece[][] board = new Piece[8][8];
    private boolean click = false;
    private int mousePositionX = 0;
    private int mousePositionY = 0;
    private TeamEnum teamOn = TeamEnum.FIRST;

    public Board() {
        this.setPreferredSize(DIMENSION);

        Generations.forEachTile((x, y) -> {
            if (y == 1 || y == 6) board[x][y] = new Pawn(x, y, y == 1 ? TeamEnum.SECOND : TeamEnum.FIRST);
        });

        final Piece[] piece = {null};
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();

                mousePositionX = mouseX / TILE_SCALE;
                mousePositionY = mouseY / TILE_SCALE;

                if (board[mousePositionX][mousePositionY] != null && board[mousePositionX][mousePositionY].getTEAM() == teamOn) {
                    piece[0] = board[mousePositionX][mousePositionY];
                    click = !click;
                }

                if (piece[0] != null && click) {
                    if (piece[0].eat(board, mousePositionX, mousePositionY) || piece[0][0].mover(board, mousePositionY)) {
                        teamOn = teamOn == TeamEnum.FIRST ? TeamEnum.SECOND : TeamEnum.FIRST;
                        click = !click;
                    }
                }

                repaint();
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        Generations.generationBlocks(g2d);

        Generations.generationPieces(g2d, board);

        var nullAndTeam = this.board[mousePositionX][mousePositionY] != null && this.board[mousePositionX][mousePositionY].getTEAM() == teamOn;
        if (click && nullAndTeam) {
            for (Point moves : this.board[mousePositionX][mousePositionY].moves(this.board)) {
                int centralX = ((TILE_SCALE / 4) + (TILE_SCALE * moves.x));
                int centralY = ((TILE_SCALE / 4) + (TILE_SCALE * moves.y));

                g2d.setColor(Color.GRAY);
                g2d.fillOval(centralX, centralY, (TILE_SCALE / 2), (TILE_SCALE / 2));
            }
        }
    }
}
