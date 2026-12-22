abstract class RobotModule {

    final int moduleId;
    String moduleName;
    RobotModule(int moduleId, String moduleName) {
        this.moduleId = moduleId;
        this.moduleName = moduleName;
    }

    void initialize() {
        System.out.println(moduleName + " module initialized.");
        System.out.println("Module ID: " + moduleId);
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int id, String name) {
        super(id, name);
    }
    void executeOperation() {
        System.out.println("Navigation: Robot is moving towards destination.");
    }
}
class ObjectDetection extends RobotModule {

    ObjectDetection(int id, String name) {
        super(id, name);
    }
    void executeOperation() {
        System.out.println("Object Detection: Detecting objects around the robot.");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id, String name) {
        super(id, name);
    }

    void executeOperation() {
        System.out.println("Obstacle Avoidance: Detecting and avoiding obstacles.");
    }
}
public class RobotControl{

    public static void main(String[] args) {

        RobotModule r1 = new Navigation(101, "Navigation");

        RobotModule r2 = new ObjectDetection(102, "Object Detection");

        RobotModule r3 = new ObstacleAvoidance(103, "Obstacle Avoidance");

        System.out.println("\n--- Navigation Module ---");
        r1.initialize();
        r1.executeOperation();
        System.out.println("\n--- Object Detection Module ---");
        r2.initialize();
        r2.executeOperation();
        System.out.println("\n--- Obstacle Avoidance Module ---");
        r3.initialize();
        r3.executeOperation();
    }
}
