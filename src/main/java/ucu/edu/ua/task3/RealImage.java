package ucu.edu.ua.task3;


import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class RealImage implements MyImage {
    private JFrame frame;
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
        
        frame = new JFrame();
        ImageIcon icon = new ImageIcon(filename);
        JLabel label = new JLabel(icon);
        frame.add(label);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
    }
    
    private void loadFromDisk() {
        System.out.println("Loading image from disk: " + filename);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void display() {
        System.out.println("Displaying image: " + filename);
        frame.setVisible(true);
    }
}