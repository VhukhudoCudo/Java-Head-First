package ch14;

// Import necessary Swing and AWT classes
import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {

  // Override the paintComponent method to do custom drawing
  public void paintComponent(Graphics g) {
    // Cast Graphics to Graphics2D for advanced drawing
    Graphics2D g2d = (Graphics2D) g;

    // Create a gradient from blue to orange, starting at (70,70) and ending at (150,150)
    GradientPaint gradient = new GradientPaint(70, 70, Color.blue, 150, 150, Color.orange);

    // Set the paint to the gradient and fill an oval using it
    g2d.setPaint(gradient);
    g2d.fillOval(70, 70, 100, 100); // Draws a 100x100 oval starting at (70,70)
  }

  public static void main(String[] args) {
    // Create a JFrame (main window)
    JFrame frame = new JFrame();

    // Add an instance of the custom panel with gradient drawing
    frame.add(new GradientPanel());

    // Ensure the program exits when the window is closed
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Set the size of the window
    frame.setSize(300, 300);

    // Make the window visible
    frame.setVisible(true);
  }
}

