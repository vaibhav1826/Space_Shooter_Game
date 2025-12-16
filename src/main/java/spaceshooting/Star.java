package spaceshooting;

import java.awt.*;
import java.util.Random;

public class Star {
    private int x, y;
    private int speed;
    private Color color;
    private int size;
    private int twinkle;
    private static Random random = new Random();
    
    public Star() {
        this.x = random.nextInt(SpaceShooterGame.WINDOW_WIDTH);
        this.y = random.nextInt(SpaceShooterGame.WINDOW_HEIGHT);
        this.speed = random.nextInt(3) + 1;
        this.size = random.nextInt(3) + 1;
        this.twinkle = random.nextInt(100);
        
        // Different star colors
        int colorType = random.nextInt(4);
        switch (colorType) {
            case 0:
                color = Color.WHITE;
                break;
            case 1:
                color = Color.YELLOW;
                break;
            case 2:
                color = new Color(200, 200, 255);
                break;
            case 3:
                color = new Color(255, 200, 200);
                break;
        }
    }
    
    public void update() {
        y += speed;
        twinkle++;
        
        // Reset star when it goes off screen
        if (y > SpaceShooterGame.WINDOW_HEIGHT) {
            y = -5;
            x = random.nextInt(SpaceShooterGame.WINDOW_WIDTH);
        }
    }
    
    public void draw(Graphics2D g2d) {
        // Twinkling effect
        float alpha = 0.3f + 0.7f * (float) Math.abs(Math.sin(twinkle * 0.1));
        Color drawColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), 
                                   (int) (255 * alpha));
        
        g2d.setColor(drawColor);
        
        if (size == 1) {
            g2d.fillRect(x, y, 1, 1);
        } else if (size == 2) {
            g2d.fillRect(x, y, 2, 2);
            // Add cross pattern for bigger stars
            g2d.fillRect(x - 1, y + 1, 4, 1);
            g2d.fillRect(x + 1, y - 1, 1, 4);
        } else {
            g2d.fillRect(x, y, 3, 3);
            // Add larger cross pattern
            g2d.fillRect(x - 2, y + 1, 7, 1);
            g2d.fillRect(x + 1, y - 2, 1, 7);
        }
    }
}