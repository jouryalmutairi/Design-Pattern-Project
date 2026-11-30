import java.io.*;
import java.util.*;

public class Save {

    // Load the map file into the given room
    public void loadSave(File loadPath, Room room) {

        try {
            Scanner loadScanner = new Scanner(loadPath);

            while (loadScanner.hasNext()) {

                // Read the old killsToWin value from the file
                // without using it, because GameLevelBuilder now controls it.
                loadScanner.nextInt();

                for (int y = 0; y < room.block.length; y++) {
                    for (int x = 0; x < room.block[0].length; x++) {
                        room.block[y][x].groundID = loadScanner.nextInt();
                    }
                }

                for (int y = 0; y < room.block.length; y++) {
                    for (int x = 0; x < room.block[0].length; x++) {
                        room.block[y][x].airID = loadScanner.nextInt();
                    }
                }
            }

            loadScanner.close();

        } catch (Exception e) {
        }
    }
}
