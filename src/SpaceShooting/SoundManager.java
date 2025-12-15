package SpaceShooting;

//Simple sound manager - in a real game you would load and play sound files
public class SoundManager {
 private boolean soundEnabled;
 
 public SoundManager() {
     this.soundEnabled = true;
 }
 
 public void playShoot() {
     if (soundEnabled) {
         // In a real implementation, you would play a shooting sound
         // For now, we'll just have a placeholder
         System.out.println("Pew!");
     }
 }
 
 public void playExplosion() {
     if (soundEnabled) {
         // In a real implementation, you would play an explosion sound
         System.out.println("Boom!");
     }
 }
 
 public void playPowerUp() {
     if (soundEnabled) {
         // In a real implementation, you would play a power-up sound
         System.out.println("Power up!");
     }
 }
 
 public void playHit() {
     if (soundEnabled) {
         // In a real implementation, you would play a hit sound
         System.out.println("Hit!");
     }
 }
 
 public void setSoundEnabled(boolean enabled) {
     this.soundEnabled = enabled;
 }
 
 public boolean isSoundEnabled() {
     return soundEnabled;
 }
}