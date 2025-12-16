package spaceshooting;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Player {
    private int x, y;
    private int width, height;
    private int speed;
    private int health, maxHealth;
    private int lives;
    private boolean leftPressed, rightPressed, upPressed, downPressed;
    private int shootCooldown;
    private int powerUpTimer;
    private boolean hasRapidFire;
    
    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 40;
        this.height = 40;
        this.speed = 5;
        this.maxHealth = 100;
        this.health = maxHealth;
        this.lives = 3;
        this.shootCooldown = 0;
        this.powerUpTimer = 0;
        this.hasRapidFire = false;
    }
    
    public void update() {
        // Handle movement
        if (leftPressed && x > 0) {
            x -= speed;
        }
        if (rightPressed && x < SpaceShooterGame.WINDOW_WIDTH - width) {
            x += speed;
        }
        if (upPressed && y > 0) {
            y -= speed;
        }
        if (downPressed && y < SpaceShooterGame.WINDOW_HEIGHT - height) {
            y += speed;
        }
        
        // Update cooldowns
        if (shootCooldown > 0) {
            shootCooldown--;
        }
        
        if (powerUpTimer > 0) {
            powerUpTimer--;
            if (powerUpTimer == 0) {
                hasRapidFire = false;
            }
        }
    }
    
    public void draw(Graphics2D g2d) {
        // Draw ship body with gradient
        GradientPaint gradient = new GradientPaint(x, y, Color.CYAN, 
                                                  x + width, y + height, Color.BLUE);
        g2d.setPaint(gradient);
        
        // Ship shape (triangle)
        int[] xPoints = {x + width/2, x, x + width};
        int[] yPoints = {y, y + height, y + height};
        g2d.fillPolygon(xPoints, yPoints, 3);
        
        // Ship outline
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawPolygon(xPoints, yPoints, 3);
        
        // Engine glow
        g2d.setColor(new Color(255, 100, 0, 150));
        g2d.fillOval(x + width/2 - 5, y + height - 5, 10, 15);
        
        // Cockpit
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(x + width/2 - 3, y + 5, 6, 8);
        
        // Power-up indicator
        if (hasRapidFire) {
            g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawOval(x - 5, y - 5, width + 10, height + 10);
        }
    }
    
    public Bullet shoot() {
        if (shootCooldown <= 0) {
            int cooldownTime = hasRapidFire ? 5 : 15;
            shootCooldown = cooldownTime;
            return new Bullet(x + width/2 - 2, y, true);
        }
        return null;
    }
    
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = true;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = true;
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                upPressed = true;
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                downPressed = true;
                break;
        }
    }
    
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = false;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = false;
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                upPressed = false;
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                downPressed = false;
                break;
        }
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }
    
    public void loseLife() {
        lives--;
    }
    
    public void resetHealth() {
        health = maxHealth;
    }
    
    public void applyPowerUp(int type) {
        switch (type) {
            case 0: // Rapid Fire
                hasRapidFire = true;
                powerUpTimer = 300; // 5 seconds
                break;
            case 1: // Health
                health = Math.min(health + 30, maxHealth);
                break;
            case 2: // Extra Life
                lives++;
                break;
        }
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLives() { return lives; }
}