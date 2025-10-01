package ch5;

// Test class to simulate and validate the behavior of the SimpleStartup game logic
public class SimpleStartupTestDrive {
  public static void main(String[] args) {
    // Create an instance of the game object
    SimpleStartup dot = new SimpleStartup();

    // Define the location of the "startup" as cells 2, 3, and 4
    int[] locations = {2, 3, 4};
    dot.setLocationCells(locations); // Set the target cells for the object

    // Simulate a user's guess (hardcoded here for testing)
    int userGuess = 2;

    // Check the result of the guess
    String result = dot.checkYourself(userGuess);

    // Default test result is "failed" unless the guess is a hit
    String testResult = "failed";
    if (result.equals("hit")) {
      testResult = "passed";
    }

    // Output whether the test passed or failed
    System.out.println(testResult);
  }
}

// The main logic class for checking guesses against a target
class SimpleStartup {
  private int[] locationCells; // Stores the positions where the startup is placed
  private int numOfHits = 0;   // Tracks how many times it's been hit

  // Method to set the location cells of the startup
  public void setLocationCells(int[] locs) {
    locationCells = locs;
  }

  // Method to evaluate a user guess against the location cells
  public String checkYourself(int guess) {
    String result = "miss"; // Default result is "miss"

    // Loop through all target cells to see if the guess matches any
    for (int cell : locationCells) {
      if (guess == cell) {
        result = "hit"; // If match found, it's a hit
        numOfHits++;    // Increment the hit counter
        break;          // Stop checking once a hit is found
      }
    }

    // If all location cells have been hit, change result to "kill"
    if (numOfHits == locationCells.length) {
      result = "kill";
    }

    // Print result to console (useful for debugging or gameplay)
    System.out.println(result);
    return result; // Return the result ("miss", "hit", or "kill")
  }
}
