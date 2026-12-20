public class Duck extends Bird implements Flyable, Swimmable{
    public Duck(String name, int weightKG, int wingspanCm) {
        super(name, weightKG, wingspanCm);
    }

    @Override
    public void swim() {
        System.out.println(getName() + "paddles on the water");
    }


    @Override
    public void fly() {
        System.out.println(getName() + "flies low " + '(' + getWingspanCm() + "cm)");
    }
}