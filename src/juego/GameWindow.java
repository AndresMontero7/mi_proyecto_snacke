/* */
package juego;

/**
 *
 * @author Montero Lopez Andres Armando
 */
import javax.swing.*;//x//
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GameWindow extends JFrame {
    private GamePanel gamePanel;
    private String playerName;

    public GameWindow(String playerName) {
        this.playerName = playerName;
        setTitle("Juego Retro de la Culebrita");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        gamePanel = new GamePanel(this);
        add(gamePanel);

        Timer timer = new Timer(100, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gamePanel.move();
                gamePanel.repaint();
            }
        });
        timer.start();
    }

    public void showScoreboard(int score) {
        new Scoreboard(playerName, score).setVisible(true);
        dispose();
    }

    private class GamePanel extends JPanel implements KeyListener {
        private final int TILE_SIZE = 10;
        private ArrayList<Point> snake;
        private Point food;
        private String direction;
        private boolean gameOver;
        private int score;
        private GameWindow parent;

        public GamePanel(GameWindow parent) {
            this.parent = parent;
            setBackground(Color.BLACK);
            setFocusable(true);
            addKeyListener(this);
            snake = new ArrayList<>();
            snake.add(new Point(20, 20));
            direction = "RIGHT";
            score = 0;
            spawnFood();
        }

        public void move() {
            if (gameOver) return;

            Point head = snake.get(0);
            Point newHead = new Point(head.x, head.y);

            switch (direction) {
                case "UP": newHead.y -= 1; break;
                case "DOWN": newHead.y += 1; break;
                case "LEFT": newHead.x -= 1; break;
                case "RIGHT": newHead.x += 1; break;
            }

            if (newHead.equals(food)) {
                snake.add(0, newHead); // Comer la comida
                score += 10; // Incrementar el puntaje
                spawnFood();
            } else {
                snake.add(0, newHead);
                snake.remove(snake.size() - 1); // Mover la cola
            }

            if (newHead.x < 0 || newHead.x >= getWidth() / TILE_SIZE || newHead.y < 0 || newHead.y >= getHeight() / TILE_SIZE) {
                gameOver = true;
                parent.showScoreboard(score);
            }

            for (int i = 1; i < snake.size(); i++) {
                if (snake.get(i).equals(newHead)) {
                    gameOver = true;
                    parent.showScoreboard(score);
                    break;
                }
            }
        }

        public void spawnFood() {
            int maxX = getWidth() / TILE_SIZE;
            int maxY = getHeight() / TILE_SIZE;
            food = new Point((int) (Math.random() * maxX), (int) (Math.random() * maxY));
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.GREEN);
            for (Point p : snake) {
                g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            g.setColor(Color.RED);
            g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            g.setColor(Color.WHITE);
            g.drawString("Puntaje: " + score, 10, 10);

            if (gameOver) {
                g.setColor(Color.WHITE);
                g.drawString("Game Over", getWidth() / 2 - 30, getHeight() / 2 - 10);
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    if (!direction.equals("DOWN")) direction = "UP";
                    break;
                case KeyEvent.VK_DOWN:
                    if (!direction.equals("UP")) direction = "DOWN";
                    break;
                case KeyEvent.VK_LEFT:
                    if (!direction.equals("RIGHT")) direction = "LEFT";
                    break;
                case KeyEvent.VK_RIGHT:
                    if (!direction.equals("LEFT")) direction = "RIGHT";
                    break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {}
        @Override
        public void keyTyped(KeyEvent e) {}
    }

    public static void main(String[] args) {
        new GameWindow("Jugador").setVisible(true);
    }
}



