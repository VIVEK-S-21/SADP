// Singleton Class
class LoggerService {

    // Single object
    private static LoggerService obj = null;

    // Private constructor
    private LoggerService() {
        System.out.println("Logger Service Created");
    }

    // Public static method
    public static LoggerService getInstance() {

        if (obj == null) {
            obj = new LoggerService();
        }

        return obj;
    }

    // Logger method
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

// Main Class
public class LoggerDemo {

    public static void main(String[] args) {

        LoggerService logger1 = LoggerService.getInstance();
        logger1.log("Application Started");

        LoggerService logger2 = LoggerService.getInstance();
        logger2.log("Application Running");

        System.out.println("Same Object: " + (logger1 == logger2));
    }
}