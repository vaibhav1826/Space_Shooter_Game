package SpaceShooting;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParticleSystem {
    private List<Particle> particles;
    private static Random random = new Random();
    
    public ParticleSystem() {
        this.particles = new ArrayList<>();
    }
    
    public void update() {
        List<Particle> toRemove = new ArrayList<>();
        
        for (Particle particle : particles) {
            particle.update();
            if (particle.isDead()) {
                toRemove.add(particle);
            }
        }
        
        particles.removeAll(toRemove);
    }
    
    public void draw(Graphics2D g2d) {
        for (Particle particle : particles) {
            particle.draw(g2d);
        }
    }
    
    public void addExplosion(int x, int y) {
        for (int i = 0; i < 10; i++) {
            particles.add(new Particle(x, y, ParticleType.EXPLOSION));
        }
    }
    
    public void addHit(int x, int y) {
        for (int i = 0; i < 5; i++) {
            particles.add(new Particle(x, y, ParticleType.HIT));
        }
    }
    
    public void addPowerUp(int x, int y) {
        for (int i = 0; i < 8; i++) {
            particles.add(new Particle(x, y, ParticleType.POWERUP));
        }
    }
    
    private enum ParticleType {
        EXPLOSION, HIT, POWERUP
    }
    
    private class Particle {
        private float x, y;
        private float vx, vy;
        private Color color;
        private int life, maxLife;
        private int size;
        private ParticleType type;
        
        public Particle(int startX, int startY, ParticleType type) {
            this.x = startX;
            this.y = startY;
            this.type = type;
            
            // Random velocity
            double angle = random.nextDouble() * 2 * Math.PI;
            double speed = random.nextDouble() * 4 + 1;
            this.vx = (float) (Math.cos(angle) * speed);
            this.vy = (float) (Math.sin(angle) * speed);
            
            this.maxLife = 20 + random.nextInt(20);
            this.life = maxLife;
            this.size = random.nextInt(3) + 1;
            
            // Set color based on type
            switch (type) {
                case EXPLOSION:
                    int colorChoice = random.nextInt(3);
                    if (colorChoice == 0) color = Color.YELLOW;
                    else if (colorChoice == 1) color = Color.ORANGE;
                    else color = Color.RED;
                    break;
                case HIT:
                    color = Color.WHITE;
                    break;
                case POWERUP:
                    color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
                    break;
            }
        }
        
        public void update() {
            x += vx;
            y += vy;
            
            // Apply gravity for explosion particles
            if (type == ParticleType.EXPLOSION) {
                vy += 0.1f;
            }
            
            // Slow down over time
            vx *= 0.98f;
            vy *= 0.98f;
            
            life--;
        }
        
        public void draw(Graphics2D g2d) {
            if (life > 0) {
                float alpha = (float) life / maxLife;
                int alphaValue = (int) (255 * alpha);
                
                Color drawColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), alphaValue);
                g2d.setColor(drawColor);
                
                int drawSize = (int) (size * alpha);
                g2d.fillOval((int) x, (int) y, drawSize, drawSize);
                
                // Add bright center for some particles
                if (type == ParticleType.POWERUP) {
                    g2d.setColor(new Color(255, 255, 255, alphaValue / 2));
                    g2d.fillOval((int) x + 1, (int) y + 1, Math.max(1, drawSize - 2), Math.max(1, drawSize - 2));
                }
            }
        }
        
        public boolean isDead() {
            return life <= 0;
        }
    }
}