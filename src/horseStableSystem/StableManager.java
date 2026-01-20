package horseStableSystem;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StableManager {
    private final Map<String, Stable> stableMap;

    public StableManager(){
        stableMap = new HashMap<String, Stable>();
    }

    public void addStable(@NotNull Stable stable){
        stableMap.put(stable.getStableName().toLowerCase(), stable);
    }

    public void removeStable(@NotNull Stable stable){
        stableMap.remove(stable.getStableName().toLowerCase());
    }

    public List<Stable> findEmpty(){
        return stableMap.values()
                .stream().filter(s->s.getHorseList().isEmpty())
                .toList();
    }

    public List<Stable> getAllStables(){
        return List.copyOf(stableMap.values());
    }

    public void summary() {
        stableMap.values().forEach(System.out::println);
    }
}
