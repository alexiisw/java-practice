package workbook6.reference.inheritance;

public class Inheritance {

    static class Fighter {
        private String name;
        private int health = 100;

        public void setName(String name) { this.name = name; }
        public String getName() { return name; }
        public int getHealth() { return health; }

        public void takeDamage(int amount) {
            health -= amount;
        }
    }

    static class Saiyan extends Fighter {
        private int superSaiyanLevel = 0;

        public void goSuperSaiyan() {
            superSaiyanLevel++;
            System.out.println(getName() + " goes Super Saiyan! Level: " + superSaiyanLevel);
        }
    }

    public static void main(String[] args) {
        Saiyan goku = new Saiyan();
        goku.setName("Goku");   // inherited from Fighter
        goku.takeDamage(30);    // inherited from Fighter
        goku.goSuperSaiyan();   // Saiyan's own method

        System.out.println(goku.getName() + " has " + goku.getHealth() + " health left.");
    }
}
