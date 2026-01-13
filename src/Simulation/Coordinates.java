package Simulation;

public record Coordinates(Integer x, Integer y) {

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
