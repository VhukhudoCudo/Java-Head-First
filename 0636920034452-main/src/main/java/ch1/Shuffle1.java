package ch1; // Package declaration

// Class Shuffle1
class Shuffle1 {
  public static void main(String[] args) {

    int x = 3; // Initialize x to 3

    // Start a loop that runs while x is greater than 0
    while (x > 0) {

      // If x is greater than 2, print "a"
      if (x > 2) {
        System.out.print("a");
      }

      // Decrease x by 1
      x = x - 1;

      // Print a dash after reducing x
      System.out.print("-");

      // If x is exactly 2 after the decrement, print "b c"
      if (x == 2) {
        System.out.print("b c");
      }

      // If x is 1, print "d" and decrement x again
      if (x == 1) {
        System.out.print("d");
        x = x - 1; // Now x becomes 0, so the loop will end
      }
    }
  }
}
