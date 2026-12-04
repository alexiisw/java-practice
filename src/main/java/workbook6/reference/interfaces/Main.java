package workbook6.reference.interfaces;

// Define Valuable interface
interface Valuable {
    double getValue();
}

// Class implementing Valuable
class Diamond implements Valuable {
    private double carats;
    private double pricePerCarat;

    public Diamond(double carats, double pricePerCarat) {
        this.carats = carats;
        this.pricePerCarat = pricePerCarat;
    }

    @Override
    public double getValue() {
        return carats * pricePerCarat;
    }
}

// Another class implementing Valuable
class House implements Valuable {
    private double marketValue;

    public House(double marketValue) {
        this.marketValue = marketValue;
    }

    @Override
    public double getValue() {
        return marketValue;
    }
}

// Use interface polymorphism
public class Main {
    public static void main(String[] args) {

        Diamond ring = new Diamond(2.5, 5000);
        House home = new House(350000);

        // Both can be treated as Valuable!
        Valuable asset1 = ring;
        Valuable asset2 = home;

        System.out.println("Ring value: $" + asset1.getValue());
        System.out.println("House value: $" + asset2.getValue());

        // Can put different types in array/list!
        Valuable[] assets = {ring, home};
        double totalValue = 0;
        for (Valuable asset : assets) {
            totalValue += asset.getValue();
        }
        System.out.println("Total portfolio value: $" + totalValue);
    }
}

            /* Output:
            Ring value: $12500.0
            House value: $350000.0
            Total portfolio value: $362500.0
            */

