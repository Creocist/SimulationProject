package Simulation;
import Simulation.Entities.Entity;
import java.util.*;
import java.util.function.Predicate;

public class BFSmove {
    private static final int[][] directions ={
            {1,0},{-1,0},{0,1},{0,-1}
    };
    public static Coordinates BFSstep(WorldMap map, Coordinates start, Predicate<Entity> target){
        Queue<Coordinates> queue= new LinkedList<>();
        Map<Coordinates,Coordinates> parent = new HashMap<>();
        Set<Coordinates> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);
        while(!queue.isEmpty()){
            Coordinates current = queue.poll();
            if(isTargetAdjacent(map,current,target)){
                List<Coordinates> path = new ArrayList<>();
                Coordinates node = current;
                while (!node.equals(start)){
                    path.add(node);
                    node = parent.get(node);
                }
                path.add(start);
                Collections.reverse(path);
                return path.size() > 1 ? path.get(1) :start;
            }
            for (int[] dir : directions){
                int newX = current.getX()+dir[0];
                int newY = current.getY()+dir[1];
                Coordinates neighbor = new Coordinates(newX,newY);

                if (newX >= 0 && newX < map.getMapWidth() && newY >= 0 && newY < map.getMapLength() && map.isTileEmpty(neighbor)){
                    if(visited.add(neighbor)){
                        parent.put(neighbor,current);
                        queue.add(neighbor);
                        }
                    }
                }
            }
        return start;
    }

    private static boolean isTargetAdjacent(WorldMap map, Coordinates cell, Predicate<Entity> target) {
        for (int[] dir : directions) {
            int nx = cell.getX() + dir[0];
            int ny = cell.getY() + dir[1];
            if (nx < 0 || nx >= map.mapWidth || ny < 0 || ny >= map.mapLength) continue;
            Entity e = map.entities.get(new Coordinates(nx, ny));
            if (e != null && target.test(e)) {
                return true;
            }
        }
        return false;
    }


}
