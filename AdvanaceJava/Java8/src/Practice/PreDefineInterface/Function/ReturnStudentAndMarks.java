package Practice.PreDefineInterface.Function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import FunctionalInterface.PassStudentArray.Student;

public class ReturnStudentAndMarks {
	public static void main(String[] args) {
		Function<Student, String> stu = student-> "Student " + student.getStudentName() + " scored " + student.getMarks() + ".";
		
		
		List<Student> students = new ArrayList<>(Arrays.asList(
				new Student(10,1,"Dhiraj"),
				new Student(12,2,"Jay"),
				new Student(14,3,"Adesh"),
				new Student(16,4,"Suyash"),
				new Student(18,6,"Vedant")
				));
		
		for(Student student:students) {
			String message = stu.apply(student);
			System.out.println(message);
		}
	}
}
