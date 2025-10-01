package ch5;

public class SimpleStartupGame {
  public static void main(String[] args) {
    int numOfGuesses = 0; // Count how many guesses the player makes

    GameHelper helper = new GameHelper(); // Object to handle user input

    SimpleStartup theStartup = new SimpleStartup(); // Create the game object

    // Randomly pick a starting location from 0 to 4 (max is 4 to fit 3-long ship in a 7-slot grid)
    int randomNum = (int) (Math.random() * 5);

    // Set the 3 consecutive locations for the startup
    int[] locations = {randomNum, randomNum + 1, randomNum + 2};
    theStartup.setLocationCells(locations);

    boolean isAlive = true; // Flag to keep game running

    // Game loop
    while (isAlive) {
      int guess = helper.getUserInput("enter a number"); // Get user's guess

      String result = theStartup.checkYourself(guess); // Check guess result
      numOfGuesses++; // Increment guess counter

      if (result.equals("kill")) { // If ship is sunk
        isAlive = false;
        System.out.println("You took " + numOfGuesses + " guesses");
      }
    } // end while
  } // end main
}
