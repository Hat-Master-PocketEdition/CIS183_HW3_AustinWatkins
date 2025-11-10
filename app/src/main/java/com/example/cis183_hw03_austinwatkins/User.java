package com.example.cis183_hw03_austinwatkins;
public class User
{
    private int id;
    private String name;
    private String email;
    private int major;
    private double gpa;

    //constructor
    public User()
    {
    }

    //overloaded constructor
    public User(int i, String n, String e, int m, double g)
    {
        id = i;
        name = n;
        email = e;
        major = m;
        gpa = g;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getMajor(){return major;}
    public void setMajor(int major){this.major = major;}
    public double getGpa() {return gpa;}
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
