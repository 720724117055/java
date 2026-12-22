
abstract class SmartDevice {

    private final int deviceId;

    // Constructor
    SmartDevice(int deviceId) {
        this.deviceId = deviceId;
    }

    // Common device identification method
    static void identifyDevice(int id) {
        System.out.println("Device ID: " + id);
    }

    // Common ON operation
    abstract void switchOn();

    // Common OFF operation
    void switchOff() {
        System.out.println("Device switched OFF.");
    }

    // Display device ID
    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }
}

// Light class
class Light extends SmartDevice {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is switched ON.");
        System.out.println("Light is glowing.");
    }
}

// Fan class
class Fan extends SmartDevice {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is switched ON.");
        System.out.println("Fan is rotating.");
    }
}

// Air Conditioner class
class AirConditioner extends SmartDevice {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is switched ON.");
        System.out.println("Cooling the room...");
    }
}

public class Smarthome{

    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner ac = new AirConditioner(103);

        System.out.println("----- LIGHT -----");
        SmartDevice.identifyDevice(101);
        l.displayId();
        l.switchOn();
        l.switchOff();

        System.out.println("\n----- FAN -----");
        SmartDevice.identifyDevice(102);
        f.displayId();
        f.switchOn();
        f.switchOff();

        System.out.println("\n----- AIR CONDITIONER -----");
        SmartDevice.identifyDevice(103);
        ac.displayId();
        ac.switchOn();
        ac.switchOff();
    }
}
