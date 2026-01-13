package Simulation.Entities;

import Simulation.Coordinates;

abstract public class Entity {
    Coordinates coordinates;
    public Entity(Coordinates coordinates) {
        this.coordinates = coordinates;
    }
    public Coordinates getCoordinates(){
        return coordinates;
    }
}
