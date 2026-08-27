// Target Interface
interface BeatModel {
    void initialize();
    void on();
    void off();
    int getRate();
}

// Adaptee
class HeartModel {
    private int heartRate = 72;

    public void start() {
        System.out.println("Heart started.");
    }

    public void stop() {
        System.out.println("Heart stopped.");
    }

    public int getHeartRate() {
        return heartRate;
    }
}

// Adapter
class HeartAdapter implements BeatModel {
    private HeartModel heart;

    HeartAdapter(HeartModel heart) {
        this.heart = heart;
    }

    public void initialize() {
        System.out.println("Initializing Heart Model...");
    }

    public void on() {
        heart.start();
    }

    public void off() {
        heart.stop();
    }

    public int getRate() {
        return heart.getHeartRate();
    }
}

// Main Class
public class AdapterDemo2 {
    public static void main(String[] args) {

        HeartModel heart = new HeartModel();

        BeatModel beat = new HeartAdapter(heart);

        beat.initialize();
        beat.on();

        System.out.println("Heart Rate: " + beat.getRate() + " BPM");

        beat.off();
    }
}