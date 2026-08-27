import java.util.Scanner;

// Product
interface Car {
    void specification();
}

// North America Car
class NorthAmericaCar implements Car {
    public void specification() {
        System.out.println("North America Car Created");
        System.out.println("Specification: Left Hand Drive, Petrol Engine");
    }
}

// Europe Car
class EuropeCar implements Car {
    public void specification() {
        System.out.println("Europe Car Created");
        System.out.println("Specification: Left Hand Drive, Diesel Engine");
    }
}

// Abstract Factory
interface CarFactory {
    Car createCar();
}

// North America Factory
class NorthAmericaFactory implements CarFactory {
    public Car createCar() {
        return new NorthAmericaCar();
    }
}

// Europe Factory
class EuropeFactory implements CarFactory {
    public Car createCar() {
        return new EuropeCar();
    }
}

// Main Class
public class AbstractFactoryCarDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. North America Car");
        System.out.println("2. Europe Car");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        CarFactory factory;

        if (choice == 1) {
            factory = new NorthAmericaFactory();
        } else if (choice == 2) {
            factory = new EuropeFactory();
        } else {
            System.out.println("Invalid Choice");
            sc.close();
            return;
        }

        Car car = factory.createCar();
        car.specification();

        sc.close();
    }
}