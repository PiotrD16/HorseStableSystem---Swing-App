package horseStableSystem;

import enums.HorseType;
import enums.HorseCondition;

import java.util.Comparator;

public class Horse implements Comparable<Horse>{
    private String horseName;
    private String horseBreed;
    private HorseType horseType;
    private HorseCondition horseCondition;
    private int horseAge;
    private double horsePrice;
    private double horseWeight;

    public double getHorseWeight() {
        return horseWeight;
    }

    public void setHorseWeight(double horseWeight) {
        this.horseWeight = horseWeight;
    }

    public Horse(String horseName, double horsePrice, int horseAge, HorseCondition horseCondition, HorseType horseType, String horseBreed, double horseWeight) {
        this.horseName = horseName;
        this.horsePrice = horsePrice;
        this.horseAge = horseAge;
        this.horseCondition = horseCondition;
        this.horseType = horseType;
        this.horseBreed = horseBreed;
        this.horseWeight = horseWeight;
    }

    public String getHorseName() {
        return horseName;
    }

    public void setHorseName(String horseName) {
        this.horseName = horseName;
    }

    public String getHorseBreed() {
        return horseBreed;
    }

    public void setHorseBreed(String horseBreed) {
        this.horseBreed = horseBreed;
    }

    public HorseType getHorseType() {
        return horseType;
    }

    public void setHorseType(HorseType horseType) {
        this.horseType = horseType;
    }

    public HorseCondition getHorseCondition() {
        return horseCondition;
    }

    public void setHorseCondition(HorseCondition horseCondition) {
        this.horseCondition = horseCondition;
    }

    public int getHorseAge() {
        return horseAge;
    }

    public void setHorseAge(int horseAge) {
        this.horseAge = horseAge;
    }

    public double getHorsePrice() {
        return horsePrice;
    }

    public void setHorsePrice(double horsePrice) {
        this.horsePrice = horsePrice;
    }

    @Override
    public String toString(){
        return String.format("%s (%s, %s) – %d years old, %s, price: $%.2f",
                horseName,
                horseBreed,
                horseType.toString().replace("_", " "),
                horseAge,
                horseCondition.toString().replace('_', ' '),
                horsePrice);
    }

    @Override
    public int compareTo(Horse o){
        return Comparator.comparing(Horse::getHorseName)
                .thenComparing(Horse::getHorseBreed)
                .thenComparingInt(Horse::getHorseAge)
                .thenComparingDouble(Horse::getHorsePrice)
                .compare(this, o);
    }
}