// Singleton Class
class Singleton {

    // Only one object
    private static Singleton obj = null;

    // Private constructor
    private Singleton() {
        System.out.println("Singleton Object Created");
    }

    // Method to get object
    public static synchronized Singleton getInstance() {

        if (obj == null) {
            obj = new Singleton();
        }

        return obj;
    }
}

// Thread Class
class MyThread extends Thread {

    public void run() {

        Singleton s = Singleton.getInstance();
        System.out.println(s);
    }
}

// Main Class
public class SingletonDemo {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();
    }
}