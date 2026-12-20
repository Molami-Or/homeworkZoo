public class Penguin extends Bird implements Swimmable{
    public Penguin(String name, int weightKG, int wingspanCm) {
        super(name, weightKG, wingspanCm);
    }

    @Override
    public int dailyFoodGrams() {
        return super.dailyFoodGrams() + 200;
    }


    @Override
    public void swim() {
        System.out.println(getName() + "swims under the ice");
    }
}