package Simulation.Entities;


import Simulation.BFSmove;
import Simulation.Coordinates;
import Simulation.WorldMap;

import java.util.List;

public class Creature extends Entity{
    int HP = 3;
    int MaxHP = 3;
    int speed = 1;

    public int getHP() {
        return HP;
    }

    public int getSpeed(){
        return speed;
    }
    public Creature(Coordinates coordinates) {
        super(coordinates);
    }
    public void setNewCoordinates(Coordinates coordinates){
        this.coordinates = coordinates;
    }

    public void eat(WorldMap map, List<Coordinates> coordinates){
    }
}
