package Practice.PreDefineInterface.Function;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.ArrayList;

import FunctionalInterface.PassStudentArray.Student;

public class ReturnStudentNames {
	public static void main(String[] args) {

		Function<Student, String> s = (stu)->{
			return stu.getStudentName();
		};
		
		List<Student> students = new ArrayList<>(Arrays.asList(
				new Student(10,1,"Dhiraj"),
				new Student(12,2,"Jay"),
				new Student(14,3,"Adesh"),
				new Student(16,4,"Suyash"),
				new Student(18,6,"Vedant")
				));
		
		for(Student stu:students) {
			String studentName = s.apply(stu);
			System.out.println(studentName);
		}
		
		

	}
}
