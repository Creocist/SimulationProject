package Simulation.Entities;

import Simulation.Coordinates;
import Simulation.WorldMap;

import java.util.List;

public class Herbivore extends Creature {
    public Herbivore(Coordinates coordinates) {
        super(coordinates);
    }

    @Override
    public void eat(WorldMap map, List<Coordinates> coordinates) {
        for(Coordinates neighbor : coordinates){
            if(map.getEntities().get(neighbor) instanceof Grass){
                map.getEntities().remove(neighbor);
                if(HP<MaxHP){
                    HP++;
                }
                break;
            }
        }
    }
}

