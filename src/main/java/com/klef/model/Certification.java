//package com.klef.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//
//@Entity
//public class Certification {
//	@Id
//	private int id;
//	private String category;
//	private String company;
//	private String title;
//	private String foundation;
//	private String examtype;
//	private String certificateid;
//	private String issueddate;
//	private String expirydate;
//	private String certificateurl;
//	private String status;
//	
//	private Student student;
//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
//	public String getCategory() {
//		return category;
//	}
//	public void setCategory(String category) {
//		this.category = category;
//	}
//	public String getCompany() {
//		return company;
//	}
//	public void setCompany(String company) {
//		this.company = company;
//	}
//	public String getTitle() {
//		return title;
//	}
//	public void setTitle(String title) {
//		this.title = title;
//	}
//	public String getFoundation() {
//		return foundation;
//	}
//	public void setFoundation(String foundation) {
//		this.foundation = foundation;
//	}
//	public String getExamtype() {
//		return examtype;
//	}
//	public void setExamtype(String examtype) {
//		this.examtype = examtype;
//	}
//	public String getCertificateid() {
//		return certificateid;
//	}
//	public void setCertificateid(String certificateid) {
//		this.certificateid = certificateid;
//	}
//	public String getIssueddate() {
//		return issueddate;
//	}
//	public void setIssueddate(String issueddate) {
//		this.issueddate = issueddate;
//	}
//	public String getExpirydate() {
//		return expirydate;
//	}
//	public void setExpirydate(String expirydate) {
//		this.expirydate = expirydate;
//	}
//	public String getCertificateurl() {
//		return certificateurl;
//	}
//	public void setCertificateurl(String certificateurl) {
//		this.certificateurl = certificateurl;
//	}
//	public String getStatus() {
//		return status;
//	}
//	public void setStatus(String status) {
//		this.status = status;
//	}
//	public Student getStudent() {
//		return student;
//	}
//	public void setStudent(Student student) {
//		this.student = student;
//	}
//	@Override
//	public String toString() {
//		return "Certification [id=" + id + ", category=" + category + ", company=" + company + ", title=" + title
//				+ ", foundation=" + foundation + ", examtype=" + examtype + ", certificateid=" + certificateid
//				+ ", issueddate=" + issueddate + ", expirydate=" + expirydate + ", certificateurl=" + certificateurl
//				+ ", status=" + status + ", student=" + student + "]";
//	}
//}
