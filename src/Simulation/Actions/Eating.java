package Simulation.Actions;

import Simulation.Coordinates;
import Simulation.Entities.Creature;
import Simulation.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Eating {
    private static final int[][] directions ={
            {1,0},{-1,0},{0,1},{0,-1}
    };
    public static List<Coordinates> findFood(WorldMap map, Creature creature){
        Coordinates coordinates = creature.getCoordinates();
        List<Coordinates> neighbors = new ArrayList<>();
        for (int[] dir: directions){
            int newFile = coordinates.getX()+dir[0];
            int newRank = coordinates.getY()+dir[1];
            Coordinates neighbor = new Coordinates(newFile,newRank);
            if(map.getEntities().containsKey(neighbor)){
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }


}
