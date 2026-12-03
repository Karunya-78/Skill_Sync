package com.skillsync.dao;
import com.skillsync.util.DBConnection; import java.sql.*; import java.util.*;
public class SkillDAO {
 public List<String> getAll()throws SQLException{List<String> a=new ArrayList<>();try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT skill_name FROM skill ORDER BY skill_name")){while(r.next())a.add(r.getString(1));}return a;}
 public int getId(String name)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT skill_id FROM skill WHERE LOWER(skill_name)=LOWER(?)")){p.setString(1,name);try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):-1;}}}
 public void addToStudent(int studentId,String name)throws SQLException{int id=getId(name);if(id<0)throw new SQLException("Skill not found.");try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT IGNORE INTO student_skill VALUES(?,?)")){p.setInt(1,studentId);p.setInt(2,id);p.executeUpdate();}}
 public Set<String> getStudentSkills(int id)throws SQLException{Set<String>s=new LinkedHashSet<>();String q="SELECT k.skill_name FROM skill k JOIN student_skill ss ON k.skill_id=ss.skill_id WHERE ss.student_id=?";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){while(r.next())s.add(r.getString(1));}}return s;}
}
