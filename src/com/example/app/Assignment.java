package com.example.app;

public class Assignment {
    private String assignment_Id;
    private String course_id;
    private String title;

    public String getAssignment_Id() {
        return assignment_Id;
    }

    public void setAssignment_Id(String assignment_Id) {
        this.assignment_Id = assignment_Id;
    }

    public String getCourse() {
        return course_id;
    }

    public void setCourse(String course) {
        this.course_id = course_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Assignment(String assignment_Id, String course_id, String title) {
        this.assignment_Id = assignment_Id;
        this.course_id = course_id;
        this.title = title;
    }
}
