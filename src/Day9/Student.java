package Day9;

import java.util.Arrays;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Student {
    private int studentId;
    private String studentName;
    private int marks[];

    public Student(int studentId, String studentName, int... marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int calculateSalary(){
        return Arrays.stream(marks).sum();
    }
}
