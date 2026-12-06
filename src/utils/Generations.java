package utils;

import enums.TeamEnum;
import pieces.Piece;

import java.awt.*;
import java.util.function.BiConsumer;

import static utils.SizesGame.TILES;
import static utils.SizesGame.TILE_SCALE;

public class Generations {
    public static void generationBlocks(Graphics2D g2d) {
        forEachTile((x, y) -> {
            var boardColor = (x + y) % 2 == 0;
            g2d.setColor(boardColor ? Color.LIGHT_GRAY : Color.DARK_GRAY);
            g2d.fillRect((x * TILE_SCALE), (y * TILE_SCALE), TILE_SCALE, TILE_SCALE);
        });

        forEachTile((x, y) -> {
            g2d.setColor(Color.WHITE);
            g2d.drawRect((x * TILE_SCALE), (y * TILE_SCALE), TILE_SCALE, TILE_SCALE);
        });
    }

    public static void generationPieces(Graphics2D g2d, Piece[][] board) {
        forEachTile((x, y) -> {
            if (board[x][y] != null) {
                Piece piece = board[x][y];

                int centralX = (int) ((TILE_SCALE - piece.getSize()) / 1.6) + (TILE_SCALE * piece.getBoardX());
                int centralY = (int) ((TILE_SCALE - piece.getSize()) / 1.6) + (TILE_SCALE * piece.getBoardY());

                g2d.setColor((piece.getTEAM() == TeamEnum.SECOND ? Color.BLACK : Color.WHITE));
                g2d.fillRect(centralX, centralY, piece.getSize(), piece.getSize());
            }
        });
    }

    public static void generationMoves(Graphics2D g2d, Piece[][] board, int positionX, int positionY, Piece piece, TeamEnum teamOn) {
        var nullAndTeam = board[positionX][positionY] != null && board[positionX][positionY].getTEAM() == teamOn;

        if (piece != null && nullAndTeam) {
            for (Point moves : board[positionX][positionY].moves(board)) {
                int centralX = ((TILE_SCALE / 4) + (TILE_SCALE * moves.x));
                int centralY = ((TILE_SCALE / 4) + (TILE_SCALE * moves.y));

                g2d.setColor(Color.GRAY);
                g2d.fillOval(centralX, centralY, (TILE_SCALE / 2), (TILE_SCALE / 2));
            }
        }
    }

    public static void forEachTile(BiConsumer<Integer, Integer> action) {
        for (int x = 0; x < TILES; x++) {
            for (int y = 0; y < TILES; y++) {
                action.accept(x, y);
            }
        }
    }
}