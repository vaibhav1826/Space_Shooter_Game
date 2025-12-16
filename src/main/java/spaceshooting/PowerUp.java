package spaceshooting;

import java.awt.*;
import java.util.Random;

public class PowerUp {
    private int x, y;
    private int width, height;
    private int speed;
    private int type;
    private Color color;
    private int animationFrame;
    private static Random random = new Random();
    
    public PowerUp(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 20;
        this.height = 20;
        this.speed = 2;
        this.type = random.nextInt(3);
        this.animationFrame = 0;
        
        // Different power-up types
        switch (type) {
            case 0: // Rapid Fire
                color = Color.RED;
                break;
            case 1: // Health
                color = Color.GREEN;
                break;
            case 2: // Extra Life
                color = Color.BLUE;
                break;
        }
    }
    
    public void update() {
        y += speed;
        animationFrame++;
    }
    
    public void draw(Graphics2D g2d) {
        // Rotating and pulsing effect
        float scale = 0.8f + 0.2f * (float) Math.sin(animationFrame * 0.1);
        float rotation = animationFrame * 0.05f;
        
        int drawWidth = (int) (width * scale);
        int drawHeight = (int) (height * scale);
        int drawX = x + (width - drawWidth) / 2;
        int drawY = y + (height - drawHeight) / 2;
        
        // Save original transform
        Graphics2D g2dCopy = (Graphics2D) g2d.create();
        
        // Apply rotation
        g2dCopy.rotate(rotation, x + width / 2, y + height / 2);
        
        // Draw outer glow
        g2dCopy.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 100));
        g2dCopy.fillOval(drawX - 3, drawY - 3, drawWidth + 6, drawHeight + 6);
        
        // Draw power-up body
        g2dCopy.setColor(color);
        g2dCopy.fillOval(drawX, drawY, drawWidth, drawHeight);
        
        // Draw symbol based on type
        g2dCopy.setColor(Color.WHITE);
        g2dCopy.setStroke(new BasicStroke(2));
        
        int centerX = x + width / 2;
        int centerY = y + height / 2;
        
        switch (type) {
            case 0: // Rapid Fire - Lightning bolt
                int[] xPoints = {centerX - 3, centerX + 1, centerX - 1, centerX + 3};
                int[] yPoints = {centerY - 5, centerY - 1, centerY + 1, centerY + 5};
                g2dCopy.drawPolyline(xPoints, yPoints, 4);
                break;
            case 1: // Health - Cross
                g2dCopy.drawLine(centerX - 4, centerY, centerX + 4, centerY);
                g2dCopy.drawLine(centerX, centerY - 4, centerX, centerY + 4);
                break;
            case 2: // Extra Life - Star
                for (int i = 0; i < 5; i++) {
                    double angle1 = i * 2 * Math.PI / 5 - Math.PI / 2;
                    double angle2 = (i + 0.5) * 2 * Math.PI / 5 - Math.PI / 2;
                    int x1 = (int) (centerX + Math.cos(angle1) * 4);
                    int y1 = (int) (centerY + Math.sin(angle1) * 4);
                    int x2 = (int) (centerX + Math.cos(angle2) * 2);
                    int y2 = (int) (centerY + Math.sin(angle2) * 2);
                    g2dCopy.drawLine(centerX, centerY, x1, y1);
                    if (i > 0) {
                        int prevX = (int) (centerX + Math.cos((i - 0.5) * 2 * Math.PI / 5 - Math.PI / 2) * 2);
                        int prevY = (int) (centerY + Math.sin((i - 0.5) * 2 * Math.PI / 5 - Math.PI / 2) * 2);
                        g2dCopy.drawLine(prevX, prevY, x2, y2);
                    }
                }
                break;
        }
        
        g2dCopy.dispose();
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
    public int getType() { return type; }
}