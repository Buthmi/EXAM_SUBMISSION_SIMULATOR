import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class NewSubmissionSystem {
    private final int numberOfStudents;
    private final int poolSize;
    private ExecutorService executor;
    private SubmissionStats stats;

    public NewSubmissionSystem(int numberOfStudents, int poolSize) {
        this.numberOfStudents = numberOfStudents;
        this.poolSize = poolSize;
        this.stats = new SubmissionStats();
    }
    public void processSubmissions() {
        executor = Executors.newFixedThreadPool(poolSize);
        CountDownLatch latch = new CountDownLatch(numberOfStudents);
        stats.startTimer();

        for (int i = 1; i <= numberOfStudents; i++) {
            int studentId = i;

            executor.submit(() -> {
                Student student = new Student(studentId);
                try {
                    String result = student.submitExam();

                    if ("SUCCESS".equals(result)) {
                        System.out.println(student.getName() + " : Submission successful");
                        stats.recordSuccess();
                    } else {
                        System.out.println(student.getName() + " : Submission failed");
                        stats.recordFailure();
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        try {
            // Wait for all submissions with timeout (10 minutes)
            boolean completed = latch.await(10, TimeUnit.MINUTES);

            if (!completed) {
                System.out.println("\n⚠ WARNING: Timeout occurred! Some submissions may not have completed.");
            } else {
                System.out.println("\n✓ All submissions completed successfully!");
            }

        } catch (InterruptedException e) {
            System.out.println("\n✗ ERROR: System was interrupted!");
            Thread.currentThread().interrupt();
        }

        stats.endTimer();
        stats.printResults();
    }
    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        System.out.println("Submission system shut down.");
    }
}

