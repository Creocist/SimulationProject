package Simulation.Entities;

import Simulation.Coordinates;
import Simulation.WorldMap;

import java.util.List;

public class Predator extends Creature {
    int speed = 2;
    public int getSpeed(){
        return speed;
    }
    public Predator(Coordinates coordinates) {
        super(coordinates);
    }

    @Override
     public void eat(WorldMap map, List<Coordinates> coordinates) {

            for(Coordinates neighbor : coordinates){
                Entity prey = map.getEntities().get(neighbor);
                if(prey instanceof Herbivore){
                    ((Herbivore) prey).HP--;
                    if(((Herbivore) prey).HP<1){
                        map.getEntities().remove(neighbor);
                    }
                break;
                }
            }
    }
}
