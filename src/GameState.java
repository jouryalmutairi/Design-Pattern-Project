import java.awt.Graphics;

/*
 * State Pattern - State
 * Each game state defines how the game updates, draws
 * and reacts to mouse clicks while it is in that state.
 */
public interface GameState {

    // One step of the game loop in this state
    public void doAction(GameContext context);

    public void draw(Graphics g, GameContext context);

    public void handleClick(int mouseButton, GameContext context);
}
