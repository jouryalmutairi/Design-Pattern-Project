import java.awt.Graphics;

/*
 * State Pattern - Concrete State
 * The game has not been set up yet, so nothing is updated or drawn.
 */
public class LoadingState implements GameState {

    @Override
    public void doAction(GameContext context) {
        // Waiting for the game to be set up
    }

    @Override
    public void draw(Graphics g, GameContext context) {
        // Nothing to draw yet
    }

    @Override
    public void handleClick(int mouseButton, GameContext context) {
        // Clicks are ignored while loading
    }

    public String toString() {
        return "Loading State";
    }
}
