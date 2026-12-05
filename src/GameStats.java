import java.util.ArrayList;
import java.util.List;

/*
 * Observer Pattern - Subject
 * GameStats keeps the player's statistics (health, coins, kills).
 * Whenever the statistics change, all attached observers are notified.
 * Enemies and the Store change the statistics only through this class.
 */
public class GameStats {

    private List<Observer> observers = new ArrayList<Observer>();

    private int health;
    private int coins;
    private int killed;
    private int killsToWin;

    public int getHealth() {
        return health;
    }

    public int getCoins() {
        return coins;
    }

    public int getKilled() {
        return killed;
    }

    public int getKillsToWin() {
        return killsToWin;
    }

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void notifyAllObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    // Reset the statistics at the start of a level
    public void setLevelStats(int health, int coins, int killsToWin) {
        this.health = health;
        this.coins = coins;
        this.killsToWin = killsToWin;
        this.killed = 0;
        notifyAllObservers();
    }

    // Called once by an enemy when a tower kills it
    public void enemyKilled(int reward) {
        killed++;
        coins += reward;
        notifyAllObservers();
    }

    // Called once by an enemy when it reaches the black hole
    public void enemyEscaped() {
        health--;
        notifyAllObservers();
    }

    // Called by the Store when the player buys a tower
    public boolean spendCoins(int amount) {
        if (coins < amount) {
            return false;
        }
        coins -= amount;
        notifyAllObservers();
        return true;
    }
}
