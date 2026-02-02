package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    private static final int OFFSET = 24;
    private static final int MAX_UNIT_COUNT = 11;
    private static final int HEIGHT = 21;
    private static final int ARMY_BOARD_SIZE = 3;

    private static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army computerArmy = new Army();
        List<Unit> armyUnits = new ArrayList<>();

        List<Unit> unitsCandidates = new ArrayList<>(unitList);

        unitsCandidates.sort(
            Comparator.comparingDouble(
                    (Unit u) -> ((double) u.getBaseAttack() / u.getCost())
                ).thenComparingDouble(
                    (Unit u) -> ((double) u.getHealth() / u.getCost())
                ).reversed()
        );

        int resultPoints = 0;

        for (Unit unitType : unitsCandidates) {
            int unitsCount = 0;
            while (unitsCount < MAX_UNIT_COUNT && resultPoints + unitType.getCost() <= maxPoints) {
                Point point = generateRandomCoordinates(armyUnits);
                Unit unit = new Unit(
                        unitType.getName() + " " + unitsCount,
                        unitType.getUnitType(),
                        unitType.getHealth(),
                        unitType.getBaseAttack(),
                        unitType.getCost(),
                        unitType.getAttackType(),
                        new HashMap<>(),
                        new HashMap<>(),
                        point.x,
                        point.y
                );
                unit.setProgram(unitType.getProgram());
                armyUnits.add(unit);
                resultPoints += unit.getCost();
                unitsCount++;
            }
        }

        computerArmy.setUnits(armyUnits);
        computerArmy.setPoints(resultPoints);
        return computerArmy;
    }

    private Point generateRandomCoordinates(List<Unit> existingUnits) {
        Random random = new Random();
        int x = 0;
        int y = 0;
        boolean valid = false;
        while (!valid) {
            x = random.nextInt(ARMY_BOARD_SIZE) + OFFSET;
            y = random.nextInt(HEIGHT);
            int xCandidate = x;
            int yCandidate = y;
            valid = existingUnits.stream().noneMatch(
                    u -> (u.getxCoordinate() == xCandidate && u.getyCoordinate() == yCandidate)
            );
        }
        return new Point(x, y);
    }
}