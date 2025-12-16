package spaceshooting;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Explosion {
    private int x, y;
    private List<ExplosionParticle> particles;
    private int timer;
    private int maxTime;
    private static Random random = new Random();
    
    public Explosion(int x, int y) {
        this.x = x;
        this.y = y;
        this.timer = 0;
        this.maxTime = 30;
        this.particles = new ArrayList<>();
        
        // Create explosion particles
        for (int i = 0; i < 15; i++) {
            particles.add(new ExplosionParticle(x, y));
        }
    }
    
    public void update() {
        timer++;
        for (ExplosionParticle particle : particles) {
            particle.update();
        }
    }
    
    public void draw(Graphics2D g2d) {
        for (ExplosionParticle particle : particles) {
            particle.draw(g2d, timer, maxTime);
        }
    }
    
    public boolean isFinished() {
        return timer >= maxTime;
    }
    
    private class ExplosionParticle {
        private float x, y;
        private float vx, vy;
        private Color color;
        private int size;
        
        public ExplosionParticle(int startX, int startY) {
            this.x = startX;
            this.y = startY;
            
            // Random velocity
            double angle = random.nextDouble() * 2 * Math.PI;
            double speed = random.nextDouble() * 5 + 2;
            this.vx = (float) (Math.cos(angle) * speed);
            this.vy = (float) (Math.sin(angle) * speed);
            
            // Random color (fire colors)
            int colorType = random.nextInt(3);
            switch (colorType) {
                case 0:
                    color = Color.YELLOW;
                    break;
                case 1:
                    color = Color.ORANGE;
                    break;
                case 2:
                    color = Color.RED;
                    break;
            }
            
            this.size = random.nextInt(4) + 2;
        }
        
        public void update() {
            x += vx;
            y += vy;
            vx *= 0.95f; // Slow down
            vy *= 0.95f;
        }
        
        public void draw(Graphics2D g2d, int currentTime, int maxTime) {
            float life = 1.0f - (float) currentTime / maxTime;
            int alpha = (int) (255 * life);
            
            if (alpha > 0) {
                Color drawColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
                g2d.setColor(drawColor);
                g2d.fillOval((int) x, (int) y, (int) (size * life), (int) (size * life));
                
                // Add bright center
                g2d.setColor(new Color(255, 255, 255, alpha / 2));
                g2d.fillOval((int) x + 1, (int) y + 1, Math.max(1, (int) (size * life) - 2), 
                           Math.max(1, (int) (size * life) - 2));
            }
        }
    }
}