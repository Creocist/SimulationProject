package Simulation;
import Simulation.Entities.Entity;

public class MapRenderer {

    private static String renderSprite(Entity entity){
        return switch (entity.getClass().getSimpleName()) {
            case "Herbivore" -> " \uD83D\uDC07 ";
            case "Predator" -> " \uD83D\uDC3A ";
            case "Grass" -> " \uD83E\uDD66 ";
            case "BgObjects" -> " \uD83C\uDFD4️ ";
            default -> " \uD83D\uDFE9 ";
        };
    }

    public static void render(WorldMap map){
        for (int y =0; y <map.getMapLength(); y++) {
            StringBuilder line = new StringBuilder();
            for (int x = 0; x < map.getMapWidth(); x++) {

                if (map.isTileEmpty(new Coordinates(x, y))) {
                    line.append(" \uD83D\uDFE9 ");
                } else {
                    line.append(renderSprite(map.getEntity(new Coordinates(x, y))));
                }
            }
            System.out.println(line);
        }
    }
}
