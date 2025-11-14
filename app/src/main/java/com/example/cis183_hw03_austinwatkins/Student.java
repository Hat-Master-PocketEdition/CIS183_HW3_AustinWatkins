package com.example.cis183_hw03_austinwatkins;

public class Student
{
    //            db.execSQL("INSERT INTO " + students_table_name + " (stUsername, fname, lname, email, major, age, gpa) VALUES ('AGWatkins04', 'Austin', 'Watkins', 'agwatkins04@gmail.com', 21, 'Computer Science', 3.4)");
    private String fname;
    private String lname;
    private String username;
    private int age;
    private String email;
    private double gpa;
    private String major;

    public Student(String username, String fname, String lname, String email, String major, int age, double gpa)
    {
        username = this.username;
        lname = this.lname;
        fname = this.fname;
        email = this.email;
        major = this.major;
        age = this.age;
        gpa = this.gpa;
    }
    public Student()
    {
    }

    public String getFname() {return fname;}
    public void setFname(String fname) {this.fname = fname;}
    public String getLname() {return lname;}
    public void setLname(String lname) {this.lname = lname;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}
    public String getMajor() {return major;}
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
