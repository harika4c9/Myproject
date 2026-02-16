package com.example.RevHireproject.models;


public class Education {

    private int educationId;
    private int resumeId;
    private String degree;
    private String institution;
    private int startYear;
    private int endYear;
    private int userId;
	public int getEducationId() {
		return educationId;
	}
	public void setEducationId(int educationId) {
		this.educationId = educationId;
	}
	public int getResumeId() {
		return resumeId;
	}
	public void setResumeId(int resumeId) {
		this.resumeId = resumeId;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getInstitution() {
		return institution;
	}
	public void setInstitution(String institution) {
		this.institution = institution;
	}
	public int getStartYear() {
		return startYear;
	}
	public void setStartYear(int startYear) {
		this.startYear = startYear;
	}
	public int getEndYear() {
		return endYear;
	}
	public void setEndYear(int endYear) {
		this.endYear = endYear;
	}
	public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    // getters and setters
	public int getGraduationYear() {
		// TODO Auto-generated method stub
		return 0;
	}
	public String getFieldOfStudy() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setFieldOfStudy(String string) {
		// TODO Auto-generated method stub
		
	}
	public void setGraduationYear(int int1) {
		// TODO Auto-generated method stub
		
	}
}
