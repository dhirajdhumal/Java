package StreamAPIs;

import java.util.Arrays;
import java.util.List;

import com.dhiraj.main.UserMain;

import FunctionalInterface.PrintArrayList.Employee;

public class Demo2 {
    public static void main(String[] args) {
        //Terminal methods - forEach(),collect(),count(),distinct(),anyMatch(),allMatch()

        //2)collect(Collectors.toSet())
        // List<String> backend = Arrays.asList("Dhiraj", "Jay", "Adesh", "Dhiraj", "Suyash", "Vedant");
        // Set<String> collect = backend.stream().collect(Collectors.toSet());
        // collect.forEach(i->System.out.println(i));

        //2)collect(Collectors.toList())
        // List<String> backend = Arrays.asList("Dhiraj", "Jay", "Adesh", "Dhiraj", "Suyash", "Vedant");
        // List<String> collect = backend.stream().collect(Collectors.toList());
        // collect.forEach(i->System.out.println(i));

        //3)count()
        // List<String> backend = Arrays.asList("Dhiraj", "Jay", "Adesh", "Dhiraj", "Suyash", "Vedant");
        // long count  = backend.stream().count();
        // System.out.println(count);

        //4)distinct()
        // List<String> backend = Arrays.asList("Dhiraj", "Jay", "Adesh", "Dhiraj", "Suyash", "Vedant");
        // long count = backend.stream().distinct().count();
        // System.out.println(count);

        Employee e1 = new Employee(21, "Dhiraj", 23);
        Employee e2 = new Employee(22, "Jay", 28);
        Employee e3 = new Employee(23, "Adesh", 90);
        Employee e4 = new Employee(24, "Suyash", 78);
        Employee e5 = new Employee(25, "Vedant", 35);

        List<Employee> emp = Arrays.asList(e1,e2,e3,e4,e5);
        boolean anyMatch = emp.stream().anyMatch(i->i.getMarks() < 22);
        System.out.println("Marks of any Student: " + anyMatch);

        boolean allMatch = emp.stream().allMatch(i->i.getMarks()>22);
        System.out.println("Marks of all Student: " + allMatch);

        boolean noneMatch = emp.stream().noneMatch(i->i.getName().equals("Mayur"));
        System.out.println("Mayur is there: " + noneMatch);
        
        UserMain u = new UserMain();
        int ans = u.id(2);
        System.out.println(ans);
    }
}
