public abstract class Animal {
    private String name;
    private int weightKG;

    public Animal(String name, int weightKG) {
        this.name = name;
        this.weightKG = weightKG;
    }

    public abstract int dailyFoodGrams();

    public final void feed() {
        System.out.println(name + " eats " + dailyFoodGrams() + "g");
    }


    public String getName() {
        return name;
    }

    public int getWeightKG() {
        return weightKG;
    }
}