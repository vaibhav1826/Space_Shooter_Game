package SpaceShooting;

import java.awt.*;

public class Bullet {
    private int x, y;
    private int width, height;
    private int speed;
    private boolean isPlayerBullet;
    private Color color;
    private int trail;
    
    public Bullet(int x, int y, boolean isPlayerBullet) {
        this.x = x;
        this.y = y;
        this.width = 4;
        this.height = 12;
        this.isPlayerBullet = isPlayerBullet;
        this.trail = 0;
        
        if (isPlayerBullet) {
            this.speed = -8;
            this.color = Color.CYAN;
        } else {
            this.speed = 6;
            this.color = Color.RED;
        }
    }
    
    public void update() {
        y += speed;
        trail++;
    }
    
    public void draw(Graphics2D g2d) {
        // Draw bullet with glow effect
        g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 100));
        g2d.fillOval(x - 2, y - 2, width + 4, height + 4);
        
        g2d.setColor(color);
        g2d.fillOval(x, y, width, height);
        
        // Draw bright center
        g2d.setColor(Color.WHITE);
        g2d.fillOval(x + 1, y + 2, width - 2, height - 4);
        
        // Draw trail effect
        if (trail > 0) {
            for (int i = 1; i <= Math.min(trail, 5); i++) {
                int trailY = y + (speed > 0 ? -i * 3 : i * 3);
                int alpha = 255 - (i * 50);
                if (alpha > 0) {
                    g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha));
                    g2d.fillOval(x, trailY, width, height / 2);
                }
            }
        }
    }
    
    public boolean collidesWith(Enemy enemy) {
        return x < enemy.getX() + enemy.getWidth() &&
               x + width > enemy.getX() &&
               y < enemy.getY() + enemy.getHeight() &&
               y + height > enemy.getY();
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
    public boolean isPlayerBullet() { return isPlayerBullet; }
}