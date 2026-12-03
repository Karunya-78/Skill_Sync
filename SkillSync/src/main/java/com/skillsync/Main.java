package com.skillsync;
import com.skillsync.dao.*; import com.skillsync.model.*; import com.skillsync.service.MatchingService;
import com.skillsync.service.MatchDetails;
import java.sql.SQLException; import java.util.*;

public class Main {
 static Scanner sc=new Scanner(System.in); static StudentDAO sd=new StudentDAO(); static SkillDAO kd=new SkillDAO(); static ProjectDAO pd=new ProjectDAO();static TeamRequestDAO td = new TeamRequestDAO();static TeamDAO teamDao = new TeamDAO();static ProfileDAO profileDao = new ProfileDAO();static ProjectDetailsDAO projectDetailsDao =
        new ProjectDetailsDAO();
 static class ProjectMatch {

    Project project;
    int score;

    ProjectMatch(Project project, int score) {

        this.project = project;
        this.score = score;
    }
}
 public static void main(String[] args){System.out.println("=== SkillSync ===");while(true){try{System.out.println("\n1.Register  2.Login  3.Exit");switch(sc.nextLine()){case"1"->register();case"2"->login();case"3"->{System.out.println("Goodbye!");return;}default->System.out.println("Invalid choice.");}}catch(Exception e){System.out.println("Error: "+e.getMessage());}}}
 static void register()throws SQLException{System.out.print("Name: ");String n=sc.nextLine();System.out.print("Email: ");String e=sc.nextLine();System.out.print("Password: ");String p=sc.nextLine();sd.register(new Student(0,n,e,p));System.out.println("Registration successful.");}
 static void login()throws SQLException{System.out.print("Email: ");String e=sc.nextLine();System.out.print("Password: ");String p=sc.nextLine();Student s=sd.login(e,p);if(s==null){System.out.println("Invalid credentials.");return;}dashboard(s);}
 static void dashboard(Student s) throws SQLException {

    while (true) {

        System.out.println("\nWelcome, " + s.getName());

        System.out.println("1. My Profile");
        System.out.println("2. My Skills");
        System.out.println("3. Add Skill");
        System.out.println("4. Create Project");
        System.out.println("5. Browse Projects");
        System.out.println("6. Recommendations");
        System.out.println("7. Send Join Request");
        System.out.println("8. View Team Requests");
        System.out.println("9. My Team");
        System.out.println("10. Logout");

        String choice = sc.nextLine();

        if (choice.equals("1")) {

    profileDao.viewProfile(s.getStudentId());

} else if (choice.equals("2")) {

    System.out.println(
            kd.getStudentSkills(s.getStudentId())
    );

} else if (choice.equals("3")) {

    addSkill(s);

} else if (choice.equals("4")) {

    createProject(s);

} else if (choice.equals("5")) {

    browse();

} else if (choice.equals("6")) {

    viewProjectDetails(s);

} else if (choice.equals("7")) {

    recommend(s);

} else if (choice.equals("8")) {

    sendJoinRequest(s);

} else if (choice.equals("9")) {

    manageRequests(s);

} else if (choice.equals("10")) {

    viewMyTeam(s);

} else if (choice.equals("11")) {

    return;

} else {

    System.out.println("Invalid choice.");

}
    }
}
static void sendJoinRequest(Student s) throws SQLException {

    List<Project> projects = pd.all();

    if (projects.isEmpty()) {

        System.out.println("No projects available.");

        return;
    }

    System.out.println("\n=== Available Projects ===");

    boolean found = false;

    for (Project p : projects) {

        // Don't show the student's own projects
        if (p.getCreatorId() == s.getStudentId()) {
            continue;
        }

        found = true;

        int match =
                MatchingService.score(
                        kd.getStudentSkills(s.getStudentId()),
                        pd.skills(p.getProjectId())
                );

        System.out.println(
                p.getProjectId()
                + " | "
                + p.getProjectName()
                + " | "
                + match
                + "% match"
        );
    }

    if (!found) {

        System.out.println("No other projects available.");

        return;
    }

    System.out.print("\nEnter Project ID to send request: ");

    int projectId = Integer.parseInt(sc.nextLine());

    // Verify that the selected project exists
    Project selectedProject = null;

    for (Project p : projects) {

        if (p.getProjectId() == projectId) {

            selectedProject = p;
            break;
        }
    }

    if (selectedProject == null) {

        System.out.println("Invalid Project ID.");

        return;
    }

    // Prevent self-joining
    if (selectedProject.getCreatorId() == s.getStudentId()) {

        System.out.println(
                "You cannot send a join request to your own project."
        );

        return;
    }

    boolean success =
            td.sendRequest(projectId, s.getStudentId());

    if (success) {

        System.out.println(
                "Join request sent successfully!"
        );

    } else {

        System.out.println(
                "Could not send request."
        );
    }
}
static void manageRequests(Student s) throws SQLException {

    System.out.println("\n=== Team Requests ===");

    td.viewRequests(s.getStudentId());

    System.out.print("\nEnter Request ID: ");
    int requestId = Integer.parseInt(sc.nextLine());

    System.out.println("\n1. Accept");
    System.out.println("2. Reject");
    System.out.println("3. Cancel");

    System.out.print("Choose: ");
    String choice = sc.nextLine();

    if (choice.equals("1")) {

        td.acceptRequest(requestId, s.getStudentId());

    } else if (choice.equals("2")) {

        td.rejectRequest(requestId, s.getStudentId());

    } else if (choice.equals("3")) {

        System.out.println("Cancelled.");

    } else {

        System.out.println("Invalid choice.");
    }
}
static void viewMyTeam(Student s) throws SQLException {

    List<Project> myProjects = new ArrayList<>();

    for (Project p : pd.all()) {

        if (p.getCreatorId() == s.getStudentId()) {
            myProjects.add(p);
        }
    }

    System.out.println("\n=== My Projects ===");

    if (myProjects.isEmpty()) {

        System.out.println("You have not created any projects.");

        return;
    }

    for (int i = 0; i < myProjects.size(); i++) {

        Project p = myProjects.get(i);

        System.out.println(
                (i + 1)
                + ". "
                + p.getProjectName()
                + " | "
                + p.getDescription()
        );
    }

    System.out.print("\nChoose project: ");

    int choice = Integer.parseInt(sc.nextLine());

    if (choice < 1 || choice > myProjects.size()) {

        System.out.println("Invalid choice.");

        return;
    }

    Project selected = myProjects.get(choice - 1);

    System.out.println(
            "\nSelected Project: "
            + selected.getProjectName()
    );

    teamDao.viewTeam(selected.getProjectId());
}
 static void addSkill(Student s)throws SQLException{List<String>a=kd.getAll();for(int i=0;i<a.size();i++)System.out.println((i+1)+". "+a.get(i));System.out.print("Enter skill number: ");int x=Integer.parseInt(sc.nextLine());if(x<1||x>a.size()){System.out.println("Invalid.");return;}kd.addToStudent(s.getStudentId(),a.get(x-1));System.out.println("Skill added.");}
 static void createProject(Student s)throws SQLException{System.out.print("Project name: ");String n=sc.nextLine();System.out.print("Description: ");String d=sc.nextLine();int id=pd.create(new Project(0,n,d,s.getStudentId()));List<String>a=kd.getAll();System.out.println("Available skills:");for(int i=0;i<a.size();i++)System.out.println((i+1)+". "+a.get(i));System.out.print("Enter skill numbers separated by comma: ");for(String z:sc.nextLine().split(",")){int x=Integer.parseInt(z.trim());if(x>=1&&x<=a.size())pd.addSkill(id,a.get(x-1));}System.out.println("Project created with ID "+id);}
 static void browse()throws SQLException{for(Project p:pd.all())System.out.println(p.getProjectId()+" | "+p.getProjectName()+" | "+p.getDescription()+" | Skills: "+pd.skills(p.getProjectId()));}
 static void recommend(Student s) throws SQLException {

    Set<String> mine =
            kd.getStudentSkills(s.getStudentId());

    List<Project> projects = pd.all();

    if (projects.isEmpty()) {

        System.out.println("No projects available.");

        return;
    }

    List<ProjectMatch> matches =
            new ArrayList<>();

    for (Project p : projects) {

        // Don't recommend own projects
        if (p.getCreatorId() == s.getStudentId()) {
            continue;
        }

        MatchDetails details =
                MatchingService.getDetails(
                        mine,
                        pd.skills(p.getProjectId())
                );

        matches.add(
                new ProjectMatch(
                        p,
                        details.getScore()
                )
        );
    }

    if (matches.isEmpty()) {

        System.out.println(
                "No other projects available."
        );

        return;
    }

    matches.sort(
            (a, b) -> Integer.compare(
                    b.score,
                    a.score
            )
    );

    System.out.println(
            "\n=== Recommended Projects ==="
    );

    for (ProjectMatch match : matches) {

        Project project = match.project;

        MatchDetails details =
                MatchingService.getDetails(
                        mine,
                        pd.skills(
                                project.getProjectId()
                        )
                );

        System.out.println(
                "\n--------------------------------"
        );

        System.out.println(
                "Project: "
                + project.getProjectName()
        );

        System.out.println(
                "Match: "
                + details.getScore()
                + "%"
        );

        System.out.println(
                "Matched Skills: "
                + details.getMatchedSkills()
        );

        System.out.println(
                "Missing Skills: "
                + details.getMissingSkills()
        );
    }
}
static void viewProjectDetails(Student s) throws SQLException {

    List<Project> projects = pd.all();

    if (projects.isEmpty()) {

        System.out.println("No projects available.");

        return;
    }

    System.out.println("\n=== Projects ===");

    for (int i = 0; i < projects.size(); i++) {

        Project p = projects.get(i);

        System.out.println(
                (i + 1)
                + ". "
                + p.getProjectName()
        );
    }

    System.out.print("\nChoose project: ");

    int choice = Integer.parseInt(sc.nextLine());

    if (choice < 1 || choice > projects.size()) {

        System.out.println("Invalid choice.");

        return;
    }

    Project selected = projects.get(choice - 1);

    projectDetailsDao.viewDetails(
            selected.getProjectId()
    );

    // Show match percentage
    if (selected.getCreatorId() != s.getStudentId()) {

        int match =
                MatchingService.score(
                        kd.getStudentSkills(
                                s.getStudentId()
                        ),
                        pd.skills(
                                selected.getProjectId()
                        )
                );

        System.out.println(
                "\nYour Skill Match: "
                + match
                + "%"
        );
    }
}
}
