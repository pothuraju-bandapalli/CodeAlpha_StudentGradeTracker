package com;

public class StudentGradeTracker {

	private int studentId;
	
	private String studentName;
	
	private double marks;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	public StudentGradeTracker(int studentId, String studentName, double marks) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "StudentGradeTracker [studentId=" + studentId + ", studentName=" + studentName + ", marks=" + marks
				+ "]";
	}
	 
	public StudentGradeTracker() {
		
	}
}
