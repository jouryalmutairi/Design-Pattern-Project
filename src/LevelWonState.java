import java.awt.*;

/*
 * State Pattern - Concrete State
 * The player has won the current level. A win screen is shown
 * for a while, then the next level starts or the game closes
 * after the last level.
 */
public class LevelWonState implements GameState {

    private int winTime = 2000;
    private int winFrame = 0;

    @Override
    public void doAction(GameContext context) {

        if (winFrame >= winTime) {

            if (context.isLastLevel()) {

                System.exit(0);

            } else {

                context.nextLevel();
                context.getGameFacade().setupGame(context.getLevel());
                context.setState(new PlayingState());
            }

        } else {

            winFrame++;
        }
    }

    @Override
    public void draw(Graphics g, GameContext context) {

        g.setColor(new Color(255, 255, 255));
        g.fillRect(0, 0, Screen.myWidth, Screen.myHeight);

        g.setColor(new Color(0, 0, 0));
        g.setFont(new Font("Courier New", Font.BOLD, 14));

        if (context.isLastLevel()) {
            g.drawString(
                    "You won the whole game! Please wait and the window will close...",
                    10,
                    20
            );
        } else {
            g.drawString(
                    "You won! Congratulations! Please wait for the next level...",
                    10,
                    20
            );
        }
    }

    @Override
    public void handleClick(int mouseButton, GameContext context) {
        // The store is not available on the win screen
    }

    public String toString() {
        return "Level Won State";
    }
}
