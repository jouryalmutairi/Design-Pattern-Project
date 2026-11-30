import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.swing.*;

public class Screen extends JPanel implements Runnable {

    public Thread thread = new Thread(this);

    public static Image[] tileset_ground = new Image[100];
    public static Image[] tileset_air = new Image[100];
    public static Image[] tileset_res = new Image[100];
    public static Image[] tileset_mob = new Image[100];
    public static Image[] tileset_mobb = new Image[100];
    public static Image[] tileset_mobbb = new Image[100];

    public static int myWidth, myHeight;

    public static int coinage = 10;
    public static int health = 100;

    public static int killed = 0;
    public static int killsToWin = 0;
    public static int level = 1;
    public static int maxlevel = 3;

    public static int winTime = 2000;
    public static int winFrame = 0;

    public static boolean isFirst = true;
    public static boolean isDebug = false;
    public static boolean isWin = false;

    // Facade Pattern - the only access point to the game subsystem
    private GameFacade gameFacade = new GameFacade();

    public Screen(Frame frame) {

        KeyHandel keyHandel = new KeyHandel(gameFacade);
        frame.addMouseListener(keyHandel);
        frame.addMouseMotionListener(keyHandel);

        thread.start();
    }

    public static void hasWon() {

        if (killed == killsToWin) {

            isWin = true;
            killed = 0;
            coinage = 0;
        }
    }

    public void define() {

        // Facade Pattern - Initialize game components and level
        gameFacade.setupGame(level);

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

            isFirst = false;
        }

        g.setColor(
                new Color(70, 70, 70)
        );

        g.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        // Facade Pattern - draw the map, enemies and store
        gameFacade.drawGame(g);

        // Game over
        if (health < 1) {

            g.setColor(
                    new Color(240, 20, 20)
            );

            g.fillRect(
                    0,
                    0,
                    myWidth,
                    myHeight
            );

            g.setColor(
                    new Color(225, 255, 255)
            );

            g.setFont(
                    new Font(
                            "Courier New",
                            Font.BOLD,
                            14
                    )
            );

            g.drawString(
                    "Game Over, Unlucky...:(",
                    10,
                    20
            );
        }

        // Win screen
        if (isWin) {

            g.setColor(
                    new Color(255, 255, 255)
            );

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );

            g.setColor(
                    new Color(0, 0, 0)
            );

            g.setFont(
                    new Font(
                            "Courier New",
                            Font.BOLD,
                            14
                    )
            );

            if (level >= maxlevel) {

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
    }

    @Override
    public void run() {

        while (true) {

            if (!isFirst && health > 0 && !isWin) {

                // Facade Pattern - update towers, spawn and move enemies
                gameFacade.updateGame();

            } else {

                if (isWin) {

                    if (winFrame >= winTime) {

                        if (level >= maxlevel) {

                            System.exit(0);

                        } else {

                            level++;
                            define();

                            isWin = false;
                        }

                        winFrame = 0;

                    } else {

                        winFrame++;
                    }
                }
            }

            repaint();

            try {

                Thread.sleep(1);

            } catch (Exception e) {

            }
        }
    }
}