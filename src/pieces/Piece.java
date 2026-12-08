package pieces;

import enums.TeamEnum;
import screens.Board;

import java.awt.*;
import java.util.List;

import static utils.SizesGame.TILES;
import static utils.SizesGame.TILE_SCALE;

public sealed abstract class Piece permits Pawn, Tower, Bishop, Horse, Queen, King {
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
     * Verifica se um índice está dentro dos limites do tabuleiro.
     *
     * @param number índice a ser validado
     * @return true se o valor estiver entre 0 (inclusive) e TILES (exclusive)
     */
    protected boolean verifyNumber(int number) {
        return (number >= 0) && (number < TILES);
    }

    /**
     * Verifica se a posição informada está vazia.
     *
     * @param board tabuleiro do jogo
     * @param x     coordenada X
     * @param y     coordenada Y
     * @return true se não houver nenhuma peça na posição
     */
    protected boolean verifyBoardIsNull(Piece[][] board, int x, int y) {
        return board[x][y] == null;
    }

    /**
     * Verifica se a peça localizada na posição informada
     * pertence ao time adversário.
     *
     * @param board tabuleiro do jogo
     * @param x     coordenada X
     * @param y     coordenada Y
     * @return true se a peça for do time oponente
     */
    protected boolean isOpponentPiece(Piece[][] board, int x, int y) {
        return board[x][y].getTEAM() != this.getTEAM();
    }

    /**
     * Move a peça para a posição informada e atualiza
     * suas coordenadas no tabuleiro.
     *
     * @param board tabuleiro do jogo
     * @param move  posição de destino
     */
    protected void movePiece(Piece[][] board, Point move) {
        board[this.getBoardX()][this.getBoardY()] = null;

        this.setBoardX(move.x);
        this.setBoardY(move.y);

        if (checkMate(board[move.x][move.y])) Board.gameOver = true;

        board[move.x][move.y] = this;
    }

    public boolean checkMate(Piece piece) {
        return piece instanceof King;
    }

    /**
     * Tenta mover a peça para a posição informada.
     *
     * @param board tabuleiro do jogo
     * @param newX  coordenada X de destino
     * @param newY  coordenada Y de destino
     * @return true se o movimento for válido e realizado
     */
    public boolean move(Piece[][] board, int newX, int newY) {
        for (Point move : moves(board)) {
            if (this.verifyNumber(move.x) && newX == move.x && newY == move.y) {
                this.movePiece(board, move);

                return true;
            }
        }

        return false;
    }

    /**
     * Adiciona movimentos lineares em uma direção até
     * encontrar o limite do tabuleiro ou outra peça.
     * Utilizado por Torre e Bispo.
     *
     * @param board tabuleiro do jogo
     * @param moves lista de movimentos válidos
     * @param newX  incremento da coordenada X
     * @param newY  incremento da coordenada Y
     */
    protected void addLinearMoves(Piece[][] board, List<Point> moves, int newX, int newY) {
        int x = this.getBoardX() + newX;
        int y = this.getBoardY() + newY;

        while (x >= 0 && x < TILES && y >= 0 && y < TILES) {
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
        return (int) (TILE_SCALE / 1.2);
    }
}