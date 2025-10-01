package ch7;

// Base class A
class A {
  int ivar = 7; // Instance variable

  // Method m1 in class A
  void m1() {
    System.out.print("A's m1, ");
  }

  // Method m2 in class A
  void m2() {
    System.out.print("A's m2, ");
  }

  // Method m3 in class A
  void m3() {
    System.out.print("A's m3, ");
  }
}

// Class B extends A and overrides method m1
class B extends A {
  void m1() {
    System.out.print("B's m1, ");
  }
}

// Class C extends B and overrides method m3
class C extends B {
  void m3() {
    // Uses ivar inherited from A and adds 6 to it
    System.out.print("C's m3, " + (ivar + 6));
  }
}

// Main class with the entry point
public class Mixed2 {
  public static void main(String[] args) {
    A a = new A();    // Object of type A
    B b = new B();    // Object of type B (subclass of A)
    C c = new C();    // Object of type C (subclass of B and A)
    A a2 = new C();   // Polymorphic reference: A-type reference to C object

    // Add some method calls to demonstrate polymorphism
    a.m1(); // A's m1,
    b.m1(); // B's m1,
    c.m1(); // B's m1, (inherited from B)
    a.m2(); // A's m2,
    c.m3(); // C's m3, 13 (ivar=7 from A, 7+6=13)
    a2.m3(); // C's m3, 13 (runtime type of a2 is C)
  }
}

