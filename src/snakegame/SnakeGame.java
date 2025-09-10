
package snakegame;

import javax.swing.*;

public class SnakeGame extends JFrame {

     public SnakeGame() {
        GamePanel gamePanel = new GamePanel();
        this.add(gamePanel);
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        new SnakeGame().setVisible(true);
    }
    
}
