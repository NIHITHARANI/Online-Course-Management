package com.example.app;

import java.nio.charset.CoderResult;
import java.util.ArrayList;
import java.util.List;

public class Student {

    private String student_Id;
    private String student_Name;
    private String stud_email;
    private String password;
    private String phone_no;
    private List<Course> courses;
    private List<Certificate> certificates;

    public Student(String student_Name, String student_Id, String stud_email, String password, String phone_no) {
        this.student_Name = student_Name;
        this.student_Id = student_Id;
        this.stud_email = stud_email;
        this.password = password;
        this.phone_no = phone_no;
        this.courses=new ArrayList<>();
        this.certificates=new ArrayList<>();
    }

    public String getStudent_Id() {
        return student_Id;
    }
    public void setStudent_Id(String student_Id) {
        this.student_Id = student_Id;
    }

    public String getStudent_Name() {
        return student_Name;
    }

    public void setStudent_Name(String student_Name) {
        this.student_Name = student_Name;
    }

    public String getStud_email() {
        return stud_email;
    }

    public void setStud_email(String stud_email) {
        this.stud_email = stud_email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone_no() {
        return phone_no;
    }

    public void setPhone_no(String phone_no) {
        this.phone_no = phone_no;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void Display_Enrolled_Courses(){
        if(courses.isEmpty()) {
            System.out.println("No Courses are enrolled yet ");
            return;
        }
        for(Course course:courses){
            System.out.println("Course Id: "+ course.getCourse_Id());
            System.out.println("Course Name: "+course.getCourse_Name());
            System.out.println("Course Duration: "+course.getDuration());
            System.out.println("Completion Status: "+course.getCompletion_status());
        }
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addCertificate(Certificate certificate){
        certificates.add(certificate);
    }

    public void Display_Certificates() {
        if(certificates.isEmpty()){
            System.out.println("No Certificates are completed yet");
            return;
        }
        for(Certificate certificate:certificates){
            System.out.println("Certificate Id: "+certificate.getCert_Id());
        }
    }
}
