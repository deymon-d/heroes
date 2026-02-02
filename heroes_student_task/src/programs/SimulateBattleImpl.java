package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.*;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog; // Позволяет логировать. Использовать после каждой атаки юнита

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        List<Unit> allUnits = new ArrayList<>();
        allUnits.addAll(playerArmy.getUnits());
        allUnits.addAll(computerArmy.getUnits());
        int round = 1;

        while (hasAliveUnits(playerArmy) && hasAliveUnits(computerArmy)) {

            allUnits.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

            for (Unit unit : allUnits) {
                if (!unit.isAlive()) {
                    continue;
                }
                Unit target = unit.getProgram().attack();
                if (target != null) {
                    printBattleLog.printBattleLog(unit, target);
                }
            }
            allUnits.removeIf(u -> !u.isAlive());

            System.out.println("Round " + round + " is over!");
            System.out.println("Player army has " + aliveUnitsCount(playerArmy) + " units");
            System.out.println("Computer army has " + aliveUnitsCount(computerArmy) + " units");
            ++round;
        }
        System.out.println("Battle is over!");
    }

    private boolean hasAliveUnits(Army army) {
        return aliveUnitsCount(army) > 0;
    }

    private long aliveUnitsCount(Army army) {
        return army.getUnits().stream().filter(Unit::isAlive).count();
    }
}
