package ch6;

import java.util.ArrayList; // Import the ArrayList class from Java's util package

public class ArrayListMagnet {
  public static void main(String[] args) {
    // Create a new ArrayList of Strings
    ArrayList<String> a = new ArrayList<String>();

    // Add elements at specific indexes
    a.add(0, "zero");
    a.add(1, "one");
    a.add(2, "two");
    a.add(3, "three");

    // Print the current list: zero  one  two  three
    printList(a);

    // If the list contains "three", add "four" to the end
    if (a.contains("three")) {
      a.add("four"); // Adds at index 4
    }

    // Remove the element at index 2 ("two" will be removed)
    a.remove(2);

    // Print the list again: zero  one  three  four
    printList(a);

    // If the index of "four" is NOT at index 4, add "4.2" at index 4
    if (a.indexOf("four") != 4) {
      a.add(4, "4.2");
    }

    // Print the list: zero  one  three  four  4.2
    printList(a);

    // If the list contains "two", add "2.2" to the end
    if (a.contains("two")) {
      a.add("2.2");
    }

    // "two" was removed earlier, so this won't be added
    // Final list stays the same: zero  one  three  four  4.2
    printList(a);
  }

  // Helper method to print all elements in the ArrayList
  public static void printList(ArrayList<String> list) {
    for (String element : list) {
      System.out.print(element + "  "); // Print each element followed by two spaces
    }
    System.out.println(); // Move to next line after printing the list
  }
}

