package workbook6.reference.inheritance;

public class AbstractDemo {

    static abstract class Fighter {
        private String name;

        public Fighter(String name) { this.name = name; }
        public String getName() { return name; }

        public abstract void attack();   // no body: every child must write its own
    }

    static class Saiyan extends Fighter {
        public Saiyan(String name) { super(name); }

        @Override
        public void attack() {
            System.out.println(getName() + " fires a Kamehameha!");
        }
    }

    static class Android extends Fighter {
        public Android(String name) { super(name); }

        @Override
        public void attack() {
            System.out.println(getName() + " fires an energy blast!");
        }
    }

    public static void main(String[] args) {
        // Fighter nobody = new Fighter("Nobody");   // ERROR: Fighter is abstract

        Fighter[] team = { new Saiyan("Goku"), new Android("Android 18") };
    //an abstract class can still be used as a variable type, which is why the Fighter[] array works.

        for (Fighter fighter : team) {
            fighter.attack();
        }
    }
}
