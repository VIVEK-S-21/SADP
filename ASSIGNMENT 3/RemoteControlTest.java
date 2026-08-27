// Command interface
interface Command {
    void execute();
    void undo();
}

// No command
class NoCommand implements Command {

    public void execute() {
    }

    public void undo() {
    }
}

// Light receiver
class Light {

    String location;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        System.out.println(location + " light is ON");
    }

    public void off() {
        System.out.println(location + " light is OFF");
    }
}

// Light ON command
class LightOnCommand implements Command {

    Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.on();
    }

    public void undo() {
        light.off();
    }
}

// Light OFF command
class LightOffCommand implements Command {

    Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.off();
    }

    public void undo() {
        light.on();
    }
}

// Garage Door receiver
class GarageDoor {

    public void up() {
        System.out.println("Garage door is OPEN");
    }

    public void down() {
        System.out.println("Garage door is CLOSED");
    }
}

// Garage door open command
class GarageDoorOpenCommand implements Command {

    GarageDoor garageDoor;

    public GarageDoorOpenCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    public void execute() {
        garageDoor.up();
    }

    public void undo() {
        garageDoor.down();
    }
}

// Stereo receiver
class Stereo {

    public void on() {
        System.out.println("Stereo is ON");
    }

    public void off() {
        System.out.println("Stereo is OFF");
    }

    public void setCD() {
        System.out.println("Stereo is set for CD");
    }

    public void setVolume(int volume) {
        System.out.println("Stereo volume set to " + volume);
    }
}

// Stereo ON command
class StereoOnWithCDCommand implements Command {

    Stereo stereo;

    public StereoOnWithCDCommand(Stereo stereo) {
        this.stereo = stereo;
    }

    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(11);
    }

    public void undo() {
        stereo.off();
    }
}

// Remote Control
class RemoteControl {

    Command[] onCommands;
    Command[] offCommands;

    Command undoCommand;

    public RemoteControl() {

        onCommands = new Command[3];
        offCommands = new Command[3];

        Command noCommand = new NoCommand();

        for (int i = 0; i < 3; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }

        undoCommand = noCommand;
    }

    public void setCommand(int slot,
                           Command onCommand,
                           Command offCommand) {

        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void onButtonWasPushed(int slot) {

        onCommands[slot].execute();
        undoCommand = onCommands[slot];
    }

    public void offButtonWasPushed(int slot) {

        offCommands[slot].execute();
        undoCommand = offCommands[slot];
    }

    public void undoButtonWasPushed() {

        undoCommand.undo();
    }

    public String toString() {

        StringBuilder stringBuilder =
                new StringBuilder();

        stringBuilder.append("\n----- Remote Control -----\n");

        for (int i = 0; i < onCommands.length; i++) {

            stringBuilder.append("[slot ")
                    .append(i)
                    .append("] ")
                    .append(onCommands[i].getClass().getSimpleName())
                    .append("    ")
                    .append(offCommands[i].getClass().getSimpleName())
                    .append("\n");
        }

        return stringBuilder.toString();
    }
}

// Main class
public class RemoteControlTest {

    public static void main(String[] args) {

        RemoteControl remoteControl =
                new RemoteControl();

        Light livingRoomLight =
                new Light("Living Room");

        GarageDoor garageDoor =
                new GarageDoor();

        Stereo stereo =
                new Stereo();

        LightOnCommand lightOn =
                new LightOnCommand(livingRoomLight);

        LightOffCommand lightOff =
                new LightOffCommand(livingRoomLight);

        GarageDoorOpenCommand garageOpen =
                new GarageDoorOpenCommand(garageDoor);

        StereoOnWithCDCommand stereoOn =
                new StereoOnWithCDCommand(stereo);

        remoteControl.setCommand(0, lightOn, lightOff);
        remoteControl.setCommand(1, garageOpen,
                new NoCommand());
        remoteControl.setCommand(2, stereoOn,
                new NoCommand());

        System.out.println(remoteControl);

        // Light
        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        remoteControl.undoButtonWasPushed();

        System.out.println();

        // Garage
        remoteControl.onButtonWasPushed(1);
        remoteControl.undoButtonWasPushed();

        System.out.println();

        // Stereo
        remoteControl.onButtonWasPushed(2);
        remoteControl.undoButtonWasPushed();
    }
}