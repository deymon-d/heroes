package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int[][] offsets = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1},
        {1, 1}, {-1, 1}, {1, -1}, {-1, -1}
    };

    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        Edge[][] distanceTable = generateDistanceTable(existingUnitList);
        // на самом деле излишне, так как generateDistanceTable должен ту же ноду создать,
        // но на всякий случай выделил отдельно
        distanceTable[attackUnit.getxCoordinate()][attackUnit.getyCoordinate()] = new Edge(-1, -1);
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();
        
        Queue<Edge> queue = new LinkedList<>();
        Edge startEdge = new Edge(attackUnit.getxCoordinate(), attackUnit.getyCoordinate());
        queue.add(startEdge);

        while (!queue.isEmpty()) {
            Edge cur = queue.poll();
            for (int[] offset : offsets) {
                int neighbourX = cur.getX() + offset[0];
                int neighbourY = cur.getY() + offset[1];
                if (!isValidEdge(neighbourX, neighbourY)) {
                    continue;
                }
                if (neighbourX == targetX && neighbourY == targetY) {
                    return reconstructPath(distanceTable, cur);
                }
                if (distanceTable[neighbourX][neighbourY] != null) {
                    continue;
                }
                distanceTable[neighbourX][neighbourY] = cur;
                Edge neighbour = new Edge(neighbourX, neighbourY);
                queue.add(neighbour);
            }
        }
        return new ArrayList<>();
    }

    private boolean isValidEdge(int x, int y) {
        return (0 <= x && x < WIDTH) && (0 <= y && y < HEIGHT);
    }

    private Edge[][] generateDistanceTable(List<Unit> existingUnitList) {
        Edge[][] distanceTable = new Edge[WIDTH][HEIGHT];
        for (Unit unit : existingUnitList) {
            if (unit.isAlive()) {
                distanceTable[unit.getxCoordinate()][unit.getyCoordinate()] = new Edge(-1, -1);
            }
        }
        return distanceTable;
    }

    private List<Edge> reconstructPath(Edge[][] distanceTable, Edge cur) {
        List<Edge> path = new ArrayList<>();
        while (cur.getX() != -1) {
            path.add(cur);
            cur = distanceTable[cur.getX()][cur.getY()];
        }
        Collections.reverse(path);
        return path;
    }
}
