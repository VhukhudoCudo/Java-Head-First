package ch1; // Declares the package name

import java.io.FileNotFoundException; // Imports the exception for file handling

// Main class
public class FirstJavaClass {
  // Static variable accessible to all static methods in the class
  private static int x;

  // Main method - program entry point
  public static void main(String[] args) {
    int size = 27; // Local variable for the size
    String name = "Fido"; // Local variable for the dog's name

    // Create a Dog object with the name and size
    Dog myDog = new Dog(name, size);

    // Set x to size - 5
    x = size - 5;

    // If x is less than 15, make the dog bark 8 times
    if (x < 15) myDog.bark(8);

    // Loop while x > 3 (infinite loop since x is not updated inside)
    while (x > 3) {
      myDog.play(); // Dog plays
    }

    // Declare and initialize an array of integers
    int[] numList = {2, 4, 6, 8};

    // Print greetings and the dog's name
    System.out.print("Hello");
    System.out.print("Dog: " + name);

    // Convert string "8" to integer
    String num = "8";
    int z = Integer.parseInt(num);

    // Try to read a file and handle the potential FileNotFoundException
    try {
      readTheFile("myFile.txt");
    }
    catch (FileNotFoundException ex) {
      System.out.print("File not found."); // Message if the file is not found
    }
  }

  // Method that simulates reading a file, currently empty
  private static void readTheFile(String s) throws FileNotFoundException {
    // File reading logic would go here
  }
}

// Dog class representing a dog with name and size
class Dog {
  private final String name; // Dog's name
  private final int size;    // Dog's size

  // Constructor to initialize the Dog object
  public Dog(String name, int size) {
    this.name = name;
    this.size = size;
  }

  // Method to simulate barking, currently not implemented
  public void bark(int i) {
    // Bark logic would go here
  }

  // Method to simulate playing, currently not implemented
  public void play() {
    // Play logic would go here
  }
}
