package com.capgemini.serialization.filehandler;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.capgemini.serialization.entity.Project;
import com.capgemini.serialization.entity.Student;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;

public class FileHandler {
	private static final String PATH = "src/main/resources/Student.json";
	private static final File FILE = new File(PATH);
	private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
	public static void createTheFile() throws IOException {
		if(FILE.createNewFile()) {
			System.out.println("JSON File Created Successfully!");
		}
		else {
			System.out.println("JSON File Already Exists!");
		}
	}
	
	public static void serialization(List<Student> student) throws StreamWriteException, DatabindException, IOException {
		OBJECT_MAPPER.writeValue(FILE, student);
		System.out.println("Serialization Done Successfully!");
	}
	
	public static void deserialization() throws StreamReadException, DatabindException, IOException {
		Student[] students = OBJECT_MAPPER.readValue(FILE, Student[].class);
		for (Student student : students) {
			System.out.println(student);
			List<Project> projects = student.getProject();
			for (Project project : projects) {
				System.out.println(project);
			}
		}
		System.out.println("Deserialization Done Successfully!");
	}
	
	public static void deleteTheFile() {
		if(FILE.delete()) {
			System.out.println("JSON File Deleted Successfully!");
		}
		else {
			System.out.println("JSON File Doesn't Exists!");
		}
	}
}