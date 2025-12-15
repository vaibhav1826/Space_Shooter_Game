package SpaceShooting;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class SpaceShooterGame extends JPanel implements ActionListener, KeyListener {
    public static final int WINDOW_WIDTH = 900;
    public static final int WINDOW_HEIGHT = 700;
    
    private Timer gameTimer;
    private Player player;
    private List<Enemy> enemies;
    private List<Bullet> bullets;
    private List<EnemyBullet> enemyBullets;
    private List<Star> stars;
    private List<Explosion> explosions;
    private List<PowerUp> powerUps;
    
    private GameState gameState;
    private SoundManager soundManager;
    private ParticleSystem particleSystem;
    
    private int score;
    private int level;
    private int enemySpawnTimer;
    private int powerUpTimer;
    
    public SpaceShooterGame() {
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        
        initializeGame();
        
        gameTimer = new Timer(16, this); // 60 FPS
        gameTimer.start();
    }
    
    private void initializeGame() {
        player = new Player(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 100);
        enemies = new ArrayList<>();
        bullets = new ArrayList<>();
        enemyBullets = new ArrayList<>();
        stars = new ArrayList<>();
        explosions = new ArrayList<>();
        powerUps = new ArrayList<>();
        
        gameState = new GameState();
        soundManager = new SoundManager();
        particleSystem = new ParticleSystem();
        
        score = 0;
        level = 1;
        enemySpawnTimer = 0;
        powerUpTimer = 0;
        
        // Create background stars
        for (int i = 0; i < 100; i++) {
            stars.add(new Star());
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw background gradient
        GradientPaint gradient = new GradientPaint(0, 0, new Color(0, 0, 20), 
                                                  0, WINDOW_HEIGHT, new Color(0, 0, 60));
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        // Draw stars
        for (Star star : stars) {
            star.draw(g2d);
        }
        
        // Draw particle effects
        particleSystem.draw(g2d);
        
        // Draw game objects
        player.draw(g2d);
        
        for (Enemy enemy : enemies) {
            enemy.draw(g2d);
        }
        
        for (Bullet bullet : bullets) {
            bullet.draw(g2d);
        }
        
        for (EnemyBullet enemyBullet : enemyBullets) {
            enemyBullet.draw(g2d);
        }
        
        for (Explosion explosion : explosions) {
            explosion.draw(g2d);
        }
        
        for (PowerUp powerUp : powerUps) {
            powerUp.draw(g2d);
        }
        
        // Draw UI
        drawUI(g2d);
        
        // Draw game over screen if needed
        if (gameState.isGameOver()) {
            drawGameOverScreen(g2d);
        }
    }
    
    private void drawUI(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Level: " + level, 20, 60);
        g2d.drawString("Lives: " + player.getLives(), 20, 90);
        
        // Draw health bar
        int healthBarWidth = 200;
        int healthBarHeight = 20;
        int healthBarX = WINDOW_WIDTH - healthBarWidth - 20;
        int healthBarY = 20;
        
        g2d.setColor(Color.RED);
        g2d.fillRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
        
        g2d.setColor(Color.GREEN);
        int currentHealthWidth = (int) ((double) player.getHealth() / player.getMaxHealth() * healthBarWidth);
        g2d.fillRect(healthBarX, healthBarY, currentHealthWidth, healthBarHeight);
        
        g2d.setColor(Color.WHITE);
        g2d.drawRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
        g2d.drawString("Health", healthBarX, healthBarY - 5);
    }
    
    private void drawGameOverScreen(Graphics2D g2d) {
        // Semi-transparent overlay
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 48));
        FontMetrics fm = g2d.getFontMetrics();
        
        String gameOverText = "GAME OVER";
        String scoreText = "Final Score: " + score;
        String restartText = "Press R to Restart";
        
        int x1 = (WINDOW_WIDTH - fm.stringWidth(gameOverText)) / 2;
        int y1 = WINDOW_HEIGHT / 2 - 50;
        g2d.drawString(gameOverText, x1, y1);
        
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        fm = g2d.getFontMetrics();
        
        int x2 = (WINDOW_WIDTH - fm.stringWidth(scoreText)) / 2;
        int y2 = WINDOW_HEIGHT / 2 + 20;
        g2d.drawString(scoreText, x2, y2);
        
        int x3 = (WINDOW_WIDTH - fm.stringWidth(restartText)) / 2;
        int y3 = WINDOW_HEIGHT / 2 + 60;
        g2d.drawString(restartText, x3, y3);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameState.isGameOver()) {
            updateGame();
        }
        repaint();
    }
    
    private void updateGame() {
        // Update stars
        for (Star star : stars) {
            star.update();
        }
        
        // Update particle system
        particleSystem.update();
        
        // Update player
        player.update();
        
        // Update enemies
        List<Enemy> enemiesToRemove = new ArrayList<>();
        for (Enemy enemy : enemies) {
            enemy.update();
            if (enemy.getY() > WINDOW_HEIGHT) {
                enemiesToRemove.add(enemy);
            }
            
            // Enemy shooting
            if (Math.random() < 0.005) {
                enemyBullets.add(new EnemyBullet(enemy.getX() + enemy.getWidth() / 2, 
                                               enemy.getY() + enemy.getHeight()));
            }
        }
        enemies.removeAll(enemiesToRemove);
        
        // Update bullets
        List<Bullet> bulletsToRemove = new ArrayList<>();
        for (Bullet bullet : bullets) {
            bullet.update();
            if (bullet.getY() < 0) {
                bulletsToRemove.add(bullet);
            }
        }
        bullets.removeAll(bulletsToRemove);
        
        // Update enemy bullets
        List<EnemyBullet> enemyBulletsToRemove = new ArrayList<>();
        for (EnemyBullet enemyBullet : enemyBullets) {
            enemyBullet.update();
            if (enemyBullet.getY() > WINDOW_HEIGHT) {
                enemyBulletsToRemove.add(enemyBullet);
            }
        }
        enemyBullets.removeAll(enemyBulletsToRemove);
        
        // Update explosions
        List<Explosion> explosionsToRemove = new ArrayList<>();
        for (Explosion explosion : explosions) {
            explosion.update();
            if (explosion.isFinished()) {
                explosionsToRemove.add(explosion);
            }
        }
        explosions.removeAll(explosionsToRemove);
        
        // Update power-ups
        List<PowerUp> powerUpsToRemove = new ArrayList<>();
        for (PowerUp powerUp : powerUps) {
            powerUp.update();
            if (powerUp.getY() > WINDOW_HEIGHT) {
                powerUpsToRemove.add(powerUp);
            }
        }
        powerUps.removeAll(powerUpsToRemove);
        
        // Check collisions
        checkCollisions();
        
        // Spawn enemies
        spawnEnemies();
        
        // Spawn power-ups
        spawnPowerUps();
        
        // Check level progression
        checkLevelProgression();
    }
    
    private void checkCollisions() {
        // Player bullets vs enemies
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            for (int j = enemies.size() - 1; j >= 0; j--) {
                Enemy enemy = enemies.get(j);
                if (bullet.collidesWith(enemy)) {
                    bullets.remove(i);
                    enemies.remove(j);
                    explosions.add(new Explosion(enemy.getX(), enemy.getY()));
                    particleSystem.addExplosion(enemy.getX(), enemy.getY());
                    score += enemy.getPoints();
                    
                    // Chance to drop power-up
                    if (Math.random() < 0.1) {
                        powerUps.add(new PowerUp(enemy.getX(), enemy.getY()));
                    }
                    break;
                }
            }
        }
        
        // Enemy bullets vs player
        for (int i = enemyBullets.size() - 1; i >= 0; i--) {
            EnemyBullet enemyBullet = enemyBullets.get(i);
            if (enemyBullet.collidesWith(player)) {
                enemyBullets.remove(i);
                player.takeDamage(10);
                particleSystem.addHit(player.getX(), player.getY());
                
                if (player.getHealth() <= 0) {
                    player.loseLife();
                    if (player.getLives() <= 0) {
                        gameState.setGameOver(true);
                    } else {
                        player.resetHealth();
                    }
                }
            }
        }
        
        // Player vs power-ups
        for (int i = powerUps.size() - 1; i >= 0; i--) {
            PowerUp powerUp = powerUps.get(i);
            if (powerUp.collidesWith(player)) {
                powerUps.remove(i);
                player.applyPowerUp(powerUp.getType());
                particleSystem.addPowerUp(powerUp.getX(), powerUp.getY());
            }
        }
        
        // Player vs enemies (collision damage)
        for (Enemy enemy : enemies) {
            if (enemy.collidesWith(player)) {
                player.takeDamage(20);
                particleSystem.addHit(player.getX(), player.getY());
            }
        }
    }
    
    private void spawnEnemies() {
        enemySpawnTimer++;
        int spawnRate = Math.max(30 - level * 2, 10);
        
        if (enemySpawnTimer >= spawnRate) {
            enemySpawnTimer = 0;
            
            int enemyType = (int) (Math.random() * 3);
            int x = (int) (Math.random() * (WINDOW_WIDTH - 50));
            enemies.add(new Enemy(x, -50, enemyType));
        }
    }
    
    private void spawnPowerUps() {
        powerUpTimer++;
        if (powerUpTimer >= 600) { // Every 10 seconds
            powerUpTimer = 0;
            if (Math.random() < 0.3) {
                int x = (int) (Math.random() * (WINDOW_WIDTH - 30));
                powerUps.add(new PowerUp(x, -30));
            }
        }
    }
    
    private void checkLevelProgression() {
        if (score > level * 1000) {
            level++;
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (gameState.isGameOver() && e.getKeyCode() == KeyEvent.VK_R) {
            initializeGame();
            return;
        }
        
        player.keyPressed(e);
        
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            Bullet newBullet = player.shoot();
            if (newBullet != null) {
                bullets.add(newBullet);
            }
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        player.keyReleased(e);
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Advanced Space Shooter");
            SpaceShooterGame game = new SpaceShooterGame();
            
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            game.requestFocusInWindow();
        });
    }
}