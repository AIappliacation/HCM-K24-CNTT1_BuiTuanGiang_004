package com.rikkei.refactoring.model;

public class Enrollment {
    private Student student;
    private Course course;
    private double fee;

    public Enrollment(Student student, Course course, double fee) {
        this.student = student;
        this.course = course;
        this.fee = fee;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getFee() {
        return fee;
    }
}
