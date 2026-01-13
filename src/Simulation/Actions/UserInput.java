package Simulation.Actions;
import Simulation.Simulation;
import Simulation.MapRenderer;

import java.util.Scanner;

public class UserInput {
    Scanner scanner = new Scanner(System.in);
    public void command(Simulation sim){
        boolean run = true;
        while(run){
            System.out.println("Enter command:");
            System.out.println("To simulate 1 turn - sim1");
            System.out.println("To simulate continuously - start");
            System.out.println("To stop the simulation - stop");
            System.out.println("To add an entity - add");
            System.out.println("To exit the program - exit");
            String command = scanner.nextLine().toLowerCase();
            switch (command){
                case "sim1":
                    sim.simulate();
                    break;
                case "start":
                    if(!sim.isAlive()){
                        sim.start();
                    }
                    sim.setPaused(false);
                    System.out.println("Simulation started!");
                    break;
                case "stop":
                    sim.setPaused(true);
                    System.out.println("Simulation stopped!");
                    break;
                case "add":
                    System.out.println("What entity would you like to add? (herbivore, predator, grass or object)");
                    String entityName = scanner.nextLine();
                    AddEntity.addEntity(sim.getMap(), entityName);
                    MapRenderer.render(sim.getMap());
                    break;
                case "exit":
                    run=false;
                    break;
                default:
                    System.out.println("Incorrect input");
                    break;
            }

        }

    }

}
