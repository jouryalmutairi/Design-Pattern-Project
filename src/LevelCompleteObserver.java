/*
 * Observer Pattern - Concrete Observer
 * Moves the game to LevelWonState when the player
 * reaches the number of kills needed to win the level.
 */
public class LevelCompleteObserver extends Observer {

    private GameContext context;

    public LevelCompleteObserver(GameStats subject, GameContext context) {
        this.subject = subject;
        this.context = context;
        this.subject.attach(this);
    }

    @Override
    public void update() {
        if (subject.getKillsToWin() > 0
                && subject.getKilled() == subject.getKillsToWin()) {
            context.setState(new LevelWonState());
        }
    }
}
