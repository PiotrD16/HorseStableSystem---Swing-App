import enums.HorseCondition;
import enums.HorseType;
import exceptions.StableFullException;
import gui.Window;
import horseStableSystem.Horse;
import horseStableSystem.Stable;
import horseStableSystem.StableManager;

void main() throws StableFullException {
    StableManager manager = new StableManager();

    // Create stables
    Stable royalStable = new Stable("Royal Stable", 4);
    Stable greenHillStable = new Stable("Green Hill Stable", 3);

    // Add stables to manager
    manager.addStable(royalStable);
    manager.addStable(greenHillStable);

    // Create horses using YOUR enums
    Horse h1 = new Horse("Atlas", 10000, 6, HorseCondition.Healthy, HorseType.Cold_blooded, "Shire", 700);
    Horse h2 = new Horse("Blaze", 8500, 4, HorseCondition.Training, HorseType.Hot_blooded, "Arabian", 450);
    Horse h3 = new Horse("Storm", 12000, 5, HorseCondition.Healthy, HorseType.Hot_blooded, "Thoroughbred", 500);
    Horse h4 = new Horse("Titan", 9000, 7, HorseCondition.Suspension, HorseType.Cold_blooded, "Clydesdale", 800);
    Horse h5 = new Horse("Luna", 7500, 3, HorseCondition.Sick, HorseType.Hot_blooded, "Mustang", 480);

    // Add horses to stables
    royalStable.addHorse(h1);
    royalStable.addHorse(h2);
    royalStable.addHorse(h3);

    greenHillStable.addHorse(h4);
    greenHillStable.addHorse(h5);

    List<Stable> allStables = manager.getAllStables();

    Window window = new Window("Horse Stable", allStables);

    /*
    // Show summaries
    System.out.println("=== STABLE SUMMARIES ===");
    royalStable.summary();
    System.out.println();
    greenHillStable.summary();
    System.out.println();

    // Example operations
    System.out.println("Changing horse weight and condition...");
    royalStable.changeHorseWeight(h2, 460);
    greenHillStable.changeHorseCondition(h5, HorseCondition.Sold); // optional if you add Recovering later

    // Searching
    System.out.println("\nSearching for horse 'Luna':");
    System.out.println(greenHillStable.search("Luna"));

    // Searching by fragment
    System.out.println("\nSearching for horse name containing 'lu': ");
    System.out.println(greenHillStable.searchPartial("lu"));

    // Count examples
    System.out.println("\nHorses in Royal Stable that are Healthy: " + royalStable.countByStatus(HorseCondition.Healthy));

    System.out.println("\n=== ALL HORSES (Original Order in Royal Stable) ===");
    royalStable.getHorseList().forEach(System.out::println);

    System.out.println("\n=== SORTED BY NAME ===");
    royalStable.sortByName().forEach(System.out::println);

    System.out.println("\n=== SORTED BY PRICE ===");
    royalStable.sortByPrice().forEach(System.out::println);

    System.out.println("\n=== SORTED BY AGE ===");
    royalStable.sortByAge().forEach(System.out::println);

    System.out.println("\n=== SORTED BY WEIGHT ===");
    royalStable.sortByWeight().forEach(System.out::println);

    System.out.println("\n=== OLDEST HORSE AGE ===");
    System.out.println(royalStable.oldestHorse());

    System.out.println("\n=== YOUNGEST HORSE AGE ===");
    System.out.println(royalStable.youngestHorse());

    // Stable Manager Summary
    System.out.println("\n=== MANAGER SUMMARY ===");
    manager.summary();
    */
}