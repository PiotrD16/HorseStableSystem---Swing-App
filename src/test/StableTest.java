package test;

import exceptions.HorseNotFoundException;
import exceptions.StableFullException;
import horseStableSystem.*;
import enums.HorseCondition;
import enums.HorseType;
import junit.framework.TestCase;

public class StableTest extends TestCase {

    private Stable stable;
    private Horse h1, h2;

    @Override
    protected void setUp() throws Exception {
        stable = new Stable("Royal Stable", 2);
        h1 = new Horse("Atlas", 10000, 6, HorseCondition.Healthy, HorseType.Cold_blooded, "Shire", 700);
        h2 = new Horse("Blaze", 8500, 4, HorseCondition.Training, HorseType.Hot_blooded, "Arabian", 450);
    }

    public void testAddHorse() throws StableFullException {
        stable.addHorse(h1);
        stable.addHorse(h2);

        assertTrue(stable.getHorseList().contains(h1));
        assertTrue(stable.getHorseList().contains(h2));
    }

    public void testRemoveHorseSuccess() throws StableFullException, HorseNotFoundException {
        stable.addHorse(h1);
        stable.addHorse(h2);

        stable.removeHorse(h1);

        assertFalse(stable.getHorseList().contains(h1));
        assertTrue(stable.getHorseList().contains(h2));
    }

    public void testRemoveHorseFailure() throws StableFullException {
        stable.addHorse(h1);

        try {
            stable.removeHorse(h2);
            fail("Expected HorseNotFoundException but none was thrown.");
        } catch (HorseNotFoundException e) {

        }
    }


    public void testChangeHorseProperties() throws StableFullException {
        stable.addHorse(h1);
        stable.changeHorseCondition(h1, HorseCondition.Sick);
        stable.changeHorseWeight(h1, 720);
    }

    public void testCountingAndSorting() throws StableFullException {
        stable.addHorse(h1);
        stable.addHorse(h2);
        System.out.println("Count Healthy: " + stable.countByStatus(HorseCondition.Healthy));
        System.out.println("Sort by Name: " + stable.sortByName());
    }

    public void testSearchHorse() throws StableFullException {
        stable.addHorse(h1);
        stable.addHorse(h2);
        System.out.println("Search 'Atlas': " + stable.search("Atlas"));
        System.out.println("Search partial 'laze': " + stable.searchPartial("laze"));
    }
}
