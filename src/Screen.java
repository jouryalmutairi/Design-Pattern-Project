import java.awt.*;
import java.awt.image.*;
import javax.swing.*;

/*
 * Screen is the client of GameFacade. It only loads the images,
 * runs the game loop and paints. All game logic goes through the Facade,
 * and the current state (playing, won, game over) is handled by the
 * State pattern inside the game subsystem.
 */
public class Screen extends JPanel implements Runnable {

    public Thread thread = new Thread(this);

    public static Image[] tileset_ground = new Image[100];
    public static Image[] tileset_air = new Image[100];
    public static Image[] tileset_res = new Image[100];
    public static Image[] tileset_mob = new Image[100];
    public static Image[] tileset_mobb = new Image[100];
    public static Image[] tileset_mobbb = new Image[100];

    public static int myWidth, myHeight;

    public static boolean isDebug = false;

    private boolean isFirst = true;

    // Facade Pattern - the only access point to the game subsystem
    private GameFacade gameFacade = new GameFacade();

    public Screen(Frame frame) {

        KeyHandel keyHandel = new KeyHandel(gameFacade);
        frame.addMouseListener(keyHandel);
        frame.addMouseMotionListener(keyHandel);

        thread.start();
    }

    // Load the game images
    public void define() {

        // Load ground tiles
        for (int i = 0; i < tileset_ground.length; i++) {

            tileset_ground[i] =
                    new ImageIcon("res/tileset_ground.png").getImage();

            tileset_ground[i] =
                    createImage(
                            new FilteredImageSource(
                                    tileset_ground[i].getSource(),
                                    new CropImageFilter(
                                            0,
                                            26 * i,
                                            26,
                                            26
                                    )
                            )
                    );
        }

        // Load air tiles
        for (int i = 0; i < tileset_air.length; i++) {

            tileset_air[i] =
                    new ImageIcon("res/tileset_air.png").getImage();

            tileset_air[i] =
                    createImage(
                            new FilteredImageSource(
                                    tileset_air[i].getSource(),
                                    new CropImageFilter(
                                            0,
                                            26 * i,
                                            26,
                                            26
                                    )
                            )
                    );
        }

        // Load resources
        tileset_res[0] =
                new ImageIcon("res/cell.png").getImage();

        tileset_res[1] =
                new ImageIcon("res/heart.png").getImage();

        tileset_res[2] =
                new ImageIcon("res/coin.png").getImage();

        // Load enemy images
        tileset_mob[0] =
                new ImageIcon("res/mob1.png").getImage();

        tileset_mobb[0] =
                new ImageIcon("res/mob2.png").getImage();

        tileset_mobbb[0] =
                new ImageIcon("res/mob3.png").getImage();
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (isFirst) {

            myWidth = getWidth();
            myHeight = getHeight();

            define();

            // Facade Pattern - set up the first level and start playing
            gameFacade.startGame();

            isFirst = false;
        }

        g.setColor(new Color(70, 70, 70));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Facade Pattern - the current state decides what is drawn
        gameFacade.drawGame(g);
    }

    @Override
    public void run() {

        while (true) {

            // Facade Pattern - the current state decides what is updated
            gameFacade.updateGame();

            repaint();

            try {

                Thread.sleep(1);

            } catch (Exception e) {

            }
        }
    }
}
