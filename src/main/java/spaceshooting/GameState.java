package spaceshooting;

public class GameState {
    private boolean gameOver;
    private boolean paused;
    private int highScore;
    
    public GameState() {
        this.gameOver = false;
        this.paused = false;
        this.highScore = 0;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    public boolean isPaused() {
        return paused;
    }
    
    public void setPaused(boolean paused) {
        this.paused = paused;
    }
    
    public int getHighScore() {
        return highScore;
    }
    
    public void updateHighScore(int score) {
        if (score > highScore) {
            highScore = score;
        }
    }
}