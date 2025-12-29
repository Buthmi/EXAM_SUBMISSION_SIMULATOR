public class ExamSubmissionSimulator {
    public static void main(String[] args) {

        int numberOfStudents = 100000;
        int poolSize = Runtime.getRuntime().availableProcessors() * 2;

        System.out.println();
        System.out.println("===== EXAM SUBMISSION SIMULATOR =====");

        NewSubmissionSystem system =
                new NewSubmissionSystem(numberOfStudents, poolSize);

        system.processSubmissions();
        system.shutdown();
    }
}
