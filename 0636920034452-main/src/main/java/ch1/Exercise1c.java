package ch1; // Declares the package name

// Class definition
class Exercise1c {
  // method declaration intentionally missing in exercise

  // This is the main method — the program starts running here
  public static void main(String[] args) {
    int x = 5; // Initialize x with the value 5

    // Loop runs while x is greater than 1
    while (x > 1) {
      x = x - 1; // Decrease x by 1 in each iteration

      // If x becomes less than 3, print "small x"
      if (x < 3) {
        System.out.println("small x");
      }
    }
  }
}
