import java.util.concurrent.atomic.AtomicInteger;
public class SubmissionStats {
    // Thread-safe counters
    private AtomicInteger successful = new AtomicInteger(0);
    private AtomicInteger failed = new AtomicInteger(0);

    // Timing (only written by main thread)
    private long startTime;
    private long endTime;

    // Called before submissions start
    public void startTimer() {
        startTime = System.currentTimeMillis();
    }

    // Called after all submissions finish
    public void endTimer() {
        endTime = System.currentTimeMillis();
    }

    // Record a successful submission
    public void recordSuccess() {
        successful.incrementAndGet();
    }

    // Record a failed submission
    public void recordFailure() {
        failed.incrementAndGet();
    }

    // Get success count
    public int getSuccessCount() {
        return successful.get();
    }

    // Get failure count
    public int getFailureCount() {
        return failed.get();
    }

    // Get total count
    public int getTotalCount() {
        return successful.get() + failed.get();
    }

    // Display final statistics
    public void printResults() {
        int success = successful.get();
        int failure = failed.get();
        int total = success + failure;

        double successRate = (total == 0)
                ? 0
                : (success * 100.0) / total;
        double timeTakenSeconds = (endTime - startTime) / 1000.0;

        System.out.println("\n" + "=".repeat(50));
        System.out.println("\n===== SUBMISSION REPORT =====");
        System.out.println("Total Students Processed : " + total);
        System.out.println("Successful Submissions   : " + success);
        System.out.println("Failed Submissions       : " + failure);
        System.out.println("Total Time Taken (ms)    : " + (endTime - startTime));
        System.out.println("Total Time Taken (sec)   : " + String.format("%.2f", timeTakenSeconds));
        System.out.printf("Success Rate             : %.2f%%\n", successRate);
        System.out.println("=".repeat(50) + "\n");
        System.out.println("=============================");
    }
}
