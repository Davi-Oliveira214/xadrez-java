package screens;

import entity.ChessPiece;
import entity.TeamEnum;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static utils.SizesGame.*;

public class Board extends JPanel {
    ChessPiece[][] board = new ChessPiece[8][8];

    public Board() {
        this.setPreferredSize(DIMENSION);

        for (int i = 0; i < 8; i++) {
            for (int l = 0; l < 8; l++) {
                if (l < 2) board[i][l] = new ChessPiece(1, 10, i, l, TeamEnum.BLACK);
                else if (l > 5) board[i][l] = new ChessPiece(1, 10, i, l, TeamEnum.WHITE);
            }
        }

        this.setBackground(Color.lightGray);
        final ChessPiece[] selectedPiece = new ChessPiece[1];

        this.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();

                int positionX = mouseX / TILE_SCALE;
                int positionY = mouseY / TILE_SCALE;

                if (positionX < 0 || positionX >= 8 || positionY < 0 || positionY >= 8) {
                    return;
                }

                ChessPiece clickedPiece = board[positionX][positionY];

                if (clickedPiece != null) {
                    selectedPiece[0] = clickedPiece;

                    if (mouseX >= clickedPiece.getMinX()
                            && mouseX <= clickedPiece.getMaxX()
                            && mouseY >= clickedPiece.getMinY()
                            && mouseY <= clickedPiece.getMaxY()) {

                        clickedPiece.setVisibleRange(!clickedPiece.isVisibleRange());
                    }
                }

                if (selectedPiece[0] != null && selectedPiece[0].isVisibleRange()) {
                    Rectangle circle = selectedPiece[0].getCircle();

                    if (circle.contains(mouseX, mouseY)) {
                        int oldX = selectedPiece[0].getBoardX();
                        int oldY = selectedPiece[0].getBoardY();

                        board[oldX][oldY] = null;

                        selectedPiece[0].stepsWalkVertical();

                        int newX = selectedPiece[0].getBoardX();
                        int newY = selectedPiece[0].getBoardY();

                        board[newX][newY] = selectedPiece[0];

                        selectedPiece[0].setVisibleRange(false);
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

        for (int i = 0; i < TILES; i++) {
            for (int l = 0; l < TILES; l++) {
                g2d.setColor(Color.BLUE);
                g2d.drawRect((i * TILE_SCALE), (l * TILE_SCALE), TILE_SCALE, TILE_SCALE);
            }
        }

        generatePiece(g2d);
    }

    private void generatePiece(Graphics2D g2d) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                ChessPiece chessPiece = board[x][y];

                if (chessPiece == null)
                    continue;

                g2d.setColor(chessPiece.getTeam() == TeamEnum.BLACK ? Color.BLACK : Color.WHITE);

                g2d.fillRect(chessPiece.getMinX(), chessPiece.getMinY(), chessPiece.getWidth(), chessPiece.getHeight());

                if (chessPiece.isVisibleRange()) {

                    Rectangle circle = chessPiece.getCircle();

                    g2d.setColor(Color.GRAY);

                    g2d.fillOval(circle.x, circle.y, circle.width, circle.height);
                }
            }
        }
    }
}
