package ch1; // Declares the package location

// Class named DooBee
public class DooBee {
  // Main method - entry point of the program
  public static void main(String[] args) {
    int x = 1; // Initialize counter variable

    // Loop runs while x is less than 3
    while (x < 3) {
      System.out.print("Doo"); // Print "Doo" without newline
      System.out.print("Bee"); // Print "Bee" without newline
      x = x + 1; // Increment x by 1
    }

    // After the loop, if x is exactly 3
    if (x == 3) {
      System.out.print("Do"); // Print final "Do" to complete the pattern
    }
  }
}

//public static void main(String[] args) {
//  int x = 1; // Start with x = 1
//
//  // Loop while x is less than 3
//  while (x < 3) {
//    System.out.print("Doo"); // Print "Doo"
//    System.out.print("Bee"); // Print "Bee"
//    x = x + 1; // Increment x
//  }
//
//  // When x equals 3, print "Do"
//  if (x == 3) {
//    System.out.print("Do");
//  }
//}