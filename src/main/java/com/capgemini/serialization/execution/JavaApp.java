package com.capgemini.serialization.execution;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.capgemini.serialization.entity.Project;
import com.capgemini.serialization.entity.Student;
import com.capgemini.serialization.filehandler.FileHandler;

public class JavaApp {
	public static void execution() {
		Project project1 = new Project(1, "Flight Reservation System", "Java AI Base Web App");
		Project project2 = new Project(2, "Train Reservation System", "C# AI Base Web App");
		Project project3 = new Project(3, "Bus Reservation System", "C AI Base Web App");
		
		List<Project> projects = new ArrayList<Project>();
		projects.add(project1);
		projects.add(project2);
		projects.add(project3);
		
		Student student1 = new Student(1, "Raja", "raja@gmail.com", 9876543210L, projects);
		Student student2 = new Student(2, "Rani", "rani@gmail.com", 9876543211L, projects);
		Student student3 = new Student(3, "Kranti", "kranti@gmail.com", 9876543212L, projects);
		
		List<Student> students = new ArrayList<Student>();
		students.add(student1);
		students.add(student2);
		students.add(student3);
		
		try {
			FileHandler.createTheFile();
			FileHandler.serialization(students);
			FileHandler.deserialization();
			FileHandler.deleteTheFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}