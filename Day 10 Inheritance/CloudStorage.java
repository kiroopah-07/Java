
import java.util.Scanner;

abstract class StorageFile {
    final double MAX_SIZE = 1000;
    double size;

    StorageFile(double size) {
        this.size = size;
    }

    void validate() {
        if (size <= MAX_SIZE) {
            System.out.println("File is Valid");
        } else {
            System.out.println("File Size Exceeded");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends StorageFile {
    ImageFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 2;
    }
}

class VideoFile extends StorageFile {
    VideoFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 5;
    }
}

class DocumentFile extends StorageFile {
    DocumentFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size;
    }
}

public class CloudStorage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Image File Size: ");
        double s1 = sc.nextDouble();

        StorageFile f1 = new ImageFile(s1);

        f1.validate();
        if (s1 <= 1000 && s1 >= 0) {
            System.out.println("Image Storage Cost: " + f1.calculateCost());
        }

        System.out.println();

        System.out.print("Enter Video File Size: ");
        double s2 = sc.nextDouble();

        StorageFile f2 = new VideoFile(s2);

        f2.validate();
        if (s2 <= 1000 && s2 >= 0) {
            System.out.println("Video Storage Cost: " + f2.calculateCost());
        }

        System.out.println();

        System.out.print("Enter Document File Size: ");
        double s3 = sc.nextDouble();

        StorageFile f3 = new DocumentFile(s3);

        f3.validate();
        if (s3 <= 1000 && s3 >= 0) {
            System.out.println("Document Storage Cost: " + f3.calculateCost());
        }

        sc.close();
    }
}
