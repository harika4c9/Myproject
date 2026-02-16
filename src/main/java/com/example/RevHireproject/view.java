package com.example.RevHireproject;
import java.util.Scanner;

import com.example.RevHireproject.models.Certification;
import com.example.RevHireproject.models.Education;
import com.example.RevHireproject.models.Experience;
import com.example.RevHireproject.models.Job;
import com.example.RevHireproject.models.JobApplication;
import com.example.RevHireproject.models.JobSeekerProfile;
import com.example.RevHireproject.models.Notification;
//import com.example.RevHireproject.models.Project;
import com.example.RevHireproject.models.Skill;
import com.example.RevHireproject.models.User;
import com.example.RevHireproject.service.CertificationService;
import com.example.RevHireproject.service.EducationService;
import com.example.RevHireproject.service.ExperienceService;
import com.example.RevHireproject.service.JobApplicationService;
import com.example.RevHireproject.service.JobSeekerProfileService;
import com.example.RevHireproject.service.JobService;
import com.example.RevHireproject.service.NotificationService;
import com.example.RevHireproject.service.ProjectService;
import com.example.RevHireproject.service.ResumeService;
import com.example.RevHireproject.service.SkillService;
import com.example.RevHireproject.service.UserService;

import java.sql.Date;
import java.util.List;

public class view {
	private Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();
    private Employerview employerview = new Employerview(scanner);
//    private JobSeekerProfileService profileService1 = new JobSeekerProfileService();

    /**
     * Handles the Registration Flow
     */
    public void displayRegisterMenu() {
        System.out.println("\n--- User Registration ---");
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter Role (JOB_SEEKER / EMPLOYER): ");
        String role = scanner.nextLine().toUpperCase();
        
        System.out.print("Set a Security Question: ");
        String question = scanner.nextLine();
        
        System.out.print("Set the Security Answer: ");
        String answer = scanner.nextLine();

        // Creating the User object (Make sure your User model has this constructor)
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setRole(role);
        newUser.setSecurityQuestion(question);
        newUser.setSecurityAnswer(answer);

        String result = userService.registerUser(newUser);
        System.out.println("\n>>> " + result);
    }

    /**
     * Handles the Login Flow
     */
    public void displayLoginMenu() {
        System.out.println("\n--- User Login ---");
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User loggedInUser = userService.loginUser(email, password);

        if (loggedInUser != null) {
            System.out.println("\nSUCCESS: Welcome " + loggedInUser.getEmail() + " [" + loggedInUser.getRole() + "]");
            // Logic for showing different dashboards based on role would go here
            if (loggedInUser.getRole().equalsIgnoreCase("JOB_SEEKER")) {
                System.out.println("Login Successful!");
                displayJobSeekerDashboard(loggedInUser.getUserId()); // Call the dashboard here
            } else {
                System.out.println("Opening Employer Dashboard...");
                employerview.displayEmployerDashboard(loggedInUser.getUserId());
            }
        } else {
            System.out.println("\nERROR1: Invalid email or password.");
        }
    }

    /**
     * Handles the Forgot Password Flow (3-Step Process)
     */
    public void displayForgotPasswordMenu() {
        System.out.println("\n--- Forgot Password Recovery ---");
        
        System.out.print("Enter your registered Email: ");
        String email = scanner.nextLine();

        // Step 1: Fetch Question via Service
        String question = userService.getSecurityQuestion(email);
        
        if (question.equals("User not found.") || question.equals("Email cannot be empty.")) {
            System.out.println(">>> " + question);
            return;
        }

        // Step 2: Show Question and get Answer
        System.out.println("Security Question: " + question);
        System.out.print("Your Answer: ");
        String answer = scanner.nextLine();

        // Step 3: Verify Answer and Update Password
        if (userService.verifySecurityAnswer(email, answer)) {
            System.out.println("Verification Successful!");
            System.out.print("Enter New Password: ");
            String newPass = scanner.nextLine();
            
            String result = userService.resetPassword(email, newPass);
            System.out.println(">>> " + result);
        } else {
            System.out.println(">>> Verification Failed: Incorrect answer.");
        }
    }
    private JobService jobService = new JobService();
    private JobApplicationService applicationService = new JobApplicationService();
    private JobApplication jobApplication = new JobApplication();
    private JobSeekerProfileService profileService = new JobSeekerProfileService();
    private ExperienceService experienceService = new ExperienceService();
    private EducationService educationService = new EducationService();
    private ResumeService resumeService = new ResumeService();
    private CertificationService certificationService = new CertificationService();
    private ProjectService projectService = new ProjectService();
    private SkillService skillService = new SkillService();
    private JobApplicationService jobApplicationService = new JobApplicationService();
    
    private void displayJobSeekerDashboard(int userId) {
    	boolean back = false;
        while (!back) {
            System.out.println("\n========= JOB SEEKER DASHBOARD =========");
            System.out.println("1. View/Update My Profile");
            System.out.println("2. Manage Resume (Education & Experience)");
            System.out.println("3. Search and Apply for Jobs");
            System.out.println("4. View My Applications");
            System.out.println("5. Notification");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");
             try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    handleProfileManagement(userId);
                    break;
                case 2:
                    handleResumeManagement(userId);
                    break;
                case 3:
                    handleJobSearch(userId);
                    break;
                case 4:
                    handleViewApplications(userId);
                    break;
                case 5:
                	handleViewNotifications(userId);
                	break;
                case 6:
                	System.out.println("logging out...");
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        catch(Exception e) {
        	System.out.println("Please enter a valid number.");
        }
    }
  }
    private void handleProfileManagement(int userId) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- PROFILE MANAGEMENT ---");
            System.out.println("1. Personal Details");
            System.out.println("2. Manage Education");
            System.out.println("3. Manage Work Experience");
            System.out.println("4. Manage Skills");
            //System.out.println("5. Manage Projects");
            System.out.println("6. Manage Certifications");
            System.out.println("7. Back to Dashboard");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) { 
                case 1: managePersonalDetails(userId); break;
                case 2: manageEducation(userId); break;
                case 3: manageExperience(userId); break;
                case 4: manageSkills(userId); break;
                //case 5: manageProjects(userId); break;
                case 6: manageCertifications(userId); break;
                case 7: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
    	// --- SKILLS MANAGEMENT ---
    public void manageSkills(int userId) { 
    // 1. GET THE RESUME ID HERE using your ResumeService
    // This defines 'resumeId' so the rest of the code can see it.
    int resumeId = resumeService.ensureResumeExists(userId);

    // Safety check
    if (resumeId == -1) {
        System.out.println("❌ Error: Could not retrieve or create a resume profile.");
        return;
    }

    boolean back = false;
    while (!back) {
        System.out.println("\n--- 🛠️ SKILLS MANAGEMENT ---");
        
        // 2. Now 'resumeId' is recognized by the compiler!
        List<Skill> skillList = skillService.getSkillsByResumeId(resumeId);
        
        if (skillList == null || skillList.isEmpty()) {
            System.out.println("[ No skills found on your profile ]");
        } else {
            System.out.printf("%-20s \n", "Skill Name");
            System.out.println("-------------------------------------------");
            for (Skill s : skillList) {
                System.out.printf("%-20s \n", s.getSkillName()); 
                    
            }
        }

        System.out.print("\n[A] Add | [D] Delete | [B] Back: ");
        String action = scanner.nextLine().trim().toUpperCase();

        switch (action) {
            case "A":
                System.out.print("Skill Name: ");
                String name = scanner.nextLine().trim();
                
                String level = scanner.nextLine().trim();
                
                // Uses the ID we fetched at the start
                if (skillService.addSkill(resumeId, name, level)) {
                    System.out.println("✅ Skill added successfully!");
                } else {
                    System.out.println("❌ Failed to add. Skill might already exist.");
                }
                break;

            case "D":
                System.out.print("Enter Skill Name to remove: ");
                String toDelete = scanner.nextLine().trim();
                if (skillService.deleteSkill(resumeId, toDelete)) {
                    System.out.println("✅ Skill removed.");
                } else {
                    System.out.println("❌ Skill not found on your profile.");
                }
                break;

            case "B":
                back = true;
                break;
        }
    }
}
    	// --- PROJECTS MANAGEMENT ---
    
//    private void manageProjects(int userId) {
//        int resumeId = resumeService.ensureResumeExists(userId);
//        if (resumeId == -1) return;
//
//        while (true) {
//            System.out.println("\n--- MANAGE PROJECTS ---");
//            List<Project> projects = projectService.getProjectsByResumeId(resumeId);
//
//            if (projects.isEmpty()) {
//                System.out.println("(No projects found)");
//            } else {
//                for (Project p : projects) {
//                    System.out.println("[" + p.getProjectId() + "] " + p.getTitle());
//                    System.out.println("    Desc: " + p.getDescription());
//                }
//            }
//
//            System.out.print("\nOptions: [A] Add New | [D] Delete | [B] Back: ");
//            String action = scanner.nextLine().trim().toUpperCase();
//
//            if (action.equals("B")) break;
//
//            if (action.equals("A")) {
//                Project p = new Project();
//                p.setResumeId(resumeId);
//
//                System.out.print("Project Title: ");
//                p.setTitle(scanner.nextLine());
//
//                System.out.print("Description: ");
//                p.setDescription(scanner.nextLine());
//
//                if (projectService.addProject(p)) {
//                    System.out.println("✅ Project saved.");
//                } else {
//                    System.out.println("❌ Failed to save project.");
//                }
//
//            } else if (action.equals("D")) {
//                System.out.print("Enter Project ID to delete: ");
//                String input = scanner.nextLine();
//
//                try {
//                    int id = Integer.parseInt(input);
//                    if (projectService.deleteProject(id)) {
//                        System.out.println("✅ Project deleted.");
//                    } else {
//                        System.out.println("❌ Project not found.");
//                    }
//                } catch (NumberFormatException e) {
//                    System.out.println("❌ Please enter a valid numeric Project ID.");
//                }
//
//            } else {
//                System.out.println("❌ Invalid option.");
//            }
//        }
//    }

//    	private void manageProjects(int userId) {
//    	    int resumeId = resumeService.ensureResumeExists(userId);
//    	    if (resumeId == -1) return;
//
//    	    while (true) {
//    	        System.out.println("\n--- MANAGE PROJECTS ---");
//    	        List<Project> projects = projectService.getProjectsByResumeId(resumeId);
//    	        
//    	        if (projects.isEmpty()) {
//    	            System.out.println("(No projects found)");
//    	        } else {
//    	            for (Project p : projects) {
//    	                System.out.println("[" + p.getProjectId() + "] " + p.getTitle());
//    	                System.out.println("    Desc: " + p.getDescription());
//    	            }
//    	        }
//
//    	        System.out.print("\nOptions: [A] Add New | [D] Delete | [B] Back: ");
//    	        String action = scanner.nextLine().trim().toUpperCase();
//    	        if (action.equals("B")) break;
//
//    	        if (action.equals("A")) {
//    	            Project p = new Project();
//    	            p.setResumeId(resumeId);
//    	            System.out.print("Project Title: ");
//    	            p.setTitle(scanner.nextLine());
//    	            System.out.print("Description: ");
//    	            p.setDescription(scanner.nextLine());
//    	            if (projectService.addProject(p)) System.out.println(">> Project saved.");
//    	        } else if (action.equals("D")) {
//    	            System.out.print("Enter Project ID to delete: ");
//    	            int id = Integer.parseInt(scanner.nextLine());
//    	            projectService.deleteProject(id);
//    	        }
//    	    }
//    	}

//    	// --- CERTIFICATIONS MANAGEMENT ---
    private void manageCertifications(int userId) {
    boolean back = false;
    while (!back) {
        System.out.println("\n--- MANAGE CERTIFICATIONS ---");
        List<Certification> certs = certificationService.getCertifications(userId);
        
        if (certs.isEmpty()) {
            System.out.println("(No certifications found)");
        } else {
            System.out.println(String.format("%-5s | %-20s | %-20s | %s", "ID", "Certification", "Organization", "Date"));
            System.out.println("--------------------------------------------------------------------------------");
            for (Certification c : certs) {
                System.out.printf("[%d] %-20s | %-20s | %s\n", 
                    c.getCertId(), c.getCertName(), c.getIssuingOrganization(), c.getIssueDate());
            }
        }

        System.out.print("\nOptions: [A] Add | [D] Delete | [B] Back: ");
        String action = scanner.nextLine().trim().toUpperCase();

        switch (action) {
            case "A":
                Certification c = new Certification();
                c.setUserId(userId);
                System.out.print("Certification Name: ");
                c.setCertName(scanner.nextLine());
                System.out.print("Issuing Organization: ");
                c.setIssuingOrganization(scanner.nextLine());
                System.out.print("Issue Date (YYYY-MM-DD): ");
                try {
                    c.setIssueDate(Date.valueOf(scanner.nextLine()));
                    if (certificationService.addCertification(c)) {
                        System.out.println(">> Certification added successfully!");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(">> Invalid date format.");
                }
                break;
            case "D":
                System.out.print("Enter Certification ID to delete: ");
                try {
                    int id = Integer.parseInt(scanner.nextLine());
                    if (certificationService.removeCertification(id)) {
                        System.out.println(">> Certification deleted.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println(">> Invalid ID.");
                }
                break;
            case "B":
                back = true;
                break;
            default:
                System.out.println(">> Invalid option.");
        }
    }
}
    private void handleResumeManagement(int userId) {
    	  boolean back = false;
          while (!back) {
              System.out.println("\n--- PROFILE MANAGEMENT ---");
              System.out.println("1. Personal Details");
              System.out.println("2. Manage Education");
              System.out.println("3. Manage Work Experience");
              System.out.println("4. Manage Skills");
              System.out.println("5. Manage Projects");
              System.out.println("6. Manage Certifications");
              System.out.println("7. Back to Dashboard");
              System.out.print("Select an option: ");

//              int choice = scanner.nextInt();
//              scanner.nextLine(); // Clear buffer
              String input = scanner.nextLine();

              int choice;
              try {
                  choice = Integer.parseInt(input);
              } catch (NumberFormatException e) {
                  System.out.println("❌ Please enter a valid number.");
                  continue;
              }


              switch (choice) {
                  case 1: managePersonalDetails(userId); break;
                  case 2: manageEducation(userId); break;
                  case 3: manageExperience(userId); break;
                  case 4: employerview.manageSkills(userId); break;
                  case 5: employerview.manageProjects(userId); break;
                  case 6: manageCertifications(userId); break;
                  case 7: back = true; break;
                  default: System.out.println("Invalid choice.");
              }
          }
    }

   private void managePersonalDetails(int userId) {
    // 1. Corrected service name
    JobSeekerProfile profile = profileService.getProfileByUserId(userId);

    if (profile != null) {
        System.out.println("\n--- CURRENT PERSONAL DETAILS ---");
        System.out.println("1. Name: " + profile.getFullName());
        System.out.println("2. Phone: " + profile.getPhone());
        System.out.println("3. Location: " + profile.getLocation());
        System.out.println("4. Experience: " + profile.getTotalExperience() + " years");
        System.out.println("5. Exit (Back to Menu)");
        System.out.print("Select a number to update field, or 5 to go back: ");
        
        // Ensure we handle non-integer input gracefully
        if (!scanner.hasNextInt()) {
            scanner.nextLine(); 
            return;
        }
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (choice == 5) return;

        System.out.print("Enter new value: ");
        String newValue = scanner.nextLine();

        try {
            switch (choice) {
                case 1 -> profile.setFullName(newValue);
                case 2 -> profile.setPhone(newValue);
                case 3 -> profile.setLocation(newValue);
                case 4 -> profile.setTotalExperience(Integer.parseInt(newValue));
                default -> System.out.println("Invalid choice.");
            }

            // 2. Fixed variable name from profileService1 to profileService
            if (profileService.updateProfile(profile)) {
                System.out.println("Profile updated successfully!");
            } else {
                System.out.println("Error: Could not update profile in database.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Experience must be a number.");
        }

    } else {
        // Creation logic
        System.out.println("No profile found. Please create one.");
        createProfileFlow(userId); // Recommended to move creation to its own method
    }
}
   private void createProfileFlow(int userId) {
	    System.out.println("\n--- CREATE YOUR PROFILE ---");
	    JobSeekerProfile newProfile = new JobSeekerProfile();
	    newProfile.setUserId(userId);

	    System.out.print("Enter Full Name: ");
	    newProfile.setFullName(scanner.nextLine());

	    System.out.print("Enter Phone Number: ");
	    newProfile.setPhone(scanner.nextLine());

	    System.out.print("Enter Location (City): ");
	    newProfile.setLocation(scanner.nextLine());

	    System.out.print("Enter Years of Experience: ");
	    while (!scanner.hasNextInt()) {
	        System.out.println("Please enter a valid number for experience.");
	        scanner.next(); 
	    }
	    newProfile.setTotalExperience(scanner.nextInt());
	    scanner.nextLine(); // Clear the buffer!

	    // Call your service
	    if (profileService.createProfile(newProfile)) {
	        System.out.println("\n✅ Profile created successfully!");
	    } else {
	        System.out.println("\n❌ Failed to create profile. Please try again.");
	    }
	}
   
//   EDUCATION
   private void manageEducation(int userId) {
	   boolean back = false; // Ensure this is declared inside the method
	    while (!back) {
        List<Education> eduList = educationService.getEducationByUserId(userId);
        System.out.println("\n--- MANAGE EDUCATION ---");

        if (eduList.isEmpty()) {
            System.out.println("(No education records found)");
            
            // Per your requirement: Check/Create resume here if it doesn't exist
            // This ensures the foreign key dependency is met immediately
            resumeService.prepareResume(userId); 
        } else {
            for (int i = 0; i < eduList.size(); i++) {
                Education e = eduList.get(i);
                System.out.println((i + 1) + ". " + e.getDegree() + " | " + e.getInstitution()+ e.getStartYear() + " - " +
                	    e.getEndYear());
            }
        }

        System.out.println("\nOptions: [A] Add New | [E] Edit | [D] Delete | [B] Back");
        System.out.print("Select action: ");
        String action = scanner.nextLine().trim().toUpperCase();

        switch (action) {
        case "A": 
            addNewEducationFlow(userId);
            break;
        case "E": 
            editEducationFlow(eduList);
            break;
        case "D": 
            deleteEducationFlow(eduList);
            break;
        case "B": 
            back = true; // This will now work correctly
            break;
        default: 
            System.out.println("Invalid option.");
    }
    }}


private void addNewEducationFlow(int userId) {
    // We already handled resume creation in manageEducation, 
    // but the Service call here provides a double-layer of safety.
    Education edu = new Education();
    edu.setUserId(userId);

    System.out.print("Enter Institution: ");
    edu.setInstitution(scanner.nextLine());

    System.out.print("Enter Degree: ");
    edu.setDegree(scanner.nextLine());

    try {
        System.out.print("Enter Start Year (YYYY): ");
        edu.setStartYear(Integer.parseInt(scanner.nextLine()));

        System.out.print("Enter End Year (YYYY): ");
        edu.setEndYear(Integer.parseInt(scanner.nextLine()));

        if (educationService.addEducation(edu)) {
            System.out.println("✅ Education added successfully!");
        } else {
            System.out.println("❌ Failed to add. Please ensure your Personal Profile is created.");
        }
    } catch (NumberFormatException e) {
        System.out.println("❌ Invalid year. Use numbers only.");
    }
}

	private void editEducationFlow(List<Education> eduList) {
	    if (eduList.isEmpty()) {
	        System.out.println("Nothing to edit.");
	        return;
	    }
	    System.out.print("Enter the list number to edit: ");
	    int index = scanner.nextInt() - 1;
	    scanner.nextLine(); // consume newline
	
	    if (index >= 0 && index < eduList.size()) {
	        Education edu = eduList.get(index);
	        System.out.println("Editing: " + edu.getDegree());
	        
	        System.out.print("New Institution (Leave blank to keep current): ");
	        String inst = scanner.nextLine();
	        if (!inst.isBlank()) edu.setInstitution(inst);
	
	        System.out.print("New Degree (Leave blank to keep current): ");
	        String deg = scanner.nextLine();
	        if (!deg.isBlank()) edu.setDegree(deg);
	
	        if (educationService.updateEducation(edu)) {
	            System.out.println("✅ Updated successfully!");
	        } else {
	            System.out.println("❌ Update failed.");
	        }
	    } else {
	        System.out.println("Invalid number.");
	    }
	}
	
	private void deleteEducationFlow(List<Education> eduList) {
	    if (eduList.isEmpty()) {
	        System.out.println("Nothing to delete.");
	        return;
	    }
	    System.out.print("Enter the list number to delete: ");
	    int index = scanner.nextInt() - 1;
	    scanner.nextLine(); // consume newline
	
	    if (index >= 0 && index < eduList.size()) {
	        int idToDelete = eduList.get(index).getEducationId();
	        if (educationService.deleteEducation(idToDelete)) {
	            System.out.println("✅ Deleted successfully!");
	        } else {
	            System.out.println("❌ Delete failed.");
	        }
	    } else {
	        System.out.println("Invalid number.");
	    }
	}
	private void manageExperience(int userId) {
	    // 1. Check/Create Resume immediately using your Service logic
	    if (!resumeService.prepareResume(userId)) {
	        System.out.println(">> Error: Could not prepare Resume Profile. Cannot manage experience.");
	        return;
	    }
	
	    // 2. Fetch the valid Resume ID to use for Experience records
	    // Note: Ensure your Service's getResumeIdByUserId calls the DAO instead of returning 0
	    int resumeId = resumeService.ensureResumeExists(userId);
	
	    if (resumeId == -1) {
	        System.out.println(">> Error: Failed to retrieve a valid Resume ID.");
	        return;
	    }
	
	    boolean back = false;
	    while (!back) {
	        System.out.println("\n--- MANAGE EXPERIENCE ---");
	        List<Experience> expList = experienceService.getExperienceList(resumeId);
	
	        if (expList == null || expList.isEmpty()) {
	            System.out.println("(No experience records found)");
	        } else {
	            System.out.println(String.format("%-5s | %-18s | %-18s | %s", "ID", "Role", "Company", "Period"));
	            System.out.println("----------------------------------------------------------------------");
	            for (Experience e : expList) {
	                System.out.printf("[%d] %-18s | %-18s | %s to %s\n", 
	                    e.getExperienceId(), e.getJobRole(), e.getCompany(), e.getStartDate(), e.getEndDate());
	            }
	        }
	
	        System.out.println("\nOptions: [A] Add New | [E] Edit | [D] Delete | [B] Back");
	        System.out.print("Select action: ");
	        String action = scanner.nextLine().trim().toUpperCase();
	
	        switch (action) {
	            case "A":
	                addNewExperienceFlow(resumeId);
	                break;
	            case "E":
	                editExperienceFlow(expList);
	                break;
	            case "D":
	                deleteExperienceFlow(expList);
	                break;
	            case "B":
	                back = true;
	                break;
	            default:
	                System.out.println(">> Invalid option. Try again.");
	        }
	    }
	}
	
	// --- Helper Methods for Clarity ---
	
	private void addNewExperienceFlow(int resumeId) {
	    try {
	        Experience newExp = new Experience();
	        newExp.setResumeId(resumeId);
	
	        System.out.print("Company: "); 
	        newExp.setCompany(scanner.nextLine());
	        System.out.print("Role: "); 
	        newExp.setJobRole(scanner.nextLine());
	        System.out.print("Start Date (YYYY-MM-DD): "); 
	        newExp.setStartDate(Date.valueOf(scanner.nextLine()));
	        System.out.print("End Date (YYYY-MM-DD): "); 
	        newExp.setEndDate(Date.valueOf(scanner.nextLine()));
	        System.out.print("Description: "); 
	        newExp.setDescription(scanner.nextLine());
	
	        if (experienceService.addWorkHistory(newExp)) {
	            System.out.println(">> Experience added successfully!");
	        } else {
	            System.out.println(">> Error: Could not save experience.");
	        }
	    } catch (IllegalArgumentException e) {
	        System.out.println(">> Invalid Date Format! Please use YYYY-MM-DD.");
	    }
	}
	
	private void editExperienceFlow(List<Experience> expList) {
	    if (expList == null || expList.isEmpty()) {
	        System.out.println(">> No records to edit.");
	        return;
	    }
	    System.out.print("Enter Experience ID to Edit: ");
	    try {
	        int editId = Integer.parseInt(scanner.nextLine());
	        Experience editExp = new Experience();
	        editExp.setExperienceId(editId);
	
	        System.out.print("New Company: "); 
	        editExp.setCompany(scanner.nextLine());
	        System.out.print("New Role: "); 
	        editExp.setJobRole(scanner.nextLine());
	        System.out.print("New Description: "); 
	        editExp.setDescription(scanner.nextLine());
	
	        if (experienceService.updateWorkHistory(editExp)) {
	            System.out.println(">> Update successful!");
	        } else {
	            System.out.println(">> Error: Update failed.");
	        }
	    } catch (NumberFormatException e) {
	        System.out.println(">> Invalid ID.");
	    }
	}
	
	private void deleteExperienceFlow(List<Experience> expList) {
	    if (expList == null || expList.isEmpty()) {
	        System.out.println(">> No records to delete.");
	        return;
	    }
	    System.out.print("Enter Experience ID to Delete: ");
	    try {
	        int delId = Integer.parseInt(scanner.nextLine());
	        if (experienceService.removeExperience(delId)) {
	            System.out.println(">> Record deleted.");
	        } else {
	            System.out.println(">> Error: Delete failed.");
	        }
	    } catch (NumberFormatException e) {
	        System.out.println(">> Invalid ID.");
	    }
	}

	private void handleJobSearch(int userId) {
	    System.out.println("\n--- JOB SEARCH ---");
	    System.out.print("Enter job title or keyword to search: ");
	    String keyword = scanner.nextLine();

	    List<Job> jobs = jobService.searchJobs(keyword);

	    if (jobs.isEmpty()) {
	        System.out.println("No jobs found matching that keyword.");
	    } else {
	        for (Job job : jobs) {
	            System.out.println("[" + job.getJobId() + "] " + job.getTitle());
	            System.out.println("    Location: " + job.getLocation() + " | Type: " + job.getJobType());
	            System.out.println("-----------------------------------");
	        }

	        System.out.print("Enter Job ID to apply (or 0 to go back): ");
	        int jobId = scanner.nextInt();
	        scanner.nextLine(); // Clear buffer

	        if (jobId != 0) {
	            System.out.print("Enter a short cover letter/note: ");
	            String coverLetter = scanner.nextLine();

	            // CRITICAL: Call the Service/DAO, not the Model dummy method
	            boolean success = applicationService.applyForJob(userId, jobId, coverLetter);
	            
	            if (success) {
	                System.out.println("✅ Application submitted successfully!");
	            } else {
	                System.out.println("❌ Failed to apply. You may have already applied for this job.");
	            }
	        }
	    }
	}
   private void handleViewApplications(int userId) {
	   Scanner sc = new Scanner(System.in);

	    while (true) {
    System.out.println("\n--- MY APPLICATIONS ---");
    
    // Use the correct method name defined in your Service
    List<JobApplication> apps = applicationService.getUserApplications(userId);

    // Final safety check for null
    if (apps == null || apps.isEmpty()) {
        System.out.println("You haven't applied for any jobs yet.");
        System.out.println("You haven't applied for any jobs yet.");
        System.out.println("[B] Back");
        String choice = sc.nextLine();
        if (choice.equalsIgnoreCase("B")) return;
    } else {
        System.out.printf("%-10s %-10s %-15s %-20s%n", "App ID", "Job ID", "Status", "Applied Date");
        System.out.println("----------------------------------------------------------------------");
        for (JobApplication app : apps) {
        System.out.printf("%-10d %-10d %-15s %-20s%n", 
                app.getApplicationId(), 
                app.getJobId(), 
                app.getStatus(), 
                app.getAppliedAt());
        }
        System.out.println("\nOptions:");
        System.out.println("[W] Withdraw Application");
        System.out.println("[D] Delete Application");
        System.out.println("[B] Back");

        System.out.print("Choose option: ");
        String option = sc.nextLine();

        switch (option.toUpperCase()) {
            case "W":
                handleWithdraw(sc);
                break;

            case "D":
                handleDelete(sc);
                break;

            case "B":
                return;

            default:
                System.out.println("Invalid option. Try again.");
        }
    }
    
}
}
   
        

	    private void handleDelete(Scanner sc) {
	        System.out.print("Enter Application ID to delete: ");
	        int appId = Integer.parseInt(sc.nextLine());

	        boolean success = applicationService.deleteApplication(appId);

	        if (success) {
	            System.out.println("Application deleted successfully.");
	        } else {
	            System.out.println("Failed to delete application.");
	        }
	    }


		private void handleWithdraw(Scanner sc) {
	        System.out.print("Enter Application ID to withdraw: ");
	        int appId = Integer.parseInt(sc.nextLine());

	        boolean success = applicationService.withdrawApplication(appId);

	        if (success) {
	            System.out.println("Application withdrawn successfully.");
	        } else {
	            System.out.println("Failed to withdraw application.");
	        }
	    }


   private void handleViewNotifications(int userId) {
	    NotificationService notificationService = new NotificationService();
	    List<Notification> notifications = notificationService.fetchUserNotifications(userId);

	    System.out.println("\n--- 🔔 YOUR NOTIFICATIONS ---");
	    if (notifications.isEmpty()) {
	        System.out.println("You have no notifications.");
	        return;
	    }

	    // Header for the list
	    System.out.printf("%-5s | %-10s | %-40s | %-20s\n", "ID", "Status", "Message", "Received At");
	    System.out.println("-----------------------------------------------------------------------------------------");

	    for (Notification n : notifications) {
	        String status = n.isRead() ? "[READ]" : "[NEW!]";
	        System.out.printf("%-5d | %-10s | %-40s | %-20s\n", 
	            n.getNotificationId(), 
	            status, 
	            n.getMessage(), 
	            n.getCreatedAt());
	    }

	    System.out.print("\nEnter Notification ID to mark as read (or 0 to go back): ");
	    try {
	        int notifId = Integer.parseInt(scanner.nextLine());
	        if (notifId != 0) {
	            boolean success = notificationService.markNotificationRead(notifId);
	            if (success) {
	                System.out.println(" Notification marked as read.");
	            } else {
	                System.out.println(" Notification ID not found.");
	            }
	        }
	    } catch (NumberFormatException e) {
	        System.out.println("Invalid input. Returning to menu.");
	    }
   }
}
// Inside your JobSeekerView or similar dashboard class
