public class Zoo {

    public static int feedAll(Animal[] animals) {
        int sum = 0;
        for (Animal animal : animals) {
            animal.feed();
            sum += animal.dailyFoodGrams();
        }
        return sum;
    }

    public static void startSwimming(Swimmable[] swimmers) {
        for (Swimmable swimmer : swimmers) swimmer.swim();
    }

    public static void startFlying(Flyable[] flyers) {
        for (Flyable flyable : flyers) flyable.fly();
    }

    public static void main(String[] args) {
        Animal[] animals = {
                new Lion("Leo", 120),
                new Duck("Sunny", 2, 80),
                new Penguin("Pip", 12, 70),
                new Eagle("Sky", 5, 190),
                new Dolphin("Coral", 150),
                new Duck("Rio", 3, 95)
        };

        System.out.println("The total weight of the daily feed " + feedAll(animals));

        int countSwimmers = 0;
        int countFlyers = 0;

        for (Animal animal : animals) {
            if (animal instanceof Swimmable) countSwimmers++;
            if (animal instanceof Flyable) countFlyers++;
        }

        Swimmable[] swimmers = new Swimmable[countSwimmers];
        Flyable[] flyers = new Flyable[countFlyers];

        int swimmersIndx = 0;
        int flyersIndx = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) swimmers[swimmersIndx++] = (Swimmable) animal;
            if (animal instanceof Flyable) flyers[flyersIndx++] = (Flyable) animal;
        }

        startSwimming(swimmers);
        startFlying(flyers);


    }


}