abstract class CloudFile {
    String fileName;
    double fileSize;
    static final double MAX_SIZE = 1000;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }
    abstract double calculateStorageCost();

    void validateFile() {
        if (fileSize <= MAX_SIZE && fileSize > 0) {
            System.out.println("File validation: Successful");
        } else {
            System.out.println("File validation: Failed");
        }
    }

    void displayFile() {
        System.out.println("\nFile Name: " + fileName);
        System.out.println("File Size: " + fileSize + " MB");

        validateFile();

        if (fileSize > 0 && fileSize <= MAX_SIZE) {
            System.out.println("Storage Cost: Rs." +calculateStorageCost());
        }
    }
}


class ImageFile extends CloudFile {

    ImageFile(String name, double size) {
        super(name, size);
    }
    double calculateStorageCost() {
        return fileSize * 0.5;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String name, double size) {
        super(name, size);
    }
    double calculateStorageCost() {
        return fileSize * 2.0;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String name, double size) {
        super(name, size);
    }
    double calculateStorageCost() {
        return fileSize * 0.2;
    }
}

public class CloudStorage {

    public static void main(String[] args) {

        CloudFile f1 = new ImageFile("Photo.jpg", 100);

        CloudFile f2 = new VideoFile("Movie.mp4", 500);

        CloudFile f3 = new DocumentFile("Notes.pdf", 50);

        f1.displayFile();
        f2.displayFile();
        f3.displayFile();
    }
}
