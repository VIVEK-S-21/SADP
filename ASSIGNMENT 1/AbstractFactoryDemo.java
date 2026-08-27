import java.util.Scanner;

interface Camera {
    void takePhoto();
}

interface VideoRecorder {
    void recordVideo();
}

class AndroidCamera implements Camera {
    public void takePhoto() {
        System.out.println("Photo Captured");
    }
}

class AndroidVideo implements VideoRecorder {
    public void recordVideo() {
        System.out.println("Video Recording Started");
    }
}

interface MobileFactory {
    Camera getCamera();
    VideoRecorder getVideoRecorder();
}

class AndroidFactory implements MobileFactory {

    public Camera getCamera() {
        return new AndroidCamera();
    }

    public VideoRecorder getVideoRecorder() {
        return new AndroidVideo();
    }
}

public class AbstractFactoryDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MobileFactory factory = new AndroidFactory();

        System.out.println("1. Take Photo");
        System.out.println("2. Record Video");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            factory.getCamera().takePhoto();
        } else if (choice == 2) {
            factory.getVideoRecorder().recordVideo();
        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}