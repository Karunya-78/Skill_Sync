package com.skillsync.model;
public class Project {
    private int projectId, creatorId; private String projectName, description;
    public Project(int id,String name,String description,int creatorId){this.projectId=id;this.projectName=name;this.description=description;this.creatorId=creatorId;}
    public int getProjectId(){return projectId;} public int getCreatorId(){return creatorId;}
    public String getProjectName(){return projectName;} public String getDescription(){return description;}
}
