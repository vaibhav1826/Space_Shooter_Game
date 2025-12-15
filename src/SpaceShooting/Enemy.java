package SpaceShooting;

import java.awt.*;

public class Enemy {
    private int x, y;
    private int width, height;
    private int speed;
    private int type;
    private int health;
    private int points;
    private Color color;
    private int animationFrame;
    
    public Enemy(int x, int y, int type) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.animationFrame = 0;
        
        // Different enemy types
        switch (type) {
            case 0: // Basic enemy
                this.width = 30;
                this.height = 30;
                this.speed = 2;
                this.health = 1;
                this.points = 10;
                this.color = Color.RED;
                break;
            case 1: // Fast enemy
                this.width = 25;
                this.height = 25;
                this.speed = 4;
                this.health = 1;
                this.points = 20;
                this.color = Color.ORANGE;
                break;
            case 2: // Strong enemy
                this.width = 40;
                this.height = 40;
                this.speed = 1;
                this.health = 3;
                this.points = 50;
                this.color = Color.MAGENTA;
                break;
        }
    }
    
    public void update() {
        y += speed;
        animationFrame++;
        
        // Add some movement patterns
        if (type == 1) { // Fast enemy zigzag
            x += (int) (Math.sin(animationFrame * 0.1) * 2);
        } else if (type == 2) { // Strong enemy slow side movement
            x += (int) (Math.sin(animationFrame * 0.05) * 1);
        }
        
        // Keep enemies on screen
        if (x < 0) x = 0;
        if (x > SpaceShooterGame.WINDOW_WIDTH - width) {
            x = SpaceShooterGame.WINDOW_WIDTH - width;
        }
    }
    
    public void draw(Graphics2D g2d) {
        // Create pulsing effect
        float alpha = 0.8f + 0.2f * (float) Math.sin(animationFrame * 0.1);
        Color drawColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), 
                                   (int) (255 * alpha));
        
        // Draw enemy body with gradient
        GradientPaint gradient = new GradientPaint(x, y, drawColor.brighter(), 
                                                  x + width, y + height, drawColor.darker());
        g2d.setPaint(gradient);
        
        if (type == 0) { // Basic enemy - diamond shape
            int[] xPoints = {x + width/2, x + width, x + width/2, x};
            int[] yPoints = {y, y + height/2, y + height, y + height/2};
            g2d.fillPolygon(xPoints, yPoints, 4);
            
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(1));
            g2d.drawPolygon(xPoints, yPoints, 4);
            
        } else if (type == 1) { // Fast enemy - triangle
            int[] xPoints = {x + width/2, x, x + width};
            int[] yPoints = {y + height, y, y};
            g2d.fillPolygon(xPoints, yPoints, 3);
            
            g2d.setColor(Color.WHITE);
            g2d.drawPolygon(xPoints, yPoints, 3);
            
        } else if (type == 2) { // Strong enemy - hexagon
            int[] xPoints = new int[6];
            int[] yPoints = new int[6];
            for (int i = 0; i < 6; i++) {
                double angle = i * Math.PI / 3;
                xPoints[i] = (int) (x + width/2 + Math.cos(angle) * width/2);
                yPoints[i] = (int) (y + height/2 + Math.sin(angle) * height/2);
            }
            g2d.fillPolygon(xPoints, yPoints, 6);
            
            g2d.setColor(Color.WHITE);
            g2d.drawPolygon(xPoints, yPoints, 6);
        }
        
        // Draw health indicator for strong enemies
        if (type == 2 && health > 1) {
            g2d.setColor(Color.GREEN);
            int healthBarWidth = width;
            int healthBarHeight = 4;
            int healthWidth = (healthBarWidth * health) / 3;
            g2d.fillRect(x, y - 8, healthWidth, healthBarHeight);
            
            g2d.setColor(Color.WHITE);
            g2d.drawRect(x, y - 8, healthBarWidth, healthBarHeight);
        }
        
        // Engine glow
        g2d.setColor(new Color(255, 255, 0, 100));
        g2d.fillOval(x + width/2 - 3, y + height, 6, 8);
    }
    
    public boolean collidesWith(Player player) {
        return x < player.getX() + player.getWidth() &&
               x + width > player.getX() &&
               y < player.getY() + player.getHeight() &&
               y + height > player.getY();
    }
    
    public void takeDamage(int damage) {
        health -= damage;
    }
    
    public boolean isDestroyed() {
        return health <= 0;
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getPoints() { return points; }
    public int getHealth() { return health; }
}