package com;



import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		ArrayList<StudentGradeTracker> list=new ArrayList<StudentGradeTracker>();
		 ArrayList<Double> list2=new ArrayList<Double>();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the no.of students you want to enter=");
		int num=sc.nextInt();
		
		for(int i=0;i<num;i++) {
		
			System.out.println("Enter the StudentId"+(i+1)+"=");
			int studentId=sc.nextInt();
			
		System.out.println("Enter student name"+(i+1)+"=");
		String name=sc.next();
		
		System.out.println("Enter student marks"+(i+1)+"=");
		double marks=sc.nextDouble();
		
		
			list.add(new StudentGradeTracker(studentId,name,marks));
			list2.add(marks);
		}
		for(StudentGradeTracker imp:list) {
		System.out.println(list);
		
		}
		 
		 double total=0.0;
		 
		 for(Double mark:list2) {
			 total+=mark;
		 }
			System.out.println("Average="+(total)/2);
			 
		System.out.println(	"Highest="+ Collections.max(list2));
		System.out.println(	 "lowest="+Collections.min(list2));
		 
		
	}
}
