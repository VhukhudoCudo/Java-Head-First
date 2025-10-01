package ch1; // Declares that this class is part of package 'ch1'

class Exercise1a {
  public static void main(String[] args) {
    int x = 1; // Initialize integer variable x with the value 1

    // Start a while loop that will run as long as x is less than 10
    while (x < 10) {
      // Check if x is greater than 3
      if (x > 3) {
        System.out.println("big x"); // If true, print "big x"
      }

      // 🔴 MISSING: x is never incremented, so the loop will run forever
    }
  }
}
