public class Dolphin extends Animal implements Swimmable{
    public Dolphin(String name, int weightKG) {
        super(name, weightKG);
    }

    @Override
    public int dailyFoodGrams() {
        return 60;
    }

    @Override
    public void swim() {
        System.out.println(getName() + " dives underwater");
    }
}