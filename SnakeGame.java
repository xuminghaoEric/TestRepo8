import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

public class SnakeGame extends JFrame implements ActionListener, KeyListener {
    private static final int GAME_WIDTH = 600;
    private static final int GAME_HEIGHT = 600;
    private static final int GAME_DELAY = 100;
    
    private ArrayList<SnakeNode> snake;
    private Food food;
    private Timer timer;
    private int direction;
    private boolean gameRunning;
    private int score;
    private Random random;
    
    public SnakeGame() {
        setTitle("贪吃蛇游戏");
        setSize(GAME_WIDTH + 20, GAME_HEIGHT + 50);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        random = new Random();
        snake = new ArrayList<>();
        food = new Food(GAME_WIDTH, GAME_HEIGHT);
        
        initGame();
        
        addKeyListener(this);
        setFocusable(true);
        
        timer = new Timer(GAME_DELAY, this);
        
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGame(g);
            }
        };
        panel.setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        panel.setBackground(Color.BLACK);
        add(panel);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
        timer.start();
    }
    
    private void initGame() {
        snake.clear();
        int startX = GAME_WIDTH / 2 / 20 * 20;
        int startY = GAME_HEIGHT / 2 / 20 * 20;
        
        snake.add(new SnakeNode(startX, startY));
        snake.add(new SnakeNode(startX - 20, startY));
        snake.add(new SnakeNode(startX - 40, startY));
        
        direction = KeyEvent.VK_RIGHT;
        score = 0;
        gameRunning = true;
        
        food.regenerate(GAME_WIDTH, GAME_HEIGHT);
    }
    
    private void drawGame(Graphics g) {
        g.setColor(Color.GREEN);
        for (SnakeNode node : snake) {
            g.fillRect(node.getX() + 2, node.getY() + 2, 
                       SnakeNode.getNodeSize() - 4, SnakeNode.getNodeSize() - 4);
        }
        
        g.setColor(Color.RED);
        g.fillOval(food.getX() + 2, food.getY() + 2, 
                  Food.getFoodSize() - 4, Food.getFoodSize() - 4);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("得分: " + score, 10, 25);
        
        if (!gameRunning) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            String msg = "游戏结束! 按 R 重新开始";
            FontMetrics fm = g.getFontMetrics();
            g.drawString(msg, (GAME_WIDTH - fm.stringWidth(msg)) / 2, GAME_HEIGHT / 2);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            moveSnake();
            checkCollision();
            repaint();
        }
    }
    
    private void moveSnake() {
        SnakeNode head = snake.get(0);
        int newX = head.getX();
        int newY = head.getY();
        
        switch (direction) {
            case KeyEvent.VK_UP:
                newY -= SnakeNode.getNodeSize();
                break;
            case KeyEvent.VK_DOWN:
                newY += SnakeNode.getNodeSize();
                break;
            case KeyEvent.VK_LEFT:
                newX -= SnakeNode.getNodeSize();
                break;
            case KeyEvent.VK_RIGHT:
                newX += SnakeNode.getNodeSize();
                break;
        }
        
        SnakeNode newHead = new SnakeNode(newX, newY);
        snake.add(0, newHead);
        
        if (newHead.getBounds().intersects(food.getBounds())) {
            score += 10;
            food.regenerate(GAME_WIDTH, GAME_HEIGHT);
        } else {
            snake.remove(snake.size() - 1);
        }
    }
    
    private void checkCollision() {
        SnakeNode head = snake.get(0);
        
        if (head.getX() < 0 || head.getX() >= GAME_WIDTH ||
            head.getY() < 0 || head.getY() >= GAME_HEIGHT) {
            gameRunning = false;
            return;
        }
        
        for (int i = 1; i < snake.size(); i++) {
            if (head.getBounds().intersects(snake.get(i).getBounds())) {
                gameRunning = false;
                return;
            }
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (!gameRunning && key == KeyEvent.VK_R) {
            initGame();
            timer.start();
            repaint();
            return;
        }
        
        if ((key == KeyEvent.VK_UP || key == KeyEvent.VK_W) && direction != KeyEvent.VK_DOWN) {
            direction = KeyEvent.VK_UP;
        } else if ((key == KeyEvent.VK_DOWN || key == KeyEvent.VK_S) && direction != KeyEvent.VK_UP) {
            direction = KeyEvent.VK_DOWN;
        } else if ((key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) && direction != KeyEvent.VK_RIGHT) {
            direction = KeyEvent.VK_LEFT;
        } else if ((key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) && direction != KeyEvent.VK_LEFT) {
            direction = KeyEvent.VK_RIGHT;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnakeGame());
    }
}
