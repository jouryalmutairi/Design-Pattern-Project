import java.awt.Graphics;

/*
 * State Pattern - Context
 * GameContext keeps the current game state and delegates the
 * state-dependent behavior (update, draw, click) to it.
 */
public class GameContext {

    private GameState state;
    private GameFacade gameFacade;

    private int level = 1;
    private int maxLevel = 3;

    public GameContext(GameFacade gameFacade) {
        this.gameFacade = gameFacade;
        this.state = new LoadingState();
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public GameState getState() {
        return state;
    }

    // Delegate the requests to the current state
    public void update() {
        state.doAction(this);
    }

    public void draw(Graphics g) {
        state.draw(g, this);
    }

    public void handleClick(int mouseButton) {
        state.handleClick(mouseButton, this);
    }

    public GameFacade getGameFacade() {
        return gameFacade;
    }

    public int getLevel() {
        return level;
    }

    public boolean isLastLevel() {
        return level >= maxLevel;
    }

    public void nextLevel() {
        level++;
    }
}
