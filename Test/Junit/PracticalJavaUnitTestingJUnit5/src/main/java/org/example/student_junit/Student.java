package org.example.student_junit;

public class Student {
    private int id;
    private String fullName;
    private String email;
    private double grade;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id==0)
            throw new ArithmeticException("Zero is not a valid ID.");
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public Student(int id, String fullName, String email, double grade) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.grade = grade;
    }
    public Student() {}

    public static boolean containsID(int[] array, int key) {
        for (int i : array) {
            if (i == key) {
                return true;
            }
        }
        return false;
    }

    public static int check_Parameterized_test(int a) {
        return a *2;
    }
}
