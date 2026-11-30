import java.awt.Graphics;
import java.awt.Point;
import java.io.File;

/*
 * Facade Pattern
 * GameFacade is the single entry point to the game subsystem.
 * The client classes (Screen and KeyHandel) never access Room, Save,
 * Store, the enemies, GameLevelBuilder, EnemyFactory, GameStats or
 * GameContext directly. All subsystem objects are private and are only
 * used inside the Facade.
 */
public class GameFacade {

    // Subsystem objects (hidden from the client)
    private Room room;
    private Save save;
    private Store store;
    private GameLevel currentLevel;
    private EnemyFactory enemyFactory = new EnemyFactory();
    private Enemy[] enemies = new Enemy[100];

    // Observer Pattern - subject holding health, coins and kills
    private GameStats gameStats = new GameStats();

    // State Pattern - context holding the current game state
    private GameContext gameContext;

    private int spawnTime = 1600;
    private int spawnFrame = 0;

    public GameFacade() {

        gameContext = new GameContext(this);

        // Observer Pattern - observers attach themselves to the subject
        new LevelCompleteObserver(gameStats, gameContext);
        new GameOverObserver(gameStats, gameContext);

        // Room, Save, Store and enemies are created when setupGame() is called.
    }

    /* ---------- Simplified interface used by the client ---------- */

    // Set up the first level and start playing
    public void startGame() {
        setupGame(gameContext.getLevel());
        gameContext.setState(new PlayingState());
    }

    // One step of the game loop (depends on the current state)
    public void updateGame() {
        gameContext.update();
    }

    // Draw the current screen (depends on the current state)
    public void drawGame(Graphics g) {
        gameContext.draw(g);
    }

    // Mouse click (depends on the current state)
    public void handleClick(int mouseButton) {
        gameContext.handleClick(mouseButton);
    }

    // Forward the mouse position to the store
    public void moveMouse(Point point) {
        if (store != null) {
            store.setMousePoint(point);
        }
    }

    /* ---------- Operations used by the game states ---------- */

    // Initialize the game components and the level
    public void setupGame(int levelNumber) {

        // 1. Create game components
        room = new Room();
        save = new Save();
        store = new Store(room, gameStats);

        // 2. Configure the level using Builder
        currentLevel = new GameLevelBuilder()
                .setLevelNumber(levelNumber)
                .setEnemyType(
                        levelNumber == 1 ? 1 :
                        levelNumber == 2 ? 2 : 3
                )
                .setSpawnTime(
                        levelNumber == 1 ? 1600 :
                        levelNumber == 2 ? 1400 : 1200
                )
                .setMapPath("save/map" + levelNumber)
                .setHealth(10)
                .setCoins(10)
                .setKillsToWin(
                        levelNumber == 1 ? 10 :
                        levelNumber == 2 ? 20 : 30
                )
                .build();

        // 3. Apply level settings
        gameStats.setLevelStats(
                currentLevel.getHealth(),
                currentLevel.getCoins(),
                currentLevel.getKillsToWin()
        );
        spawnTime = currentLevel.getSpawnTime();
        spawnFrame = 0;

        // 4. Load the level map
        save.loadSave(new File(currentLevel.getMapPath()), room);

        // 5. Create enemies using the Factory
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = enemyFactory.createEnemy(currentLevel.getEnemyType());
            enemies[i].setRoom(room);
            enemies[i].setGameStats(gameStats);
        }
    }

    // Run one update step of the game world
    public void playRound() {

        room.physic(enemies);

        spawnEnemy();

        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i].inGame) {
                enemies[i].physic();
            }
        }
    }

    // Draw the game world: map, towers, enemies and store
    public void drawWorld(Graphics g) {

        room.draw(g);

        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i].inGame) {
                enemies[i].draw(g);
            }
        }

        store.draw(g);
    }

    // Forward a mouse click to the store
    public void clickStore(int mouseButton) {
        store.click(mouseButton);
    }

    // One spawner for every enemy type
    private void spawnEnemy() {

        if (spawnFrame >= spawnTime) {

            for (int i = 0; i < enemies.length; i++) {
                if (!enemies[i].inGame) {
                    enemies[i].spawnMob(Value.mobMonster);
                    break;
                }
            }

            spawnFrame = 0;

        } else {
            spawnFrame++;
        }
    }
}
