package ucu.edu.ua.task3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Creating proxy images");
        MyImage image1 = new ProxyImage("photo1.jpg");
        MyImage image2 = new ProxyImage("photo2.jpg");

        System.out.println("images created but not loaded");
        
        System.out.println("Displaying image1 for the first time");
        image1.display();
        
        System.out.println("Displaying image1 again");
        image1.display();
        
        System.out.println("Displaying image2 for the first time");
        image2.display();
    }
}