public class Lion extends Animal{

    public Lion(String name, int weightKG) {
        super(name, weightKG);
    }

    @Override
    public int dailyFoodGrams() {
        return 50;
    }
}