package com.tap.uday;

import java.util.ArrayList;
import java.util.Scanner;
public class StudentService 
{
	ArrayList<Student> students = new ArrayList();
	Scanner sc=new Scanner(System.in);
	public void addStudent()
	{
		System.out.println("Enter the ID: ");
		int id=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the Name: ");
		String name=sc.nextLine();
		
		System.out.println("Enter the Age: ");
		int age=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the Course");
		String course=sc.nextLine();
		
		Student student = new Student(id, name, age, course);
		students.add(student);
		System.out.println("Student added successfully");		
	}
	
	public void displayStudent()
	{
		if(students.isEmpty())
		{
			System.out.println("No students Found");
			return;
		}
		for(Student s:students)
		{
			System.out.println("----------------------");
			System.out.println(s);
		}
	}
	public void searchStudent()
	{
		System.out.println("Enter the ID: ");
		int id=sc.nextInt();
		boolean found=false;
		for(Student s:students)
		{
			if(s.getId()==id)
			{
				System.out.println(s);
				found=true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("Students Not found");
		}
	}
	
	public void updateStudent()
	{
		System.out.println("Enter the Student ID: ");
		int id=sc.nextInt();
		sc.nextLine();
		boolean found=false;
		for(Student s:students)
		{
			if(s.getId()==id)
			{
				System.out.println("Enter the New Name: ");
				s.setName(sc.nextLine());
				
				System.out.println("Enter the New Age: ");
				s.setAge(sc.nextInt());
				sc.nextLine();
				
				System.out.println("Enter the New Course");
				s.setCourse(sc.nextLine());
				
				System.out.println("Student updated Successfully");
				found=true;
				break;
				
			}
		}
		if(!found)
		{
			System.out.println("Student Not found");
		}
	}
	
	public void deleteStudent()
	{
		System.out.println("Enter the Student Id: ");
		int id=sc.nextInt();
		Student removeStudent=null;
		for(Student s:students)
		{
			if(s.getId()==id)
			{
				removeStudent=s;
				break;
			}
		}
		if(removeStudent!=null)
		{
			students.remove(removeStudent);
			System.out.println("Student deleted successfully");
		}
		else
		{
			System.out.println("Student Not found");
		}
	}
	
	
	

}
