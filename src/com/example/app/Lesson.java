package com.example.app;

public class Lesson {
    private String lesson_no;
    private String lesson_Name;
    private String content;
    private String course_id;

    public String getLesson_Name() {
        return lesson_Name;
    }

    public void setLesson_Name(String lesson_Name) {
        this.lesson_Name = lesson_Name;
    }

    public String getLesson_no() {
        return lesson_no;
    }

    public void setLesson_no(String lesson_no) {
        this.lesson_no = lesson_no;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCourse() {
        return course_id;
    }

    public void setCourse(String course_id) {
        this.course_id = course_id;
    }

    public Lesson(String lesson_no, String lesson_Name, String content, String course_id) {
        this.lesson_no = lesson_no;
        this.lesson_Name = lesson_Name;
        this.content = content;
        this.course_id = course_id;
    }

    public String getCourse_id() {
        return course_id;
    }
}
