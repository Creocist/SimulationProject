package Simulation.Actions;
import Simulation.Entities.*;
import Simulation.*;

import java.util.Random;

public class AddEntity {
     static Random random = new Random();
    public static void addEntity(WorldMap map, String entityName){
        while(true){
            Coordinates coordinates = new Coordinates(random.nextInt(map.getMapWidth()), random.nextInt(map.getMapLength()));
            Entity entity = null;
            if(map.isTileEmpty(coordinates)){
                switch (entityName.toLowerCase()){
                    case "grass":
                        entity = new Grass(coordinates);
                        break;
                    case "herbivore":
                        entity = new Herbivore(coordinates);
                        break;
                    case "predator":
                        entity = new Predator(coordinates);
                        break;
                    case "object":
                        entity = new BgObjects(coordinates);
                        break;
                    default:
                        System.out.println("Illegal type: " + entityName);
                        break;
                }
                if(entity!=null) {
                    map.SetUpEntity(coordinates, entity);
                }
                break;
            }
        }
    }
}
