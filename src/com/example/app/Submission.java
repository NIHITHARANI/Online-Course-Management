package com.example.app;

import java.time.LocalDate;

public class Submission {
    private String submission_Id;
    private String assignment;
    private String student_id;
    private int grade;
    private String content;

    public Submission(String submission_Id, String assignment, String student_id, String content) {
        this.submission_Id = submission_Id;
        this.assignment = assignment;
        this.student_id = student_id;
        this.content = content;
        this.grade = -1;
    }

    public String getSubmission_Id() {
        return submission_Id;
    }

    public void setSubmission_Id(String submission_Id) {
        this.submission_Id = submission_Id;
    }

    public String getAssignment() {
        return assignment;
    }

    public void setAssignment(String assignment) {
        this.assignment = assignment;
    }

    public String getStudent_id() {
        return student_id;
    }

    public void setStudent_id(String student_id) {
        this.student_id = student_id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getAssignment_id() {
        return assignment;
    }
}
