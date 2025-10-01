package ch11; // Declares the package name as 'ch11'

import java.util.*; // Imports all classes from java.util, including Map and HashMap

public class TestMap {
  public static void main(String[] args) {
    // Creates a new HashMap with String keys and Integer values
    Map<String, Integer> scores = new HashMap<>();

    // Adds key-value pairs to the map
    scores.put("Kathy", 42);
    scores.put("Bert", 343);
    scores.put("Skyler", 420);

    // Prints the entire map: {Kathy=42, Bert=343, Skyler=420}
    System.out.println(scores);

    // Retrieves and prints the value associated with the key "Bert": 343
    System.out.println(scores.get("Bert"));
  }
}
