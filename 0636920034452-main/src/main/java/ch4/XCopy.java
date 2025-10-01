package ch4;

// Class definition
class XCopy {

  // Main method — program entry point
  public static void main(String[] args) {
    int orig = 42; // Declare and initialize original integer
    XCopy x = new XCopy(); // Create an instance of XCopy

    // Call the go() method with orig as argument
    int y = x.go(orig);

    // Print both original and returned value
    System.out.println(orig + " " + y); // Outputs: 42 84
  }

  // Method that takes an int, doubles it, and returns the result
  int go(int arg) {
    arg = arg * 2; // Double the value
    return arg; // Return the doubled value
  }
}