# SkillSync — Skill-Based Project Team Formation and Collaboration Platform

Beginner-friendly Java + MySQL + JDBC console application.

## Features
- Student registration/login
- Skill profile management
- Project creation
- Required project skills
- Skill-match percentage
- Project browsing
- MySQL persistence

## Requirements
- JDK 17+
- Maven
- MySQL 8+
- MySQL user/password configured in `DBConnection.java`

## Setup
1. Create/import the database using `database/skillsync.sql`.
2. Open `src/main/java/com/skillsync/util/DBConnection.java`.
3. Change `USER` and `PASSWORD` to your MySQL credentials.
4. Run:
   `mvn clean compile exec:java`

This is Version 1. More features such as team requests, accepted team members, task management, Spring Boot REST APIs, and a web UI can be added later.
