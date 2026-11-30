package Practice.PreDefineInterface.Supplier;

import java.util.function.Supplier;

import FunctionalInterface.PassStudentArray.Student;


public class ReturnStudentDetails {
	public static void main(String[] args) {
		Supplier<Student> s = ()->{
			return new Student(40, 1, "Dhiraj");
		};
		
		Student stu = s.get();
		System.out.println(stu);
	}
}
