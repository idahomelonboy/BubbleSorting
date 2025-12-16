public class Main {
    static class Horse {
        private String name;
        private int speed;
        private int energy;

        public Horse(String name, int speed) {
            this.name = name;
            this.speed = speed;
            this.energy = 100;
        }

        public void train() {
            speed += 1;
            energy -= 10;
            System.out.println(name + " trained. Speed: " + speed + ", Energy: " + energy);
        }
    }

    public static void main(String[] args) {
        Horse horse1 = new Horse("Frank", 1);
        Horse horse2 = new Horse("Carl", 5);
        Horse horse3 = new Horse("McQueen", 2);

        horse1.train();
        horse2.train();
        horse3.train();
    }
}
