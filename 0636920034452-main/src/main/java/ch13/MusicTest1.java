package ch13;

// Import necessary classes from the Java MIDI package
import javax.sound.midi.*;

public class MusicTest1 {

  // Method to attempt to get a MIDI sequencer
  public void play() {
    try {
      // Try to get a Sequencer from the MIDI system
      Sequencer sequencer = MidiSystem.getSequencer();
      System.out.println("Successfully got a sequencer");
    } catch(MidiUnavailableException e) {
      // Handle the case when the MIDI sequencer is unavailable
      System.out.println("Bummer");
    }
  }

  // Main method to run the program
  public static void main(String[] args) {
    // Create an instance of MusicTest1
    MusicTest1 mt = new MusicTest1();
    // Call the play method to attempt to get a sequencer
    mt.play();
  }
}
