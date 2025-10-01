package ch8;

public class Exercise {

  // Interface Foo
  public interface Foo { }

  // Class Bar implements Foo interface
  public class Bar implements Foo { }

  // Interface Vinn
  public interface Vinn { }

  // Abstract class Vout implements Vinn interface
  public abstract class Vout implements Vinn { }

  // Interface Whuffie
  public interface Whuffie { }

  // Abstract class Muffie implements Whuffie interface
  public abstract class Muffie implements Whuffie { }

  // Class Fluffie extends abstract class Muffie
  public class Fluffie extends Muffie { }

  // Class Zoop
  public class Zoop { }

  // Class Boop extends Zoop
  public class Boop extends Zoop { }

  // Class Goop extends Boop (multi-level inheritance: Goop → Boop → Zoop)
  public class Goop extends Boop { }

  // Interface Epsilon
  public interface Epsilon { }

  // Class Delta
  public class Delta { }

  // Class Gamma extends Delta and implements Epsilon interface
  public class Gamma extends Delta implements Epsilon { }

  // Interface Beta
  public interface Beta { }

  // Class Alpha extends Gamma and implements Beta interface
  // Inheritance chain: Alpha → Gamma → Delta, and implements both Beta and Epsilon (indirectly)
  public class Alpha extends Gamma implements Beta { }

}



