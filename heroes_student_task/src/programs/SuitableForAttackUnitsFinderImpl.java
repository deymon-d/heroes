package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.*;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    private static final int HEIGHT = 21;
    private static final int PLAYER_OFFSET = 24;
    private static final int ARMY_BOARD_SIZE = 3;

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        Unit[][] armyBoard = new Unit[HEIGHT][ARMY_BOARD_SIZE];
        int left_x = 0;
        int right_x = ARMY_BOARD_SIZE - 1;
        if (!isLeftArmyTarget) {
            left_x += PLAYER_OFFSET;
            right_x += PLAYER_OFFSET;
        }
        
        for (List<Unit> row : unitsByRow) {
            for (Unit unit : row) {
                int x = unit.getxCoordinate();
                int y = unit.getyCoordinate();
                if (unit.isAlive() && (left_x <= x && x <= right_x)) {
                    armyBoard[y][x - left_x] = unit;
                }
            }
        }

        List<Unit> result = new ArrayList<Unit>();
        int direction = isLeftArmyTarget ? -1 : 1;
        int start = isLeftArmyTarget ? ARMY_BOARD_SIZE - 1 : 0;
        int end = isLeftArmyTarget ? -1 : ARMY_BOARD_SIZE ;

        for (Unit[] col : armyBoard) {
            int pos = start;
            while (pos != end) {
                if (col[pos] != null) {
                    result.add(col[pos]);
                    break;
                }
                pos += direction;
            }
        }
        return result;
    }
}
