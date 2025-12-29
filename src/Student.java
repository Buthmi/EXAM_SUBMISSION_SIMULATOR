import java.util.Random;
public class Student {
    private int studentId;
    private String name;
    private Random random;
    public Student(int studentId) {
        this.studentId = studentId;
        this.name = "Student_" + studentId;
        this.random = new Random();
    }

    /**
     * Simulates exam submission.
     * @return success message if submission succeeds
     * @throws Exception if submission fails
     */
    public String submitExam() {

        try {
            // Simulate upload time
            Thread.sleep(50 + random.nextInt(100));

            // 85% success rate
            return random.nextInt(100) < 85 ? "SUCCESS" : "FAILURE";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "FAILURE";
        }
    }
    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }
}


