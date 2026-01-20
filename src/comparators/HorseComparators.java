package comparators;

import java.util.Comparator;
import horseStableSystem.Horse;

public class HorseComparators{
    public static final Comparator<Horse> compareByAge = Comparator.comparingInt(Horse::getHorseAge);
    public static final Comparator<Horse> compareByBreed = Comparator.comparing(Horse::getHorseBreed);
    public static final Comparator<Horse> compareByPrice = Comparator.comparingDouble(Horse::getHorsePrice);
    public static final Comparator<Horse> compareByWeight = Comparator.comparingDouble(Horse::getHorseWeight);
    public static final Comparator<Horse> compareByName = Comparator.comparing(Horse::getHorseName);
}