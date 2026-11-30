import java.awt.*;

/*
 * State Pattern - Concrete State
 * The player has lost all health. The game stops updating
 * and the game over screen is shown.
 */
public class GameOverState implements GameState {

    @Override
    public void doAction(GameContext context) {
        // The game is stopped
    }

    @Override
    public void draw(Graphics g, GameContext context) {

        context.getGameFacade().drawWorld(g);

        g.setColor(new Color(240, 20, 20));
        g.fillRect(0, 0, Screen.myWidth, Screen.myHeight);

        g.setColor(new Color(225, 255, 255));
        g.setFont(new Font("Courier New", Font.BOLD, 14));
        g.drawString("Game Over, Unlucky...:(", 10, 20);
    }

    @Override
    public void handleClick(int mouseButton, GameContext context) {
        // The store is not available after game over
    }

    public String toString() {
        return "Game Over State";
    }
}
