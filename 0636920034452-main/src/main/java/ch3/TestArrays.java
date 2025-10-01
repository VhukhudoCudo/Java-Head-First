// Declare the package name
package ch3;

class TestArrays {
  public static void main(String[] args) {
    // Create an int array to hold indices
    int[] index = new int[4];
    index[0] = 1;
    index[1] = 3;
    index[2] = 0;
    index[3] = 2;

    // Create a String array to hold island names
    String[] islands = new String[4];
    islands[0] = "Bermuda";
    islands[1] = "Fiji";
    islands[2] = "Azores";
    islands[3] = "Cozumel";

    // Initialize loop variable
    int y = 0;
    int ref;

    // Loop through the index array
    while (y < 4) {
      // Get the current index from the index array
      ref = index[y];

      // Use the ref to get the island name from islands array
      System.out.print("island = ");
      System.out.println(islands[ref]);

      // Move to the next index
      y = y + 1;
    }
  }
}
