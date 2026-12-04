package workbook6.reference.inheritance;

public class Constructors {

    static class Fighter {
        private String name;
        private int health;

        public Fighter(String name, int health) {
            System.out.println("1. Fighter constructor runs");
            this.name = name;
            this.health = health;
        }

        public String getName() { return name; }
        public int getHealth() { return health; }
    }

    static class Namekian extends Fighter {
        private int regenerations;

        public Namekian(String name, int regenerations) {
            super(name, 120);   // calls the Fighter constructor
            System.out.println("2. Namekian constructor runs");
            this.regenerations = regenerations;
        }

        public int getRegenerations() { return regenerations; }
    }

    public static void main(String[] args) {
        Namekian piccolo = new Namekian("Piccolo", 3);

        System.out.println(piccolo.getName() + ": " + piccolo.getHealth()
                + " health, " + piccolo.getRegenerations() + " regenerations");
    }
}