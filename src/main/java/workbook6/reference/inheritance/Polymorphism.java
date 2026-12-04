package workbook6.reference.inheritance;

import java.util.ArrayList;

public class Polymorphism {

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
        private int superSaiyanLevel = 0;

        public void goSuperSaiyan() {
            superSaiyanLevel++;
            System.out.println(getName() + " goes Super Saiyan! Level: " + superSaiyanLevel);
        }

        @Override
        public void attack() {
            System.out.println(getName() + " fires a Kamehameha!");
        }
    }

    static class Namekian extends Fighter {
        public Namekian(String name) { super(name); }

        @Override
        public void attack() {
            System.out.println(getName() + " fires a Special Beam Cannon!");
        }
    }

    public static void main(String[] args) {
        ArrayList<Fighter> team = new ArrayList<>();
        team.add(new Fighter("Rookie"));
        team.add(new Saiyan("Goku"));
        team.add(new Namekian("Piccolo"));

        for (Fighter fighter : team) {
            fighter.attack();   // Java picks the right version while the program runs

            if (fighter instanceof Saiyan) {
                Saiyan saiyan = (Saiyan) fighter;   // downcast: treat this fighter as a Saiyan
                saiyan.goSuperSaiyan();
            } // simpler way: if (fighter instanceof Saiyan saiyan) {saiyan.goSuperSaiyan();}
        }
    }
}
