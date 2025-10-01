package ch8;

// Imports Dog and Cat classes from package ch7
import ch7.Cat;
import ch7.Dog;

// Main class to test animal list behavior
public class AnimalTestDrive {
  public static void main(String[] args) {
    // Create a new list to store animals
    MyAnimalList list = new MyAnimalList();

    // Create Dog and Cat objects
    Dog dog = new Dog();
    Cat cat = new Cat();

    // Add the Dog and Cat to the list
    list.add(dog);
    list.add(cat);
  }
}

  