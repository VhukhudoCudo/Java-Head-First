package ch17;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Demonstrates using a fixed thread pool to run multiple tasks concurrently.
 */
public class RunThreads {

  public static void main(String[] args) {
    // Create a thread pool with a fixed number of 2 threads
    ExecutorService threadPool = Executors.newFixedThreadPool(2);

    // Submit two jobs (tasks) to the thread pool
    threadPool.execute(() -> runJob("Job 1"));
    threadPool.execute(() -> runJob("Job 2"));

    // Shut down the thread pool after tasks are submitted
    threadPool.shutdown();
  }

  /**
   * Simulates a task/job by printing messages from the current thread
   * @param jobName the name of the job
   */
  public static void runJob(String jobName) {
    for (int i = 0; i < 25; i++) {
      // Get the name of the thread currently executing this job
      String threadName = Thread.currentThread().getName();
      System.out.println(jobName + " is running on " + threadName);
    }
  }
}
