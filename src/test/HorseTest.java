package test;

import horseStableSystem.Horse;
import enums.HorseCondition;
import enums.HorseType;
import junit.framework.TestCase;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class HorseTest extends TestCase {

    public void testHorseCreationTest() {
        assertDoesNotThrow(() -> {
            Horse horse = new Horse("Atlas", 10000, 6, HorseCondition.Healthy,
                    HorseType.Cold_blooded, "Shire", 700);
        });
    }


    public void horseSettersTest() {
        Horse horse = new Horse("Blaze", 8500, 4, HorseCondition.Training,
                HorseType.Hot_blooded, "Arabian", 450);

        assertDoesNotThrow(() -> {
            horse.setHorseAge(5);
            horse.setHorseWeight(480);
            horse.setHorseCondition(HorseCondition.Sick);
        });
    }
}
