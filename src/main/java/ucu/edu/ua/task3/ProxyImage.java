package ucu.edu.ua.task3;

public class ProxyImage implements MyImage {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
        System.out.println("ProxyImage created for: " + filename);
    }

    @Override
    public void display() {
        if (realImage == null) {
            System.out.println("Creating RealImage");
            realImage = new RealImage(filename);
        } else {
            System.out.println("Image already loaded");
        }
        realImage.display();
    }
}
