package taser.Others;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DinosaurGame extends JFrame implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 300;
    private static final int GROUND_HEIGHT = 20;

    private int dinoX, dinoY;
    private int dinoSpeedX, dinoSpeedY;
    private boolean jumping;

    private List<Obstacle> obstacles;
    private Timer timer;

    public DinosaurGame() {
        setTitle("Dinosaur Game");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        dinoX = 50;
        dinoY = HEIGHT - GROUND_HEIGHT - 30;
        dinoSpeedX = 0;
        dinoSpeedY = 0;
        jumping = false;

        obstacles = new ArrayList<>();

        timer = new Timer(10, this);
        timer.start();

        addKeyListener(this);
        setFocusable(true);
        generateObstacle();
    }

    private void generateObstacle() {
        int obstacleWidth = 30;
        int obstacleHeight = 30;
        int obstacleX = WIDTH;
        int obstacleY = HEIGHT - GROUND_HEIGHT - obstacleHeight;

        obstacles.add(new Obstacle(obstacleX, obstacleY, obstacleWidth, obstacleHeight));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        moveDinosaur();
        moveObstacles();
        checkCollisions();
        repaint();
    }

    private void moveDinosaur() {
        if (jumping) {
            dinoY -= dinoSpeedY;
            dinoSpeedY--;

            if (dinoY >= HEIGHT - GROUND_HEIGHT - 30) {
                dinoY = HEIGHT - GROUND_HEIGHT - 30;
                jumping = false;
            }
        }

        dinoX += dinoSpeedX;

        if (dinoX < 0) {
            dinoX = 0;
        }

        if (dinoX > WIDTH - 30) {
            dinoX = WIDTH - 30;
        }
    }

    private void moveObstacles() {
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        if (Math.random() < 0.01) {
            generateObstacle();
        }

        obstacles.removeIf(obstacle -> obstacle.getX() + obstacle.getWidth() < 0);
    }

    private void checkCollisions() {
        Rectangle dinoRect = new Rectangle(dinoX, dinoY, 30, 30);

        for (Obstacle obstacle : obstacles) {
            Rectangle obstacleRect = obstacle.getBounds();

            if (dinoRect.intersects(obstacleRect)) {
                gameOver();
            }
        }
    }

    private void gameOver() {
        timer.stop();
        JOptionPane.showMessageDialog(this, "¡Juego terminado!");
        dispose();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_SPACE && !jumping) {
            jumping = true;
            dinoSpeedY = 15;
        }

        if (key == KeyEvent.VK_LEFT) {
            dinoSpeedX = -5;
        }

        if (key == KeyEvent.VK_RIGHT) {
            dinoSpeedX = 5;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
            dinoSpeedX = 0;
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.BLACK);
        g.fillRect(dinoX, dinoY, 30, 30);

        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.RED);
            g.fillRect(obstacle.getX(), obstacle.getY(), obstacle.getWidth(), obstacle.getHeight());
        }

        Toolkit.getDefaultToolkit().sync();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DinosaurGame game = new DinosaurGame();
            game.setVisible(true);
        });
    }

    private class Obstacle {

        private int x, y, width, height;

        public Obstacle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void move() {
            x -= 5;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }
}
