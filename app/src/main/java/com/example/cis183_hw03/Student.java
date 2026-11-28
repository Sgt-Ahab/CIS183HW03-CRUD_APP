//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Student object, serialized to be used in session + Database
package com.example.cis183_hw03;

import java.io.Serializable;

public class Student implements Serializable
{
    //Tags; Constructors;
    //Struct - Fname, Lname, Uname, Email, Age, GPA, Major major
    private String fName;
    private String lName;
    private String uName;
    private String email;
    private int age;
    private double GPA;
    private int major;
    //Cons + Overloads
    public Student()
    {

    }
    public Student(String f, String l, String u, String e, int a, double g, int m)
    {
        fName = f;
        lName = l;
        uName = u;
        email = e;
        age = a;
        GPA = g;
        major = m;
    }
    //Setters and Getters

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public int getMajor() {
        return major;
    }

    public void setMajor(int major) {
        this.major = major;
    }
}
