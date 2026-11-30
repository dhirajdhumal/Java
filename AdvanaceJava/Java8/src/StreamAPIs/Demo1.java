package StreamAPIs;

public class Demo1 {
    public static void main(String[] args) {
        //Intermediate Operations - filter(), map(), flatMap()
        
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 56, 7, 8, 9, 88, 5);
        // Stream<Integer> stream = numbers.stream();
        // 1. filter() method - it takes Predicates Abstract method body
        // Stream<Integer> filter = stream.filter(i -> i % 2 == 0);
        // filter.forEach(i -> System.out.println(i));

        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 56, 7, 8, 9, 88, 5);
        // numbers.stream().filter(i-> i%2==0).forEach(i->System.out.println(i)); // this is the shortcut method to call

        // String[] names = {"Dhiraj", "Jay", "Adesh"};
        // List<String> list = Arrays.asList(names);
        // list.stream().filter(name->name.contains("a")).forEach(name->System.out.println(name));

        // List<Student> students = Arrays.asList(new Student(12, 1, "Dhiraj"), new Student(54, 2, "Jay"));
        // students.stream().filter(y->y.getMarks()>50).forEach(i->System.out.println(i.getStudentName()));

        // List<Student> students = Arrays.asList(new Student(12, 1, "Dhiraj"), new Student(54, 2, "Jay"));
        // students.stream().map(y->y.getStudentName()).forEach(i->System.out.println(i));

        // List<Integer> numbers = Arrays.asList(10,20,30,52,03);
        // numbers.stream().map(i->i*3).forEach(i->System.out.println(i));

        // List<Student> students = Arrays.asList(new Student(12, 1, "Dhiraj"), new Student(54, 2, "Jay"));
        // students.stream().filter(i->i.getMarks()>35).map(y->y.getStudentName().toUpperCase()).forEach(i->System.out.println(i));

        // List<String> backend = Arrays.asList("Core Java", "Advanced Java", "Spring Boot");
        // List<String> frontend = Arrays.asList("HTML", "CSS", "JavaScript");
        // List<String> db = Arrays.asList("SQL", "MySQL", "MongoDB");
        // List<List<String>> asList = Arrays.asList(backend,frontend,db);
        // asList.stream().flatMap(e->e.stream()).map(a->a + ": " + a.length()).forEach(i->System.out.println(i));

    }

}
