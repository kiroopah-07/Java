
import java.util.Scanner;

abstract class Device {
    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    void switchOff() {
        System.out.println("Device Switched OFF");
    }

    abstract void switchOn();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light is ON");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan is ON");
    }
}

class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Air Conditioner is ON");
    }
}

public class SmartHome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Light Device ID: ");
        int id1 = sc.nextInt();

        Device d1 = new Light(id1);

        System.out.println("Device ID: " + id1);
        d1.switchOn();
        d1.switchOff();

        System.out.println();

        System.out.print("Enter Fan Device ID: ");
        int id2 = sc.nextInt();

        Device d2 = new Fan(id2);

        System.out.println("Device ID: " + id2);
        d2.switchOn();
        d2.switchOff();

        System.out.println();

        System.out.print("Enter AC Device ID: ");
        int id3 = sc.nextInt();

        Device d3 = new AirConditioner(id3);

        System.out.println("Device ID: " + id3);
        d3.switchOn();
        d3.switchOff();

        sc.close();
    }
}
