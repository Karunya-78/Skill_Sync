CREATE DATABASE IF NOT EXISTS skillsync;
USE skillsync;
CREATE TABLE IF NOT EXISTS student (
  student_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);
CREATE TABLE IF NOT EXISTS skill (
  skill_id INT PRIMARY KEY AUTO_INCREMENT,
  skill_name VARCHAR(100) NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS student_skill (
  student_id INT NOT NULL,
  skill_id INT NOT NULL,
  PRIMARY KEY(student_id, skill_id),
  FOREIGN KEY(student_id) REFERENCES student(student_id) ON DELETE CASCADE,
  FOREIGN KEY(skill_id) REFERENCES skill(skill_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS project (
  project_id INT PRIMARY KEY AUTO_INCREMENT,
  project_name VARCHAR(150) NOT NULL,
  description TEXT,
  creator_id INT NOT NULL,
  FOREIGN KEY(creator_id) REFERENCES student(student_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS project_skill (
  project_id INT NOT NULL,
  skill_id INT NOT NULL,
  PRIMARY KEY(project_id, skill_id),
  FOREIGN KEY(project_id) REFERENCES project(project_id) ON DELETE CASCADE,
  FOREIGN KEY(skill_id) REFERENCES skill(skill_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS team_request (
  request_id INT PRIMARY KEY AUTO_INCREMENT,
  project_id INT NOT NULL,
  student_id INT NOT NULL,
  status ENUM('PENDING','ACCEPTED','REJECTED') DEFAULT 'PENDING',
  UNIQUE(project_id, student_id),
  FOREIGN KEY(project_id) REFERENCES project(project_id) ON DELETE CASCADE,
  FOREIGN KEY(student_id) REFERENCES student(student_id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS team_member (
  project_id INT NOT NULL,
  student_id INT NOT NULL,
  PRIMARY KEY(project_id, student_id),
  FOREIGN KEY(project_id) REFERENCES project(project_id) ON DELETE CASCADE,
  FOREIGN KEY(student_id) REFERENCES student(student_id) ON DELETE CASCADE
);
INSERT IGNORE INTO skill(skill_name) VALUES
('Java'),('C'),('C++'),('Python'),('HTML'),('CSS'),('JavaScript'),('SQL'),
('MySQL'),('Spring Boot'),('React'),('UI/UX'),('Machine Learning'),('Git'),('Data Structures');
