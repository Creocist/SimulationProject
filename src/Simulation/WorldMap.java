package Simulation;

import Simulation.Entities.*;

import java.util.HashMap;
import java.util.Random;

public class WorldMap {
    HashMap<Coordinates, Entity> entities = new HashMap<>();
    int mapWidth = 11;
    int mapLength = 11;
    Random random = new Random();
    int wolfX = random.nextInt(getMapWidth());
    int wolfY = random.nextInt(getMapWidth());
    public HashMap<Coordinates, Entity> getEntities() {
        return entities;
    }

    public int getMapLength() {
        return mapLength;
    }

    public int getMapWidth() {
        return mapWidth;
    }

    public void SetUpEntity(Coordinates coordinates, Entity entity) {
        entities.put(coordinates, entity);
    }

    public boolean isTileEmpty(Coordinates coordinates) {
        return !entities.containsKey(coordinates);
    }

    public Entity getEntity(Coordinates coordinates) {
        return entities.get(coordinates);
    }



    public void SetUpInitialScene() {
        SetUpEntity(new Coordinates(2, 3), new Herbivore(new Coordinates(2, 3)));
        SetUpEntity(new Coordinates(6, 8), new Herbivore(new Coordinates(6, 8)));
        SetUpEntity(new Coordinates(0, 3), new Grass(new Coordinates(0, 3)));
        SetUpEntity(new Coordinates(4, 5), new Grass(new Coordinates(4, 5)));
        SetUpEntity(new Coordinates(9, 9), new Grass(new Coordinates(9, 9)));
        SetUpEntity(new Coordinates(wolfX,wolfY), new Predator((new Coordinates(wolfX, wolfY))));
        SetUpEntity(new Coordinates(1, 3), new BgObjects(new Coordinates(1, 3)));
        SetUpEntity(new Coordinates(6, 5), new BgObjects(new Coordinates(6, 5)));
        SetUpEntity(new Coordinates(4, 9), new BgObjects(new Coordinates(4, 9)));
        SetUpEntity(new Coordinates(7, 2), new BgObjects(new Coordinates(7, 2)));
        SetUpEntity(new Coordinates(9, 7), new BgObjects(new Coordinates(9, 7)));
        SetUpEntity(new Coordinates(6, 6), new BgObjects(new Coordinates(6, 6)));
    }
}
