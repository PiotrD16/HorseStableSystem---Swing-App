package test;

import horseStableSystem.*;
import enums.HorseCondition;
import enums.HorseType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class StableManagerTest {

    private StableManager manager;
    private Stable s1, s2;
    private Horse h1, h2;

    @BeforeEach
    void setup() {
        manager = new StableManager();

        s1 = new Stable("Royal Stable", 3);
        s2 = new Stable("Green Hill Stable", 2);

        h1 = new Horse("Atlas", 10000, 6, HorseCondition.Healthy, HorseType.Cold_blooded, "Shire", 700);
        h2 = new Horse("Blaze", 8500, 4, HorseCondition.Training, HorseType.Hot_blooded, "Arabian", 450);

        assertDoesNotThrow(() -> s1.addHorse(h1));
        assertDoesNotThrow(() -> s2.addHorse(h2));

        manager.addStable(s1);
        manager.addStable(s2);
    }

    @Test
    void managerSummaryTest() {
        manager.getAllStables().forEach(System.out::println);
        manager.summary();
    }
}