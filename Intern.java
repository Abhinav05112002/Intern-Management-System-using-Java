package com.yash.model;

import java.sql.Date;

public class Intern {
	private String email;
	private String name;
	private Long phoneNo;
	private String UGPGcourse;
	private String currentsem;
	private int yearofpassing;
	private String coursename;
	private String branch;
	private String college;
	private String collegelocation;
	private String techinternship;	
	private String knowntech;
	private String referral;
	private String nameofperson;
	private int duration;
	private Date startingdate;
	
	@Override
	public String toString() {
		return "Intern [email=" + email + ", name=" + name + ", phoneNo=" + phoneNo + ", UGPGcourse=" + UGPGcourse
				+ ", currentsem=" + currentsem + ", yearofpassing=" + yearofpassing + ", coursename=" + coursename
				+ ", branch=" + branch + ", college=" + college + ", collegelocation=" + collegelocation
				+ ", techinternship=" + techinternship + ", knowntech=" + knowntech + ", referral=" + referral
				+ ", nameofperson=" + nameofperson + ", duration=" + duration + ", startingdate=" + startingdate + "]";
	}
	
	
	public Intern() {
		super();
	}
	
	
	public Intern(String email, String name, Long phoneNo, String uGPGcourse, String currentsem, int yearofpassing,
			String coursename, String branch, String college, String collegelocation, String techinternship,
			String knowntech, String referral, String nameofperson, int duration,Date startingdate) {
		super();
		this.email = email;
		this.name = name;
		this.phoneNo = phoneNo;
		this.UGPGcourse = uGPGcourse;
		this.currentsem = currentsem;
		this.yearofpassing = yearofpassing;
		this.coursename = coursename;
		this.branch = branch;
		this.college = college;
		this.collegelocation = collegelocation;
		this.techinternship = techinternship;
		this.knowntech = knowntech;
		this.referral = referral;
		this.nameofperson = nameofperson;
		this.duration = duration;
		this.startingdate = startingdate;
	}
	
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public Long getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(Long phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getUGPGcourse() {
		return UGPGcourse;
	}
	public void setUGPGcourse(String UGPGcourse) {
		this.UGPGcourse = UGPGcourse;
	}
	public String getCurrentsem() {
		return currentsem;
	}
	public void setCurrentsem(String currentsem) {
		this.currentsem = currentsem;
	}

	public String getCoursename() {
		return coursename;
	}
	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public String getCollegelocation() {
		return collegelocation;
	}
	public void setCollegelocation(String collegelocation) {
		this.collegelocation = collegelocation;
	}
	public String getTechinternship() {
		return techinternship;
	}
	public void setTechinternship(String techinternship) {
		this.techinternship = techinternship;
	}
	public String getKnowntech() {
		return knowntech;
	}
	public void setKnowntech(String knowntech) {
		this.knowntech = knowntech;
	}
	public String getReferral() {
		return referral;
	}
	public void setReferral(String referral) {
		this.referral = referral;
	}
	public String getNameofperson() {
		return nameofperson;
	}
	public void setNameofperson(String nameofperson) {
		this.nameofperson = nameofperson;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public int getYearofpassing() {
		return yearofpassing;
	}
	public void setYearofpassing(int yearofpassing) {
		this.yearofpassing = yearofpassing;
	}
	public Date getStartingdate() {
		return startingdate;
	}
	public void setStartingdate(Date startingdate) {
		this.startingdate = startingdate;
	}
	
			
}
	
