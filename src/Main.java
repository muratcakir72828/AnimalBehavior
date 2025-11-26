public class Main {
    public static void main(String[] args) {

        // Array of AnimalBehavior
        AnimalBehavior[] behaviors = {
                new Dog("Rex"),
                new Pigeon("Blue"),
                new Blowfish("Spike")
        };

        System.out.println("=== Calling sleep() on each object ===");
        for (AnimalBehavior b : behaviors) {
            b.sleep();
        }

        // Array of Animals (for move() and getName())
        Animal[] animals = {
                new Dog("Rex"),
                new Pigeon("Blue"),
                new Blowfish("Spike")
        };

        System.out.println("\n=== Calling move() on each Animal ===");
        for (Animal a : animals) {
            // All animals implement AnimalMove
            ((AnimalMove) a).move();
        }

        System.out.println("\n=== Calling static name() on each Animal ===");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }
    }
}
