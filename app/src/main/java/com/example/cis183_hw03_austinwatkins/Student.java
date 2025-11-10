package com.example.cis183_hw03_austinwatkins;

public class Student
{
    private String name;
    private String email;
    private double gpa;
    private String major;

    public Student(String name, String email, String major, double gpa)
    {
        name = this.name;
        email = this.email;
        major = this.major;
        gpa = this.gpa;
    }
    public Student()
    {

    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getMajor() {
        return major;
    }
    public void setMajor(String major) {
        this.major = major;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
