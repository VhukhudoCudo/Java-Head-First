package ch12;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LimitWithStream {

  public static void main(String[] args) {
    streamExamples(); // Calls a static method demonstrating a basic stream limit
  }

  // Demonstrates using limit without a terminal operation — won't print actual elements
  static void streamExamples() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
    Stream<String> stream = strings.stream();
    Stream<String> limit = stream.limit(4);
    // This prints a reference to the stream, not the contents (no terminal operation)
    System.out.println("limit = " + limit);
  }

  // Demonstrates using limit followed by a terminal operation: count()
  void limitWithCountTerminal() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
    Stream<String> stream = strings.stream();
    Stream<String> limit = stream.limit(4);
    long result = limit.count(); // Counts how many elements are in the limited stream
    System.out.println("result = " + result);
  }

  // Demonstrates collecting the limited stream into a list
  void limitWithCollect() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
    Stream<String> stream = strings.stream();
    Stream<String> limit = stream.limit(4);
    List<String> result = limit.collect(Collectors.toList()); // Collects first 4 elements
    System.out.println("result = " + result);
  }

  // Shows chaining limit directly after stream creation
  void limitAsStream() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
    List<String> result = strings.stream()
            .limit(4)
            .collect(Collectors.toList());
    System.out.println("result = " + result);
  }

  // Demonstrates chaining operations: sorting and then limiting, and skip + limit
  void chainedOperations() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");

    // Sort alphabetically then limit to 4 elements
    List<String> result = strings.stream()
            .sorted()
            .limit(4)
            .collect(Collectors.toList());
    System.out.println("result = " + result);

    // Sort, skip first 3 elements, then limit to 4
    List<String> result2 = strings.stream()
            .sorted()
            .skip(3)
            .limit(4)
            .collect(Collectors.toList());
    System.out.println("result = " + result2);
  }

  // Sorts case-insensitively and limits result
  void sortingCaseInsensitive() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");

    List<String> result = strings.stream()
            .sorted((s1, s2) -> s1.compareToIgnoreCase(s2))
            .limit(4)
            .collect(Collectors.toList());
    System.out.println("result = " + result);
  }

  // Filters strings with length less than 4
  void filtering() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");

    List<String> result = strings.stream()
            .filter(s -> s.length() < 4)
            .collect(Collectors.toList());
    System.out.println("result = " + result);
  }

  // Demonstrates that original list remains unchanged after stream operations
  static void printCollectionAfterChanges() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");

    List<String> result = strings.stream()
            .limit(4)
            .collect(Collectors.toList());
    System.out.println("strings = " + strings); // Original list
    System.out.println("result = " + result);   // New list with limited elements
  }

  // Shows that streams cannot be reused after a terminal operation
  static void noReusing() {
    List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");

    Stream<String> limit = strings.stream()
            .limit(4);
    List<String> result = limit.collect(Collectors.toList());

    // This line will throw IllegalStateException: stream has already been operated upon
    List<String> result2 = limit.collect(Collectors.toList());
  }

}
