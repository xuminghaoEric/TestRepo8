import java.awt.Rectangle;
import java.util.Random;

public class Food {
    private int x, y;
    private static final int FOOD_SIZE = 20;
    private Random random;
    
    public Food(int gameWidth, int gameHeight) {
        random = new Random();
        regenerate(gameWidth, gameHeight);
    }
    
    public void regenerate(int gameWidth, int gameHeight) {
        this.x = random.nextInt(gameWidth / FOOD_SIZE) * FOOD_SIZE;
        this.y = random.nextInt(gameHeight / FOOD_SIZE) * FOOD_SIZE;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public static int getFoodSize() {
        return FOOD_SIZE;
    }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, FOOD_SIZE, FOOD_SIZE);
    }
}
