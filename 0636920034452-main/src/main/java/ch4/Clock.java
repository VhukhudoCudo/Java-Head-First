package ch4;

// Define the Clock class
class Clock {
  // Instance variable to hold the time
  String time;

  // Method to set the time
  void setTime(String t) {
    time = t;
  }

  // Method to get the time
  String getTime() {
    return time;
  }
}

// Class to test the Clock class functionality
class ClockTestDrive {
  public static void main(String[] args) {
    // Create a new Clock object
    Clock c = new Clock();

    // Set the time to "1245"
    c.setTime("1245");

    // Get the time from the Clock object
    String tod = c.getTime();

    // Print the time to the console
    System.out.println("time: " + tod);
  }
}

// Summary:
// This program defines a simple `Clock` class that can store and retrieve a time value as a String.
// It includes a test class `ClockTestDrive` with a main method that sets and displays the time.