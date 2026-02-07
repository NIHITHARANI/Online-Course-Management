package com.example.app;

public class Enrollment {
    private String enroll_Id;
    private boolean status=false;
    private Student student;
    private Course course;

    public String getEnroll_Id() {
        return enroll_Id;
    }

    public void setEnroll_Id(String enroll_Id) {
        this.enroll_Id = enroll_Id;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Enrollment(String enroll_Id, boolean status, Student student, Course course) {
        this.enroll_Id = enroll_Id;
        this.status = status;
        this.student = student;
        this.course = course;
    }
}
