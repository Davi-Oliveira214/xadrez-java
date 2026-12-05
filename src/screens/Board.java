package screens;

import enums.TeamEnum;
import pieces.Pawn;
import pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static utils.SizesGame.*;

public class Board extends JPanel {
    private final Piece[][] board = new Piece[8][8];
    private boolean click = false;
    private int mousePositionX = 0;
    private int mousePositionY = 0;
    private TeamEnum teamOn = TeamEnum.WHITE;

    public Board() {
        this.setPreferredSize(DIMENSION);

        for (int x = 0; x < TILES; x++) {
            for (int y = 0; y < TILES; y++) {
                if (y == 1 || y == 6) board[x][y] = new Pawn(x, y, y == 1 ? TeamEnum.BLACK : TeamEnum.WHITE);
            }
        }

        Piece[] piece = new Piece[1];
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
                    if (piece[0].eat(board, mousePositionX, mousePositionY) || piece[0].mover(board, mousePositionY)) {
                        teamOn = teamOn == TeamEnum.WHITE ? TeamEnum.BLACK : TeamEnum.WHITE;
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

        g2d.setColor(Color.BLUE);
        for (int y = 0; y < TILES; y++) {
            for (int x = 0; x < TILES; x++) {
                g2d.drawRect((x * TILE_SCALE), (y * TILE_SCALE), TILE_SCALE, TILE_SCALE);
            }
        }

        for (int x = 0; x < TILES; x++) {
            for (int y = 0; y < TILES; y++) {
                if (this.board[x][y] != null) {
                    Piece piece = this.board[x][y];

                    int centralX = ((TILE_SCALE - piece.getSize()) / 2) + (TILE_SCALE * piece.getBoardX());
                    int centralY = ((TILE_SCALE - piece.getSize()) / 2) + (TILE_SCALE * piece.getBoardY());

                    g2d.setColor((piece.getTEAM() == TeamEnum.BLACK ? Color.BLACK : Color.WHITE));
                    g2d.fillRect(centralX, centralY, piece.getSize(), piece.getSize());
                }
            }
        }

        var nullAndTeam = board[mousePositionX][mousePositionY] != null && board[mousePositionX][mousePositionY].getTEAM() == teamOn;
        if (click && nullAndTeam) {
            for (Point moves : board[mousePositionX][mousePositionY].moves(board)) {
                int centralX = ((TILE_SCALE / 4) + (TILE_SCALE * moves.x));
                int centralY = ((TILE_SCALE / 4) + (TILE_SCALE * moves.y));

                g2d.setColor(Color.RED);
                g2d.fillOval(centralX, centralY, (TILE_SCALE / 2), (TILE_SCALE / 2));
            }
        }
    }
}
