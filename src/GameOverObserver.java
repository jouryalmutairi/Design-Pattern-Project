/*
 * Observer Pattern - Concrete Observer
 * Moves the game to GameOverState when the player's health reaches 0.
 */
public class GameOverObserver extends Observer {

    private GameContext context;

    public GameOverObserver(GameStats subject, GameContext context) {
        this.subject = subject;
        this.context = context;
        this.subject.attach(this);
    }

    @Override
    public void update() {
        if (subject.getHealth() == 0) {
            context.setState(new GameOverState());
        }
    }
}
