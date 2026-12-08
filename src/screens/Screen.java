package screens;

import javax.swing.*;
import java.awt.*;

public class Screen extends JFrame {
    public Screen() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setBackground(Color.lightGray);

        Board board = new Board(this);
        this.add(board);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public void reloadScreen() {
        getContentPane().removeAll();
        getContentPane().add(new Board(this));
        revalidate();
        repaint();
    }
}
