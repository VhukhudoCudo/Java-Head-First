package ch1; // Declares that this class belongs to package 'ch1'

// Class declaration
// Note: Your comment says this was "intentionally missing" in the exercise — but it's present here as 'Exercise1b'

public class Exercise1b {
  public static void main(String[] args) {
    int x = 5; // Initialize x with the value 5

    // Loop runs while x is greater than 1
    while (x > 1) {
      x = x - 1; // Decrease x by 1 in each iteration

      // Check if x is less than 3
      if (x < 3) {
        System.out.println("small x"); // Print "small x" if condition is true
      }
    }
  }
}
