package com.example.RevHireproject.models;
import java.sql.Timestamp;
import java.util.List;

	public class JobApplication {

	    private int applicationId;
	    private int jobId;
	    private int userId;
	    private String status;
	    private String coverLetter;
	    private String withdrawalReason;
	    private String employerComments;
	    private Timestamp appliedAt;
	    private int experience;
	    private String education;

		public int getApplicationId() {
			return applicationId;
		}
		public void setApplicationId(int applicationId) {
			this.applicationId = applicationId;
		}
		public int getJobId() {
			return jobId;
		}
		public void setJobId(int jobId) {
			this.jobId = jobId;
		}
		public int getUserId() {
			return userId;
		}
		public void setUserId(int userId) {
			this.userId = userId;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getCoverLetter() {
			return coverLetter;
		}
		public void setCoverLetter(String coverLetter) {
			this.coverLetter = coverLetter;
		}
		public String getWithdrawalReason() {
			return withdrawalReason;
		}
		public void setWithdrawalReason(String withdrawalReason) {
			this.withdrawalReason = withdrawalReason;
		}
		public String getEmployerComments() {
			return employerComments;
		}
		public void setEmployerComments(String employerComments) {
			this.employerComments = employerComments;
		}
		public Timestamp getAppliedAt() {
			return appliedAt;
		}
		public void setAppliedAt(Timestamp appliedAt) {
			this.appliedAt = appliedAt;
		}
		public List<JobApplication> getApplicationsByUserId(int userId2) {
			// TODO Auto-generated method stub
			return null;
		}
		public boolean applyForJob(int userId2, int jobId2) {
			// TODO Auto-generated method stub
			return false;
		}
		public Object getCompanyName() {
			// TODO Auto-generated method stub
			return null;
		}
		public void setExperience(int  experience) {
			// TODO Auto-generated method stub
			this.experience = experience;
		}
		public void setEducation(String education) {
			// TODO Auto-generated method stub
			this.education = education;
		}
		public int  getExperience() {
			// TODO Auto-generated method stub
			return experience;
			
		}
		public String getEducation() {
			// TODO Auto-generated method stub
			return  education;
		}

	    // getters and setters
	}

    