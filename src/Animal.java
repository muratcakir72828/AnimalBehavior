
    abstract class Animal {
        private String name;

        public Animal(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    class Dog extends Animal implements AnimalBehavior, AnimalMove {
        public Dog(String name) {
            super(name);
        }

        @Override
        public void sleep() {
            System.out.println("Dog sleeps.");
        }

        @Override
        public void move() {
            System.out.println("Dog runs!");
        }
    }

    class Pigeon extends Animal implements AnimalBehavior, AnimalMove {
        public Pigeon(String name) {
            super(name);
        }

        @Override
        public void sleep() {
            System.out.println("Pigeon sleeps.");
        }

        @Override
        public void move() {
            System.out.println("Pigeon flies!");
        }
    }

    class Blowfish extends Animal implements AnimalBehavior, AnimalMove {
        public Blowfish(String name) {
            super(name);
        }

        @Override
        public void sleep() {
            System.out.println("Blowfish sleeps.");
        }

        @Override
        public void move() {
            System.out.println("Blowfish swims!");
        }
    }


