package StreamAPIs;

public class Demo {
    public static void main(String[] args) {
        //1)Stream.of()  - Method
        // Integer Type Stream
        // Stream<Integer> stream = Stream.of(1,2,3,5,6,8);
        // stream.forEach(i->System.out.println(i));

        // List Type Stream
        // List<Integer> list = Arrays.asList(1,2,3,45,6,8);
        // Stream<List<Integer>> stream = Stream.of(list);
        // stream.forEach(i->System.out.println(i));

        // Array Stream
        // String[] str = {"Dhiraj", "Jay", "Adesh"};
        // Stream<String> stream = Stream.of(str);
        // stream.forEach(x->System.out.println(x.toUpperCase()));

        //2)stream() - Method
        // List<Integer> list = Arrays.asList(1,2,3,45,6,8);
        // list.stream().forEach(i->System.out.println(i));  // this is the shortcut method to call 
        
        //Array we need to convert it into list first then we can use it otherwise we cant.
        // String[] str = {"Dhiraj", "Jay", "Adesh"};
        // List<String> list =  Arrays.asList(str);
        // list.stream().forEach(i->System.out.println(i));
    }
}
