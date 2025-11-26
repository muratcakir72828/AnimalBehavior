public class Main {
    public static void main(String[] args) {

        AnimalBehavior[] behaviors = {
                new Dog("Rex"),
                new Pigeon("Blue"),
                new Blowfish("Spike")
        };

        System.out.println("=== Calling sleep() on each object ===");
        for (AnimalBehavior b : behaviors) {
            b.sleep();
        }

        Animal[] animals = {
                new Dog("Rex"),
                new Pigeon("Blue"),
                new Blowfish("Spike")
        };

        System.out.println("\n=== Calling move() on each Animal ===");
        for (Animal a : animals) {

            ((AnimalMove) a).move();
        }

        System.out.println("\n=== Calling static name() on each Animal ===");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }
    }
}
