package com.example.app;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String course_Id;
    private String course_Name;
    private Instructor instructor;
    private double price;
    private int duration;
    private int completion_status=0;
    private List<Lesson> lessons;
    private List<Assignment> assignments;

    public String getCourse_Id() {
        return course_Id;
    }

    public void setCourse_Id(String course_Id) {
        this.course_Id = course_Id;
    }

    public String getCourse_Name() {
        return course_Name;
    }

    public void setCourse_Name(String course_Name) {
        this.course_Name = course_Name;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCompletion_status() {
        return completion_status;
    }

    public void setCompletion_status(int completion_status) {
        this.completion_status = completion_status;
    }

    public Course(String course_Id, String course_Name, Instructor instructor, double price, int duration, int completion_status) {
        this.course_Id = course_Id;
        this.course_Name = course_Name;
        this.instructor = instructor;
        this.price = price;
        this.duration = duration;
        this.completion_status = completion_status;
        this.lessons=new ArrayList<>();
        this.assignments=new ArrayList<>();
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public boolean findLesson(String no) {
        for(Lesson lesson:lessons){
            if(lesson.getLesson_no().equals(no))
                return true;
        }
        return false;
    }

    public void deleteLesson(String no) {
        Lesson lesson=getLesson(no);
        lessons.remove(lesson);
    }

    private Lesson getLesson(String no) {
        for(Lesson lesson:lessons){
            if(lesson.getLesson_no().equals(no))
                return lesson;
        }
        return null;
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }

    public boolean findAssignment(String no) {
        for(Assignment assignment:assignments){
            if(assignment.getAssignment_Id().equals(no))
                return true;
        }
        return false;
    }

    private Assignment getAssignmet(String no){
        for(Assignment assignment:assignments){
            if(assignment.getAssignment_Id().equals(no))
                return assignment;
        }
        return null;
    }
    public void deleteAssignment(String no) {
        Assignment assignment=getAssignmet(no);
        assignments.remove(assignment);
    }
}
