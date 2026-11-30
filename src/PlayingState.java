import java.awt.Graphics;

/*
 * State Pattern - Concrete State
 * The level is being played: towers shoot, enemies spawn and move,
 * and the player can buy towers from the store.
 */
public class PlayingState implements GameState {

    @Override
    public void doAction(GameContext context) {
        context.getGameFacade().playRound();
    }

    @Override
    public void draw(Graphics g, GameContext context) {
        context.getGameFacade().drawWorld(g);
    }

    @Override
    public void handleClick(int mouseButton, GameContext context) {
        context.getGameFacade().clickStore(mouseButton);
    }

    public String toString() {
        return "Playing State";
    }
}
