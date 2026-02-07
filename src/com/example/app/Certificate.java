package com.example.app;

import java.time.LocalDate;

public class Certificate {
    private String cert_Id;
    private Enrollment enrollment;
    private Course course;

    public String getCert_Id() {
        return cert_Id;
    }

    public void setCert_Id(String cert_Id) {
        this.cert_Id = cert_Id;
    }

    public Enrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }


    public Certificate(String cert_Id, Enrollment enrollment, LocalDate issue_date,Course course) {
        this.cert_Id = cert_Id;
        this.enrollment = enrollment;
        this.course=course;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
