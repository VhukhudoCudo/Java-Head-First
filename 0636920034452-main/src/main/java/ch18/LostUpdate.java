package ch18;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates thread-safe vs non-thread-safe updates using atomic variables.
 */
public class LostUpdate {
  public static void main(String[] args) throws InterruptedException {
    // Create a thread pool with 30 threads
    ExecutorService pool = Executors.newFixedThreadPool(30);

    // Using a thread-safe counter (AtomicBalance)
    AtomicBalance balance = new AtomicBalance();

    // Submit 1000 increment tasks to the thread pool
    for (int i = 0; i < 1000; i++) {
      pool.execute(() -> balance.increment());
    }

    // Shutdown the thread pool to stop accepting new tasks
    pool.shutdown();

    // Wait until all tasks have finished (up to 1 minute)
    if (pool.awaitTermination(1, TimeUnit.MINUTES)) {
      // Safely print the final value of the balance
      System.out.println("balance = " + balance.balance);
    }
  }
}

// Non-thread-safe version (not used in main)
class Balance {
  int balance = 0;

  /**
   * Increment method without synchronization — not thread-safe.
   * Can cause lost updates when multiple threads access it simultaneously.
   */
  public void increment() {
    balance++;
  }

  // To make this thread-safe, add: synchronized public void increment() { balance++; }
}

// Thread-safe version using AtomicInteger
class AtomicBalance {
  AtomicInteger balance = new AtomicInteger(0);

  /**
   * Atomically increments the balance.
   * Ensures no lost updates even under heavy multithreaded access.
   */
  public void increment() {
    balance.incrementAndGet();
  }
}
