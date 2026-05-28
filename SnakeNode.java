import java.awt.Rectangle;

public class SnakeNode {
    private int x, y;
    private static final int NODE_SIZE = 20;
    
    public SnakeNode(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public static int getNodeSize() {
        return NODE_SIZE;
    }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, NODE_SIZE, NODE_SIZE);
    }
}
