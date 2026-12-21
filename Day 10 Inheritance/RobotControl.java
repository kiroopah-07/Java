
import java.util.Scanner;

abstract class RobotModule {
    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module ID: " + moduleId);
        System.out.println("Module Initialized");
    }

    abstract void operate();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Navigation: Moving Robot");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Object Detection: Detecting Objects");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Obstacle Avoidance: Avoiding Obstacles");
    }
}

public class RobotControl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Navigation Module ID: ");
        int id1 = sc.nextInt();

        RobotModule r1 = new Navigation(id1);
        r1.initialize();
        r1.operate();

        System.out.println();

        System.out.print("Enter Object Detection Module ID: ");
        int id2 = sc.nextInt();

        RobotModule r2 = new ObjectDetection(id2);
        r2.initialize();
        r2.operate();

        System.out.println();

        System.out.print("Enter Obstacle Avoidance Module ID: ");
        int id3 = sc.nextInt();

        RobotModule r3 = new ObstacleAvoidance(id3);
        r3.initialize();
        r3.operate();

        sc.close();
    }
}
