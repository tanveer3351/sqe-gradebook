package gradebook;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GradeBook {

    private static final int MIN_SCORES = 1;
    private static final int MAX_SCORES = 6;
    private static final double MIN_SCORE = 0;
    private static final double MAX_SCORE = 100;

    private static final String STUDENT_NULL_MESSAGE = "Student cannot be null";

    private static final int MAX_NAME_LENGTH = 50;
    private static final String NAME_PATTERN = "[A-Za-z -]+";

    private static final double GRADE_A_MIN = 90;
    private static final double GRADE_B_MIN = 80;
    private static final double GRADE_C_MIN = 70;
    private static final double GRADE_D_MIN = 60;

    private List<Student> students;
    private GradeBookFileWriter fileWriter;

    public GradeBook() {
    students = new ArrayList<>();
    fileWriter = new DefaultGradeBookFileWriter();
    }
    public GradeBook(GradeBookFileWriter fileWriter) {
    students = new ArrayList<>();
    this.fileWriter = fileWriter;
    }

    /*
     * Saves every student as name,rollNo,average (one per line).
     * Throws GradeBookIOError if the file cannot be written
     * (the low-level IOException is wrapped as the cause).
     */
    public void save_to_file(String filename) {

    StringBuilder content = new StringBuilder();

    for (Student student : students) {
        content.append(student.getName())
               .append(",")
               .append(student.getRollNo())
               .append(",")
               .append(avgScores(student))
               .append(System.lineSeparator());
    }

    try {
        fileWriter.write(filename, content.toString());
    } catch (IOException e) {
        throw new GradeBookIOError(
                "Failed to save GradeBook to file: " + filename, e
        );
    }
    }

    /*
     * Returns all registered students.
     */
    public List<Student> getStudents() {
        return students;
    }

    /*
     * Adds a student to the GradeBook.
     * Duplicate roll numbers are not allowed.
     */
    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                    STUDENT_NULL_MESSAGE
            );
        }

        for (Student s : students) {

            if (s.getRollNo().equals(student.getRollNo())) {
                throw new IllegalArgumentException(
                        "Duplicate roll number: " + student.getRollNo()
                );
            }
        }

        students.add(student);
    }

    /*
     * Finds a student using roll number.
     */
    public Student findStudent(String rollNo) {

        for (Student student : students) {

            if (student.getRollNo().equals(rollNo)) {
                return student;
            }
        }

        return null;
    }

    /*
     * Adds a score to a registered student.
     */
    public void addScore(Student student, double score) {

        if (student == null) {
            throw new IllegalArgumentException(
                    STUDENT_NULL_MESSAGE
            );
        }

        /*
         * Check whether the student is registered
         * in this GradeBook.
         */
        Student registeredStudent = findStudent(student.getRollNo());

        if (registeredStudent == null) {
            throw new IllegalArgumentException(
                    "Student is not registered in the GradeBook"
            );
        }

        validateScore(score);

        /*
         * Maximum 6 scores are allowed.
         */
        if (registeredStudent.getScores().size() >= MAX_SCORES) {
            throw new IllegalArgumentException(
                    "Student cannot have more than 6 scores"
            );
        }

        registeredStudent.addScore(score);
    }

    /*
     * Shared range check used by validateScore and letterGrade.
     */
    private void checkScoreRange(double score) {

        if (score < MIN_SCORE || score > MAX_SCORE) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and 100"
            );
        }
    }

    /*
     * Validates an individual score.
     */
    public void validateScore(double score) {

        checkScoreRange(score);
    }

    /*
     * Calculates total score.
     */
    public double sumScores(Student student) {

        double sum = 0;

        for (double score : student.getScores()) {
            sum += score;
        }

        return sum;
    }

    /*
     * Calculates average score.
     * Average is rounded to 2 decimal places.
     */
    public double avgScores(Student student) {

        if (student.getScores().isEmpty()) {
            return 0;
        }

        double average =
                sumScores(student) / student.getScores().size();

        return Math.round(average * 100.0) / 100.0;
    }

    /*
     * Validates the number of scores.
     *
     * Valid range: 1–6
     */
    public void validateScoreCount(Student student) {

        int count = student.getScores().size();

        if (count < MIN_SCORES || count > MAX_SCORES) {
            throw new IllegalArgumentException(
                    "Student must have between 1 and 6 scores"
            );
        }
    }

    /*
     * Validates student name.
     */
    public void validateName(String name) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty"
            );
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "Name cannot exceed 50 characters"
            );
        }

        if (!name.matches(NAME_PATTERN)) {
            throw new IllegalArgumentException(
                    "Name can contain only letters, spaces, and hyphens"
            );
        }
    }

    /*
     * Determines letter grade.
     */
    public String letterGrade(double score) {

        checkScoreRange(score);

        if (score >= GRADE_A_MIN) {
            return "A";
        }

        if (score >= GRADE_B_MIN) {
            return "B";
        }

        if (score >= GRADE_C_MIN) {
            return "C";
        }

        if (score >= GRADE_D_MIN) {
            return "D";
        }

        return "F";
    }
}