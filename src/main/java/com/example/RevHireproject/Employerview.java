package com.example.RevHireproject;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.example.RevHireproject.models.EmployerProfile;
import com.example.RevHireproject.models.Job;
import com.example.RevHireproject.models.JobApplication;
import com.example.RevHireproject.models.JobSeekerProfileSkill;
import com.example.RevHireproject.models.Notification;
import com.example.RevHireproject.models.Project;
import com.example.RevHireproject.models.Skill;
import com.example.RevHireproject.service.EmployerService;
import com.example.RevHireproject.service.JobApplicationService;
import com.example.RevHireproject.service.JobSeekerProfileSkillService;
import com.example.RevHireproject.service.JobService;
import com.example.RevHireproject.service.ManageJobService;
import com.example.RevHireproject.service.NotificationService;
import com.example.RevHireproject.service.PostJobService;
import com.example.RevHireproject.service.ProjectService;
import com.example.RevHireproject.service.ResumeService;
import com.example.RevHireproject.service.SkillService;

public class Employerview {
    private Scanner scanner;
    private EmployerService employerService = new EmployerService();
    private PostJobService postJobService = new PostJobService();
    private JobService jobService = new JobService();
    private SkillService skillService = new SkillService();
    private ResumeService resumeService = new ResumeService();
    private ProjectService projectService = new ProjectService();
    private ManageJobService  manageJobService = new ManageJobService();

    public Employerview(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayEmployerDashboard(int userId) {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n===== EMPLOYER DASHBOARD =====");
            System.out.println("1. Company Profile Management");
            System.out.println("2. Post a New Job");
            System.out.println("3. Manage My Job Postings");
            System.out.println("4. View & Review Applicants");
            System.out.println("5. search/filter Application"); 
            System.out.println("6. Notifications");
            System.out.println("7. Logout");
            System.out.print("Select an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine()); 

                switch (choice) {
                    case 1:
                        handleCompanyManagement(userId); 
                        break;
                    case 2:
                        postNewJob(userId); 
                        break;
                    case 3:
                        manageJobPostings(userId); 
                        break;
                    case 4:
                        handleViewApplications(userId); // Fixed method name
                        break;
                    case 5:
                         handleSearchApplicants(userId);   // NEW METHOD
                          break;
                    case 6:
                    	handleViewNotifications(userId);
                    	break;
                    case 7:
                        System.out.println("Logging out...");
                        logout = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

//    private void handleCompanyManagement(int userId) {
//        System.out.println("\n--- COMPANY PROFILE MANAGEMENT ---");
//        EmployerProfile profile = employerService.getProfile(userId);
//
//        if (profile == null) {
//            System.out.println("No profile found. Let's create one!");
//            profile = new EmployerProfile();
//            profile.setUserId(userId);
//        } else {
//            System.out.println("Current Company: " + profile.getCompanyName());
//        }
//
//        System.out.println("\nEnter Details (Press Enter to skip/keep current):");
//        System.out.print("Company Name: ");
//        String name = scanner.nextLine();
//        if (!name.isEmpty()) profile.setCompanyName(name);
//
//        System.out.print("Industry: ");
//        String ind = scanner.nextLine();
//        if (!ind.isEmpty()) profile.setIndustry(ind);
//
//        if (employerService.updateProfile(profile)) {
//            System.out.println("✅ Profile updated successfully!");
//        } else {
//            System.out.println("❌ Error saving profile.");
//        }
//    }
    private void handleCompanyManagement(int userId) {
        System.out.println("\n--- COMPANY PROFILE MANAGEMENT ---");
        EmployerProfile profile = employerService.getProfile(userId);

        if (profile == null) {
            System.out.println("No profile found. Let's create one!");
            profile = new EmployerProfile();
            profile.setUserId(userId);
        } else {
            System.out.println("Current Company: " + profile.getCompanyName());
        }

        System.out.println("\nEnter Details (Press Enter to skip/keep current):");

        System.out.print("Company Name [" + 
            (profile.getCompanyName() != null ? profile.getCompanyName() : "") + "]: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) profile.setCompanyName(name);

        System.out.print("Industry [" + 
            (profile.getIndustry() != null ? profile.getIndustry() : "") + "]: ");
        String ind = scanner.nextLine();
        if (!ind.isEmpty()) profile.setIndustry(ind);

        System.out.print("Company Size [" + 
            (profile.getCompanySize() != null ? profile.getCompanySize() : "") + "]: ");
        String size = scanner.nextLine();
        if (!size.isEmpty()) profile.setCompanySize(Integer.parseInt(size));

        System.out.print("Description [" + 
            (profile.getDescription() != null ? profile.getDescription() : "") + "]: ");
        String desc = scanner.nextLine();
        if (!desc.isEmpty()) profile.setDescription(desc);

        System.out.print("Website [" + 
            (profile.getWebsite() != null ? profile.getWebsite() : "") + "]: ");
        String website = scanner.nextLine();
        if (!website.isEmpty()) profile.setWebsite(website);

        System.out.print("Location [" + 
            (profile.getLocation() != null ? profile.getLocation() : "") + "]: ");
        String location = scanner.nextLine();
        if (!location.isEmpty()) profile.setLocation(location);

        if (employerService.updateProfile(profile)) {
            System.out.println("✅ Profile updated successfully!");
        } else {
            System.out.println("❌ Error saving profile.");
        }
    }


   private void postNewJob(int userId) {
    System.out.println("\n--- POST A NEW JOB ---");
    EmployerProfile profile = employerService.getProfile(userId);

    if (profile == null) {
        System.out.println("❌ Please create your company profile first.");
        return;
    }

    Job job = new Job();
    job.setEmployerId(userId);

    try {
        System.out.print("Job Title: ");
        job.setTitle(scanner.nextLine());
        System.out.print("Description: ");
        job.setDescription(scanner.nextLine());
        System.out.print("Experience Required: ");
        job.setExperienceRequired(Integer.parseInt(scanner.nextLine()));
        System.out.print("Education Required: ");
        job.setEducationRequired(scanner.nextLine());
        System.out.print("Location: ");
        job.setLocation(scanner.nextLine());
        System.out.print("Job Type (FULL_TIME/PART_TIME/INTERNSHIP/CONTRACT): ");
        job.setJobType(scanner.nextLine().toUpperCase());
        System.out.print("Min Salary: ");
        job.setSalaryMin(Double.parseDouble(scanner.nextLine()));
        System.out.print("Max Salary: ");
        job.setSalaryMax(Double.parseDouble(scanner.nextLine()));
        System.out.print("Deadline (YYYY-MM-DD): ");
        job.setDeadline(java.sql.Date.valueOf(scanner.nextLine()));

        // 1. Post job and get the ID back
        int generatedJobId = postJobService.postNewJobAndReturnId(job);

        if (generatedJobId != -1) {
            System.out.print("Enter skills required (comma-separated, e.g. Java, SQL, Python): ");
            String skillsLine = scanner.nextLine();
            
            if (!skillsLine.trim().isEmpty()) {
                String[] skillNames = skillsLine.split(",");
                for (String skill : skillNames) {
                    postJobService.addSkillToJob(generatedJobId, skill.trim());
                }
            }
            System.out.println("✅ Job and Skills posted successfully!");
        } else {
            System.out.println(" Failed to post job.");
        }
    } catch (Exception e) {
        System.out.println(" Invalid input: " + e.getMessage());
    }
}
    public void manageJobPostings(int employerId) {
    while (true) {
        List<Job> jobs = manageJobService.getEmployerJobs(employerId);
        
        System.out.println("\n--- 💼 YOUR JOB POSTINGS ---");
        if (jobs.isEmpty()) {
            System.out.println("You haven't posted any jobs yet.");
            return;
        }

        // Displaying scannable list
        System.out.printf("%-5s | %-20s | %-12s | %-10s\n", "ID", "Title", "Status", "Deadline");
        System.out.println("------------------------------------------------------------");
        for (Job job : jobs) {
            System.out.printf("%-5d | %-20s | %-12s | %-10s\n", 
                job.getJobId(), job.getTitle(), job.getStatus(), job.getDeadline());
        }

        System.out.print("\nEnter Job ID to Manage (or 0 to go back): ");
        int jobId = -1;
        try {
            jobId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter a valid number.");
            continue;
        }

        if (jobId == 0) break;

        // Verify the job belongs to this employer before proceeding
        Job selectedJob = manageJobService.getJobById(jobId);
        if (selectedJob != null && selectedJob.getEmployerId() == employerId) {
            showJobManagementMenu(selectedJob);
        } else {
            System.out.println("❌ Job not found or unauthorized access.");
        }
    }
}
    
    private void showJobManagementMenu(Job job) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MANAGE JOB: " + job.getTitle() + " ---");
            System.out.println("1. Edit Job Details (Title, Salary, etc.)");
            System.out.println("2. Manage Required Skills");
            System.out.println("3. Close Job Posting");
            System.out.println("4. Delete Job Posting");
            System.out.println("5. Back to List");
            System.out.print("Selection: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    // Call your existing edit logic
                    System.out.print("New Title (leave blank to keep current): ");
                    String newTitle = scanner.nextLine();
                    if(!newTitle.isEmpty()) job.setTitle(newTitle);
                    
                    if(manageJobService.editJob(job)) {
                        System.out.println("✅ Job updated successfully!");
                    }
                    break;

                case "2":
                    // THIS IS THE NEW SKILL MANAGEMENT CALL
                    manageSkillsForJob(job.getJobId());
                    break;

                case "3":
                    if(manageJobService.closeJob(job.getJobId())) {
                        System.out.println("Job status set to CLOSED.");
                    }
                    break;

                case "4":
                    System.out.print("Are you sure? (Y/N): ");
                    if(scanner.nextLine().equalsIgnoreCase("Y")) {
                        manageJobService.removeJob(job.getJobId());
                        System.out.println("✅ Job deleted.");
                        back = true;
                    }
                    break;

                case "5":
                    back = true;
                    break;
            }
        }
    }

    private void manageSkillsForJob(int jobId) {
        while (true) {
            List<Skill> skills = manageJobService.getJobSkills(jobId);
            System.out.println("\n--- REQUIRED SKILLS ---");
            if (skills.isEmpty()) {
                System.out.println("(No skills listed yet)");
            } else {
                for (Skill s : skills) {
                    System.out.println("- " + s.getSkillName());
                }
            }

            System.out.print("\n[A] Add Skill | [R] Remove Skill | [B] Back: ");
            String action = scanner.nextLine().toUpperCase();

            if (action.equals("A")) {
                System.out.print("Enter skill name: ");
                String newSkill = scanner.nextLine().trim();
                if (!newSkill.isEmpty()) {
                    manageJobService.addSkill(jobId, newSkill);
                    System.out.println("✅ Skill added.");
                }
            } else if (action.equals("R")) {
                System.out.print("Enter skill name to remove: ");
                String removeSkill = scanner.nextLine().trim();
                if (manageJobService.removeSkill(jobId, removeSkill)) {
                    System.out.println(" Skill removed.");
                } else {
                    System.out.println(" Skill not found on this job.");
                }
            } else if (action.equals("B")) {
                break;
            }
        }
    }
    private void handleEditFlow(int jobId) {
        Job job = jobService.getJobById(jobId);
        if (job == null) return;
        System.out.print("New Title [" + job.getTitle() + "]: ");
        String title = scanner.nextLine();
        if (!title.isEmpty()) job.setTitle(title);
        
        if (jobService.updateJob(job)) System.out.println("✅ Updated!");
    }

//    private void handleViewApplications(int currentUserId) {
//        JobApplicationService appService = new JobApplicationService();
//        List<JobApplication> apps = appService.getApplicationsForEmployer(currentUserId);
//
//        System.out.println("\n--- RECEIVED APPLICATIONS ---");
//        if (apps.isEmpty()) {
//            System.out.println("No applications received yet.");
//        } else {
//        	System.out.printf("%-8s | %-8s | %-12s | %-15s | %-20s\n", 
//                    "App ID", "Job ID", "Seeker ID", "Status", "Applied Date");
//            for (JobApplication app : apps) {
//                System.out.printf("%-8d | %-8d | %-12d | %-15s | %-20s\n", 
//                    app.getApplicationId(), app.getJobId(), app.getUserId(),app.getStatus(),app.getAppliedAt());
//            }
//            System.out.print("\nEnter App ID to review details (or 0 to back): ");
//            try {
//                int appId = Integer.parseInt(scanner.nextLine());
//                if (appId != 0) {
//                    reviewApplication(apps, appId);
//                }
//            } catch (NumberFormatException e) {
//                System.out.println("Invalid input.");
//        }
//        }
//    }
    private void handleViewApplications(int currentUserId) {

        JobApplicationService appService = new JobApplicationService();
        List<JobApplication> apps = appService.getApplicationsForEmployer(currentUserId);

        System.out.println("\n--- RECEIVED APPLICATIONS ---");

        if (apps == null || apps.isEmpty()) {
            System.out.println("No active applications received yet.");
            return;
        }

        System.out.printf("%-8s | %-8s | %-12s | %-15s | %-20s%n",
                "App ID", "Job ID", "Seeker ID", "Status", "Applied Date");

        System.out.println("-----------------------------------------------------------------------");

        for (JobApplication app : apps) {
            System.out.printf("%-8d | %-8d | %-12d | %-15s | %-20s%n",
                    app.getApplicationId(),
                    app.getJobId(),
                    app.getUserId(),
                    app.getStatus(),
                    app.getAppliedAt());
        }

        System.out.print("\nEnter App ID to review (0 to Back): ");

        try {
            int appId = Integer.parseInt(scanner.nextLine());

            if (appId == 0) return;

            reviewApplication(apps, appId);

        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter a valid number.");
        }
    }
    
    private void handleSearchApplicants(int employerId) {

        JobApplicationService appService = new JobApplicationService();

        System.out.println("\n--- SEARCH / FILTER APPLICANTS ---");

        try {
            System.out.print("Minimum Experience (0 to skip): ");
            int exp = Integer.parseInt(scanner.nextLine());

            System.out.print("Skill (Enter NA to skip): ");
            String skill = scanner.nextLine();

            System.out.print("Education (Enter NA to skip): ");
            String education = scanner.nextLine();

            List<JobApplication> filtered =
                    appService.searchApplicantsForEmployer(
                            employerId, exp, skill, education);

            if (filtered == null || filtered.isEmpty()) {
                System.out.println("No matching applicants found.");
                return;
            }

            System.out.printf("%-8s | %-12s | %-12s | %-15s\n",
                    "App ID", "User ID", "Experience", "Education");

            System.out.println("------------------------------------------------");

            for (JobApplication app : filtered) {
                System.out.printf("%-8d | %-12d | %-12d | %-15s\n",
                        app.getApplicationId(),
                        app.getUserId(),
                        app.getExperience(),     // we will map this
                        app.getEducation());
            }

        } catch (Exception e) {
            System.out.println("❌ Invalid input.");
        }
    }


    private void reviewApplication(List<JobApplication> apps, int appId) {
        for (JobApplication app : apps) {
            if (app.getApplicationId() == appId) {
                System.out.println("\n--- Application Review ---");
                System.out.println("Applicant User ID: " + app.getUserId());
                System.out.println("Cover Letter: " + (app.getCoverLetter() != null ? app.getCoverLetter() : "No cover letter provided."));
                System.out.println("\nActions:");
                System.out.println("1. Shortlist");
                System.out.println("2. Reject");
                System.out.println("3. Back");

                System.out.print("Choose option: ");
                int choice = Integer.parseInt(scanner.nextLine());

                JobApplicationService applicationService = new JobApplicationService();
                boolean success = false;

                switch (choice) {
                    case 1:
                        success = applicationService
                                .updateApplicationStatus(app.getApplicationId(), "SHORTLISTED");
                        break;

                    case 2:
                        success = applicationService
                                .updateApplicationStatus(app.getApplicationId(), "REJECTED");
                        break;

                    case 3:
                        return;
                    default:
                        System.out.println("Invalid option.");
                        return;
                }

                if (success) {
                    System.out.println("✅ Application status updated successfully.");
                } else {
                    System.out.println("❌ Failed to update application status.");
                }
                return;
            }
        }
        System.out.println("❌ Application ID not found in your list.");
    }
 // --- ADD THESE BACK INSIDE THE CLASS ---

    public void manageProjects(int userId) {
        int resumeId = resumeService.ensureResumeExists(userId);
        while (true) {
            List<Project> projects = projectService.getProjects(resumeId);
            System.out.println("\n--- 🛠️ MY PROJECTS ---");
            if (projects.isEmpty()) {
                System.out.println("No projects found.");
            } else {
                for (Project p : projects) {
                    System.out.println(p.getProjectId() + ". " + p.getTitle() + " | Tech: " + p.getTechStack());
                }
            }

            System.out.println("\nActions: [1] Add [2] Edit [3] Delete [4] Back");
            System.out.print("Select action: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addProject(resumeId);
                case "2" -> editProject(resumeId);
                case "3" -> deleteProject();
                case "4" -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    public void manageSkills(int userId) {
        int resumeId = resumeService.ensureResumeExists(userId);
        while (true) {
            System.out.println("\n--- MANAGE SKILLS ---");
            List<Skill> mySkills = skillService.getUserSkills(resumeId);
            if (mySkills.isEmpty()) {
                System.out.println("Your Skills: None");
            } else {
                mySkills.forEach(s -> System.out.println("  - [" + s.getSkillId() + "] " + s.getSkillName()));
            }

            System.out.println("\n1. Select from Master List\n2. Add Custom Skill\n3. Delete a Skill\n4. Back");
            System.out.print("Choice: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> {
                        System.out.println("\n--- MASTER SKILL LIST ---");
                        skillService.getMasterList().forEach(s -> System.out.println(s.getSkillId() + ": " + s.getSkillName()));
                        System.out.print("Enter IDs (comma separated): ");
                        String[] ids = scanner.nextLine().split(",");
                        skillService.addExistingSkills(resumeId, ids);
                    }
                    case 2 -> {
                        System.out.print("Enter custom skill name: ");
                        skillService.addCustomSkill(resumeId, scanner.nextLine());
                    }
                    case 3 -> {
                        System.out.print("Enter Skill ID to delete: ");
                        skillService.deleteSkill(resumeId, Integer.parseInt(scanner.nextLine()));
                    }
                    case 4 -> { return; }
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid Input.");
            }
        }
    }

    // Supporting methods for Projects
    private void addProject(int resumeId) {
        Project p = new Project();
        p.setResumeId(resumeId);
        System.out.print("Enter Project Title: ");
        p.setTitle(scanner.nextLine());
        System.out.print("Enter Description: ");
        p.setDescription(scanner.nextLine());
        p.setTechStack(collectTechStack(resumeId));
        if (projectService.addProject(p)) System.out.println("✅ Project added!");
    }

    private String collectTechStack(int resumeId) {
        // ... (Your collectTechStack logic from original code) ...
        return skillService.getUserSkills(resumeId).stream()
                .map(Skill::getSkillName).distinct().collect(Collectors.joining(", "));
    }

    private void editProject(int resumeId) {
        System.out.print("Enter Project ID to edit: ");
        int id = Integer.parseInt(scanner.nextLine());
        Project p = projectService.getProject(id);
        if (p != null) {
            System.out.print("New Title: ");
            p.setTitle(scanner.nextLine());
            p.setTechStack(collectTechStack(resumeId));
            projectService.updateProject(p);
        }
    }

    private void deleteProject() {
        System.out.print("Enter Project ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (projectService.deleteProject(id)) System.out.println("✅ Deleted.");
    }
     // End of Employerview Class
    private void handleViewNotifications(int userId) {
        NotificationService notificationService = new NotificationService();
        List<Notification> notifications = notificationService.fetchUserNotifications(userId);

        System.out.println("\n--- 🔔 YOUR NOTIFICATIONS ---");
        if (notifications == null || notifications.isEmpty()) {
            System.out.println("No notifications found.");
            return;
        }

        // Adjusted headers to match the notification context
        System.out.printf("%-5s | %-8s | %-50s | %-20s\n", "ID", "Status", "Message", "Time");
        System.out.println("---------------------------------------------------------------------------------------------");

        for (Notification n : notifications) {
            String status = n.isRead() ? "READ" : "NEW!";
            System.out.printf("%-5d | %-8s | %-50s | %-20s\n", 
                n.getNotificationId(), // Changed from n.getId() to match your model
                status, 
                n.getMessage(), 
                n.getCreatedAt());
        }

        System.out.print("\nEnter Notification ID to mark as read (0 to go back): ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (id > 0) {
                boolean updated = notificationService.markNotificationRead(id);
                if (updated) {
                    System.out.println("✅ Notification marked as read.");
                } else {
                    System.out.println("❌ Could not find a notification with that ID.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Please enter a valid numeric ID.");
        }
    }
}