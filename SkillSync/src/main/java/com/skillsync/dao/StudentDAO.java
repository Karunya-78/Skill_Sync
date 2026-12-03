package com.skillsync.dao;
import com.skillsync.model.Student; import com.skillsync.util.DBConnection; import java.sql.*;
public class StudentDAO {
 public boolean register(Student s)throws SQLException{
  String q="INSERT INTO student(name,email,password) VALUES(?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,s.getName());p.setString(2,s.getEmail());p.setString(3,s.getPassword());return p.executeUpdate()==1;}
 }
 public Student login(String email,String password)throws SQLException{
  String q="SELECT * FROM student WHERE email=? AND password=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,email);p.setString(2,password);try(ResultSet r=p.executeQuery()){if(r.next())return new Student(r.getInt("student_id"),r.getString("name"),r.getString("email"),r.getString("password"));}}
  return null;
 }
}
