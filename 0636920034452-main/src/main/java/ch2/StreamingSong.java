// Define the package name for organization
package ch2;

// Define a class representing a streaming song
class StreamingSong {
  // Declare song properties
  String title;
  String artist;
  int duration; // in minutes

  // Method to simulate playing the song
  void play() {
    System.out.println("Playing song");
  }

  // Method to print song details
  void printDetails() {
    System.out.println("This is " + title + " by " + artist + " which will play for the next " + duration + " minutes.");
  }
}

// A separate class containing the main method to test StreamingSong
class StreamingSongTestDrive {
  public static void main(String[] args) {
    // Create a new instance of StreamingSong
    StreamingSong song = new StreamingSong();

    // Set the song's properties
    song.artist = "The Beatles";
    song.title = "#Come Together#";
    song.duration = 5;

    // Call the play method
    song.play();

    // Print the song's details
    song.printDetails();
  }
}
