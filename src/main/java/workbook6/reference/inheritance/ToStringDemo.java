package workbook6.reference.inheritance;

public class ToStringDemo {

    static class Fighter {
        private String name;
        private int health;

        public Fighter(String name, int health) {
            this.name = name;
            this.health = health;
        }

        @Override
        public String toString() {
            return name + " (" + health + " HP)";
        }
    }

    public static void main(String[] args) {
        Fighter fighter = new Fighter("Goku", 70);
        System.out.println(fighter);   // println calls toString() for you
    }
}
