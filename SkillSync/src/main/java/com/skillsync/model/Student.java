package com.skillsync.model;
public class Student {
    private int studentId; private String name, email, password;
    public Student() {}
    public Student(int id,String name,String email,String password){this.studentId=id;this.name=name;this.email=email;this.password=password;}
    public int getStudentId(){return studentId;} public void setStudentId(int v){studentId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
}
