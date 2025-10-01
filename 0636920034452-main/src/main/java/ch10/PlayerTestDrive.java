package ch10;

// Player class to track number of Player instances
class Player {
  static int playerCount = 0; // Static variable shared across all instances
  private String name;        // Instance variable for each player's name

  // Constructor to initialize name and increment the player count
  public Player(String n) {
    name = n;
    playerCount++;  // Increments static count each time a Player is created
  }
}

// Main class to test the Player class
public class PlayerTestDrive {
  public static void main(String[] args) {
    // Print playerCount before any Player is created (should be 0)
    System.out.println(Player.playerCount);

    // Create a new Player instance
    Player one = new Player("Tiger Woods");

    // Print playerCount again (should now be 1)
    System.out.println(Player.playerCount);
  }
}
