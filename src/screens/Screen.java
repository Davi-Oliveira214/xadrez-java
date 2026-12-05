package screens;

import javax.swing.*;
import java.awt.*;

public class Screen extends JFrame {
    public Screen() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setBackground(Color.lightGray);

        Board board = new Board();
        this.add(board);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}
