package workbook6.reference.inheritance;

public class OverrideDemo {

    static class Fighter {
        private String name;

        public Fighter(String name) { this.name = name; }
        public String getName() { return name; }

        public void attack() {
            System.out.println(name + " throws a punch.");
        }
    }

    static class Saiyan extends Fighter {
        public Saiyan(String name) { super(name); }

        @Override
        public void attack() {
            System.out.println(getName() + " fires a Kamehameha!");
        }
    }

    static class Namekian extends Fighter {
        public Namekian(String name) { super(name); }

        @Override
        public void attack() {
            super.attack();   // first do what every fighter does
            System.out.println(getName() + " follows up with a Special Beam Cannon!");
        }
    }

    public static void main(String[] args) {
        Fighter rookie = new Fighter("Rookie");
        Saiyan goku = new Saiyan("Goku");
        Namekian piccolo = new Namekian("Piccolo");

        rookie.attack();
        goku.attack();
        piccolo.attack();
    }
}
