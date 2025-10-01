package ch15;

// Import necessary Swing and AWT classes
import javax.swing.*;
import java.awt.*;

public class Button1 {
  public static void main(String[] args) {
    // Create an instance of the Button1 class and run the GUI
    Button1 gui = new Button1();
    gui.go();
  }

  // Method to set up and display the GUI
  public void go() {
    // Create the main application window
    JFrame frame = new JFrame();

    // Create buttons labeled with compass directions
    JButton east = new JButton("East");
    JButton west = new JButton("West");
    JButton north = new JButton("North");
    JButton south = new JButton("South");
    JButton center = new JButton("Center");

    // Add buttons to the frame using BorderLayout positions
    frame.getContentPane().add(BorderLayout.EAST, east);     // Right side
    frame.getContentPane().add(BorderLayout.WEST, west);     // Left side
    frame.getContentPane().add(BorderLayout.NORTH, north);   // Top
    frame.getContentPane().add(BorderLayout.SOUTH, south);   // Bottom
    frame.getContentPane().add(BorderLayout.CENTER, center); // Center

    // Set the window size
    frame.setSize(300, 300);

    // Make the window visible
    frame.setVisible(true);
  }
}

   