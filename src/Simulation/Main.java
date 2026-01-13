package Simulation;

import Simulation.Actions.UserInput;
import Simulation.Entities.*;


public class Main {
    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        UserInput input = new UserInput();
        simulation.initializeSim();
        input.command(simulation);
    }
}