// Ceiling Fan class
class CeilingFan {

    public void high() {
        System.out.println("Ceiling Fan is ON at HIGH speed");
    }

    public void medium() {
        System.out.println("Ceiling Fan is ON at MEDIUM speed");
    }

    public void low() {
        System.out.println("Ceiling Fan is ON at LOW speed");
    }

    public void off() {
        System.out.println("Ceiling Fan is OFF");
    }
}

// Command Interface
interface Command {
    void execute();
    void undo();
}

// Command to turn fan ON
class CeilingFanOnCommand implements Command {

    CeilingFan fan;

    public CeilingFanOnCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.high();
    }

    public void undo() {
        fan.off();
    }
}

// Command to turn fan OFF
class CeilingFanOffCommand implements Command {

    CeilingFan fan;

    public CeilingFanOffCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.off();
    }

    public void undo() {
        fan.high();
    }
}

// Remote Control
class RemoteControl {

    Command command;
    Command undoCommand;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
        undoCommand = command;
    }

    public void pressUndo() {
        undoCommand.undo();
    }
}

// Main Class
public class CeilingFanTest {

    public static void main(String[] args) {

        CeilingFan fan = new CeilingFan();

        CeilingFanOnCommand fanOn =
                new CeilingFanOnCommand(fan);

        CeilingFanOffCommand fanOff =
                new CeilingFanOffCommand(fan);

        RemoteControl remote = new RemoteControl();

        // Turn Fan ON
        remote.setCommand(fanOn);
        remote.pressButton();

        // Undo ON command
        remote.pressUndo();

        // Turn Fan OFF
        remote.setCommand(fanOff);
        remote.pressButton();

        // Undo OFF command
        remote.pressUndo();
    }
}