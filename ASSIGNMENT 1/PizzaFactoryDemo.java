import java.util.Scanner;

// Parent Class
class Pizza {

    void prepare() {
        System.out.println("Preparing Pizza");
    }

    void bake() {
        System.out.println("Baking Pizza");
    }

    void cut() {
        System.out.println("Cutting Pizza");
    }

    void box() {
        System.out.println("Boxing Pizza");
    }
}

// New York Pizza
class NyStyleCheesePizza extends Pizza {

    NyStyleCheesePizza() {
        System.out.println("New York Style Cheese Pizza Created");
    }
}

// Chicago Pizza
class ChicagoStyleCheesePizza extends Pizza {

    ChicagoStyleCheesePizza() {
        System.out.println("Chicago Style Cheese Pizza Created");
    }
}

// Factory Class
class PizzaStore {

    Pizza createPizza(String type) {

        if (type.equalsIgnoreCase("NY")) {
            return new NyStyleCheesePizza();
        }
        else if (type.equalsIgnoreCase("Chicago")) {
            return new ChicagoStyleCheesePizza();
        }
        else {
            return null;
        }
    }

    void orderPizza(String type) {

        Pizza p = createPizza(type);

        if (p != null) {
            p.prepare();
            p.bake();
            p.cut();
            p.box();
        }
        else {
            System.out.println("Invalid Pizza Type!");
        }
    }
}

// Main Class
public class PizzaFactoryDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PizzaStore store = new PizzaStore();

        System.out.println("Choose Pizza Type:");
        System.out.println("1. NY");
        System.out.println("2. Chicago");

        System.out.print("Enter Pizza Type: ");
        String type = sc.next();

        store.orderPizza(type);

        sc.close();
    }
}