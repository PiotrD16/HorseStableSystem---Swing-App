package horseStableSystem;

import comparators.HorseComparators;
import enums.HorseCondition;
import exceptions.HorseNotFoundException;
import exceptions.StableFullException;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class Stable {
    private String stableName;
    private List<Horse> horseList = new ArrayList<>();
    private int maxCapacity;

    public String getStableName() {
        return stableName;
    }

    public void setStableName(String stableName) {
        this.stableName = stableName;
    }

    public List<Horse> getHorseList() {
        return horseList;
    }

    public void setHorseList(List<Horse> horseList) {
        this.horseList = horseList;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Stable(String stableName, int maxCapacity) {
        this.stableName = stableName;
        this.maxCapacity = maxCapacity;
    }

    public void addHorse(@NotNull Horse h) throws StableFullException {
        if(horseList.size() < maxCapacity) horseList.add(h);
        else throw new StableFullException("Stable is full!\n");
    }

    public void removeHorse(@NotNull Horse h) throws HorseNotFoundException {
        if(horseList.contains(h)) horseList.remove(h);
        else throw new HorseNotFoundException("Horse not found!\n");
    }

    public void sickHorse(@NotNull Horse h) {
        if(horseList.contains(h))  h.setHorseCondition(HorseCondition.Sick);
        else System.out.println("Coulnd't find horse!");
    }

    public void changeHorseCondition(@NotNull Horse h, @NotNull HorseCondition newCondition) {
        if(horseList.contains(h)) h.setHorseCondition(newCondition);
        else System.out.println("Coulnd't find horse!");
    }

    public void changeHorseWeight(@NotNull Horse h, double newWeight) {
        if(horseList.contains(h)) h.setHorseWeight(newWeight);
        else System.out.println("Coulnd't find horse!");
    }

    public long countByStatus(@NotNull HorseCondition condition){

        return horseList.stream()
                .filter(h -> h.getHorseCondition() == condition)
                .count();
    }

    public long countByWeight(double weight){
        return horseList.stream()
                .filter(h -> h.getHorseWeight() == weight)
                .count();
    }

    public long countByAge(int age){
        return horseList.stream()
                .filter(h -> h.getHorseAge() == age)
                .count();
    }

    public long howManyYoungerThan(int age){
        return horseList.stream()
                .filter(h -> h.getHorseAge() < age)
                .count();
    }

    public long howManyOlderThan(int age){
        return horseList.stream()
                .filter(h -> h.getHorseAge() > age)
                .count();
    }

    public List<Horse> sortByName(){
       return horseList.stream()
               .sorted(HorseComparators.compareByName)
               .toList();
    }

    public List<Horse> sortByPrice(){
        return horseList.stream()
                .sorted(HorseComparators.compareByPrice)
                .toList();
    }

    public List<Horse> sortByWeight(){
        return horseList.stream()
                .sorted(HorseComparators.compareByWeight)
                .toList();
    }

    public List<Horse> sortByAge(){
        return horseList.stream()
                .sorted(HorseComparators.compareByAge)
                .toList();
    }

    public Horse search(String name){
        return horseList.stream()
                .filter(h->h.getHorseName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public List<Horse> searchPartial(String partial){
        return horseList.stream()
                .filter(h->h.getHorseName().toLowerCase().contains(partial.toLowerCase()))
                .toList();
    }

    public void summary(){
        System.out.println("Stable: " + stableName + " (" + (double)horseList.size() + "/" + (double)maxCapacity + ")");
        horseList.forEach(System.out::println);
    }

    public int oldestHorse(){
        return Collections.max(horseList, HorseComparators.compareByAge).getHorseAge();
    }

    public int youngestHorse(){
        return Collections.min(horseList, HorseComparators.compareByAge).getHorseAge(); }

    @Override
    public String toString(){
        double capacity = ((double)horseList.size() / (double)maxCapacity) * 100;
        return String.format("Stable name: %s, current capacity: %.2f%%", stableName, capacity);
    }
}