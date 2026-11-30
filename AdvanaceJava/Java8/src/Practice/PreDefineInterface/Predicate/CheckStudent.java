package Practice.PreDefineInterface.Predicate;

import java.util.Arrays;
import java.util.function.Predicate;

import FunctionalInterface.PassStudentArray.Student;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class CheckStudent {
    public static void main(String[] args) {
        Predicate<Student> stu = (student)->{
            return student.getMarks()>35;   
        };
        
        List<Student> students = Arrays.asList(
            new Student(35, 1, "Dhiraj"),
            new Student(88, 2, "Jay"),
            new Student(21, 3, "Aakash"),
            new Student(57, 3, "Suyash"),
            new Student(32, 5, "Vedant")
        );
    
        for(Student s:students){
            boolean ans = stu.test(s);
            if(ans){
                System.out.println(s.getStudentName() + ": Pass");
            }else{
            System.out.println(s.getStudentName()+ ": Fail");
            }
        }

    }
}
