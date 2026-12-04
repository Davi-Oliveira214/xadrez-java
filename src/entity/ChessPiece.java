package entity;

import interfaces.Chess;

public class ChessPiece extends Chess {
    public ChessPiece(int HOMES, int points, int boardX, int boardY, TeamEnum teamEnum) {
        super(HOMES, points, boardX, boardY, teamEnum);
    }
}
