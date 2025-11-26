
    interface AnimalBehavior {
        void sleep();
    }

    interface AnimalMove {
        default void move() {
            System.out.println("Animal moves in a general way.");
        }
    }

    interface AnimalName {
        static void name(String name) {
            System.out.println("Animal name: " + name);
        }
    }


