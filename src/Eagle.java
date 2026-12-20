public class Eagle extends Bird implements Flyable{
    public Eagle(String name, int weightKG, int wingspanCm) {
        super(name, weightKG, wingspanCm);
    }

    @Override
    public void fly() {
        System.out.println(getName() + "soars high " + '(' + getWingspanCm() + "cm)");
    }
}