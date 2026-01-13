package Simulation.Actions;

import Simulation.BFSmove;
import Simulation.Entities.Creature;
import Simulation.Entities.Grass;
import Simulation.Entities.Herbivore;
import Simulation.Entities.Predator;
import Simulation.WorldMap;

public class Movement {
    public static void moveCreature(WorldMap map, Creature creature){
        map.getEntities().remove(creature.getCoordinates(),creature);
        if(creature instanceof Herbivore){
            creature.setNewCoordinates(BFSmove.BFSstep(map,creature.getCoordinates(), e -> e instanceof Grass));
        }
        if(creature instanceof Predator){
            creature.setNewCoordinates(BFSmove.BFSstep(map,creature.getCoordinates(), e -> e instanceof Herbivore));
        }
        map.getEntities().put(creature.getCoordinates(),creature);
    }
}
