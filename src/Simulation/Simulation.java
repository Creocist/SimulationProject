package Simulation;

import Simulation.Actions.LocateFood;
import Simulation.Actions.Movement;
import Simulation.Entities.Creature;
import Simulation.Entities.Entity;
import Simulation.Entities.Herbivore;
import Simulation.Entities.Predator;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Simulation extends Thread{
    int numberOfTurns =1;
    private volatile boolean paused = true;

    public void setPaused(boolean paused) {
        this.paused = paused;
    }
    WorldMap map = new WorldMap();
    @Override
    public void run(){
        while(true){
            if(!paused){
                simulate();
            }
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
    public WorldMap getMap() {
        return map;
    }

    public void initializeSim(){
        System.out.println("Turn "+numberOfTurns);
        map.SetUpInitialScene();
        MapRenderer.render(map);
    }

    public void simulate(){
        numberOfTurns++;
        System.out.println("Turn "+numberOfTurns);
        System.out.println("Herbivores' turn");
    makeTurn(e -> e instanceof Herbivore);
        MapRenderer.render(map);
        System.out.println("predators' turn");
    makeTurn(e -> e instanceof Predator);
        MapRenderer.render(map);

        for (Entity e : map.entities.values()) {
            if (e instanceof Herbivore herbivore) {
                System.out.println("Rabbit HP: "+herbivore.getHP());
            }
        }
    }
    public void makeTurn(Predicate<Entity> movingCreature){
        List<Creature> movingCreatures = new ArrayList<>();
        for (Entity e : map.getEntities().values()) {
            if (movingCreature.test(e) && e instanceof Creature c) {
                movingCreatures.add(c);
            }
        }
        for (Creature c : movingCreatures){
            for(int i=0;i<c.getSpeed();i++) {
                Movement.moveCreature(map, c);
            }
            c.eat(map, LocateFood.findFood(map,c));
            }
        }
}


