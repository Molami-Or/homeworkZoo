public abstract class Bird extends Animal {
    private int wingspanCm;

    public Bird(String name, int weightKG, int wingspanCm) {
        super(name, weightKG);
        this.wingspanCm = wingspanCm;
    }

    @Override
    public int dailyFoodGrams() {
        return 1000;
    }

    public int getWingspanCm() {
        return wingspanCm;
    }
}