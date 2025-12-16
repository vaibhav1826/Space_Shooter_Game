package spaceshooting;

import java.awt.*;

public class EnemyBullet {
    private int x, y;
    private int width, height;
    private int speed;
    private Color color;
    private int animationFrame;
    
    public EnemyBullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 6;
        this.height = 10;
        this.speed = 4;
        this.color = Color.RED;
        this.animationFrame = 0;
    }
    
    public void update() {
        y += speed;
        animationFrame++;
    }
    
    public void draw(Graphics2D g2d) {
        // Pulsing effect
        float intensity = 0.7f + 0.3f * (float) Math.sin(animationFrame * 0.3);
        Color drawColor = new Color((int) (color.getRed() * intensity), 
                                   (int) (color.getGreen() * intensity), 
                                   (int) (color.getBlue() * intensity));
        
        // Draw outer glow
        g2d.setColor(new Color(255, 0, 0, 80));
        g2d.fillOval(x - 2, y - 2, width + 4, height + 4);
        
        // Draw bullet body
        g2d.setColor(drawColor);
        g2d.fillOval(x, y, width, height);
        
        // Draw bright center
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(x + 1, y + 1, width - 2, height - 2);
        
        // Draw core
        g2d.setColor(Color.WHITE);
        g2d.fillOval(x + 2, y + 2, width - 4, height - 4);
    }
    
    public boolean collidesWith(Player player) {
        return x < player.getX() + player.getWidth() &&
               x + width > player.getX() &&
               y < player.getY() + player.getHeight() &&
               y + height > player.getY();
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}