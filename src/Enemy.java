import java.awt.*;
public abstract class Enemy extends Rectangle {

public int xC, yC;
public int health;
public int healthSpace = 3;
public int healthHeight = 6;
public int mobSize = 52;
public int mobWalk = 0;
public int upward = 0, downward = 1, right = 2, left = 3;
public int direction = right;
public int mobID = Value.mobAir;
public boolean inGame = false;
public boolean hasUpward = false;
public boolean hasDownward = false;
public boolean hasLeft = false;
public boolean hasRight = false;

public int walkFrame = 0;
public int walkSpeed;

// The room (map) the enemy walks on, given by GameFacade
protected Room room;

// Observer Pattern - the subject that is told when the enemy dies or escapes
protected GameStats gameStats;

public Enemy(int walkSpeed) {
    this.walkSpeed = walkSpeed;
}

public void setRoom(Room room) {
    this.room = room;
}

public void setGameStats(GameStats gameStats) {
    this.gameStats = gameStats;
}

public boolean isDead() {
    return !inGame;
}

public void loseHealth(int amo) {
    health -= amo;
    checkDeath();
}

public void checkDeath() {
    if (health <= 0 && inGame) {
        deleteMob();
        // Observer Pattern - notify the subject once per kill
        gameStats.enemyKilled(Value.deathReward[mobID]);
    }
}

public void deleteMob() {
    
    inGame = false;
    direction = right;
    mobWalk = 0;
}

// The enemy reached the black hole
public void escape() {
    deleteMob();
    // Observer Pattern - notify the subject that the player lost health
    gameStats.enemyEscaped();
}

public void spawnMob(int mobID) {

    for (int y = 0; y < room.block.length; y++) {

        if (room.block[y][0].groundID == Value.groundRoad) {

            setBounds(
                room.block[y][0].x,
                room.block[y][0].y,
                mobSize,
                mobSize
            );

            xC = 0;
            yC = y;
        }
    }

    this.mobID = mobID;
    this.health = mobSize;

    inGame = true;
}

public void physic() {

    if (walkFrame >= walkSpeed) {

        if (direction == right) {
            x += 1;

        } else if (direction == upward) {
            y -= 1;

        } else if (direction == downward) {
            y += 1;

        } else if (direction == left) {
            x -= 1;
        }

        mobWalk += 1;

        if (mobWalk == room.blockSize) {

            if (direction == right) {
                xC += 1;
                hasRight = true;

            } else if (direction == upward) {
                yC -= 1;
                hasUpward = true;

            } else if (direction == downward) {
                yC += 1;
                hasDownward = true;

            } else if (direction == left) {
                xC -= 1;
                hasLeft = true;
            }

            if (!hasUpward) {
                try {
                    if (room.block[yC + 1][xC].groundID == Value.groundRoad) {
                        direction = downward;
                    }
                } catch (Exception e) {}
            }

            if (!hasDownward) {
                try {
                    if (room.block[yC - 1][xC].groundID == Value.groundRoad) {
                        direction = upward;
                    }
                } catch (Exception e) {}
            }

            if (!hasLeft) {
                try {
                    if (room.block[yC][xC + 1].groundID == Value.groundRoad) {
                        direction = right;
                    }
                } catch (Exception e) {}
            }

            if (!hasRight) {
                try {
                    if (room.block[yC][xC - 1].groundID == Value.groundRoad) {
                        direction = left;
                    }
                } catch (Exception e) {}
            }

            if (room.block[yC][xC].airID == Value.airblackHole) {
                escape();
            }

            hasUpward = false;
            hasDownward = false;
            hasLeft = false;
            hasRight = false;

            mobWalk = 0;
        }

        walkFrame = 0;

    } else {
        walkFrame += 1;
    }
}
public abstract void draw(Graphics g);
}