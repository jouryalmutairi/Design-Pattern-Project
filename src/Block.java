import java.awt.*;

public class Block extends Rectangle {

	public int groundID;
	public int airID;
	public int loseTime = 100, loseFrame = 0; // hasar vurma aralığı, kulelerin
	private Tower tower;
	private int configuredAirID = -1;

	private Enemy target = null; // kulelerin alanındaki mobları vurması için
	public boolean shootingEnemy = false;

	public Block(int x, int y, int width, int height, int groundID, int airID) { // kule menzillerinin oyunun içinde tanımlanması

		setBounds(x, y, width, height);
		this.groundID = groundID;
		this.airID = airID;
	}

	public void draw(Graphics g) { // tileset air ve ground  içindeki png leri koyuyor..
		g.drawImage(Screen.tileset_ground[groundID], x, y, width, height, null);

		if (airID != Value.airAir) {
			g.drawImage(Screen.tileset_air[airID], x, y, width, height, null);
		}
	}

	public void physic(Enemy[] enemies) {

		configureTower();

		if (tower == null) {
			return;
		}

		Rectangle activeRange = getActiveRange();

		// Check whether the current target is still valid and in range
		if (target != null
				&& target.inGame
				&& activeRange.intersects(target)) {

			shootingEnemy = true;

		} else {

			shootingEnemy = false;
			target = null;
		}

		// Find a new enemy if there is no current target
		if (!shootingEnemy) {

			for (int i = 0; i < enemies.length; i++) {

				if (enemies[i].inGame
						&& activeRange.intersects(enemies[i])) {

					shootingEnemy = true;
					target = enemies[i];
					break;
				}
			}
		}

		// Attack the selected enemy
		if (shootingEnemy && target != null) {

			if (loseFrame >= loseTime) {

				tower.attack(target);

				loseFrame = 0;

			} else {
				loseFrame++;
			}

			if (target.isDead()) {

				shootingEnemy = false;
				target = null;

				Screen.killed++;
				Screen.hasWon();
			}
		}
	}

	public void getMoney(int mobID) {

		Screen.coinage += Value.deathReward[mobID];
	}

	public void fight(Graphics g) {

		configureTower();

		if (tower == null) {
			return;
		}

		Rectangle activeRange = getActiveRange();

		// Draw tower range in debug mode
		if (Screen.isDebug) {
			g.drawRect(
				activeRange.x,
				activeRange.y,
				activeRange.width,
				activeRange.height
			);
		}

		// Draw laser only when there is a valid target
		if (shootingEnemy && target != null) {

			g.setColor(tower.getColor());

			g.drawLine(
				x + (width / 2),
				y + (height / 2),
				target.x + (target.width / 2),
				target.y + (target.height / 2)
			);
		}
	}

	private Rectangle getActiveRange() {

		int range = tower.getRange();

		return new Rectangle(
			x - (range / 2),
			y - (range / 2),
			width + range,
			height + range
		);
	}

	private void configureTower() {

		if (configuredAirID == airID) {
			return;
		}

		configuredAirID = airID;

		if (airID == Value.airTowerLaser) {
			tower = new LaserTower(new BasicLaserAttack());
		}
		else if (airID == Value.airTowerLaser2) {
			tower = new LaserTower(new MediumLaserAttack());
		}
		else if (airID == Value.airTowerLaser3) {
			tower = new LaserTower(new StrongLaserAttack());
		}
		else {
			tower = null;
			shootingEnemy = false;
			target = null;
		}
	}
}
