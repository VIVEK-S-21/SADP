// Implementor
interface Workshop {
    void work();
}

// Concrete Implementor 1
class Produce implements Workshop {
    public void work() {
        System.out.println("Producing Vehicle");
    }
}

// Concrete Implementor 2
class Assemble implements Workshop {
    public void work() {
        System.out.println("Assembling Vehicle");
    }
}

// Abstraction
abstract class Vehicle {
    protected Workshop w1;
    protected Workshop w2;

    Vehicle(Workshop w1, Workshop w2) {
        this.w1 = w1;
        this.w2 = w2;
    }

    abstract void manufacture();
}

// Refined Abstraction 1
class Car extends Vehicle {

    Car(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    void manufacture() {
        System.out.println("Car:");
        w1.work();
        w2.work();
    }
}

// Refined Abstraction 2
class Bike extends Vehicle {

    Bike(Workshop w1, Workshop w2) {
        super(w1, w2);
    }

    void manufacture() {
        System.out.println("Bike:");
        w1.work();
        w2.work();
    }
}

// Main Class
public class BridgeDemo {
    public static void main(String[] args) {

        Vehicle car = new Car(new Produce(), new Assemble());
        car.manufacture();

        System.out.println();

        Vehicle bike = new Bike(new Produce(), new Assemble());
        bike.manufacture();
    }
}

/* It is a design pattern that separates the abstraction (Vehicle) from its implementation (Workshop), so they can change independently. */