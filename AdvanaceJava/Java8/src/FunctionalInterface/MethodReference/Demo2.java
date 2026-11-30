package FunctionalInterface.MethodReference;

public class Demo2 {

    // public Demo2(int d) {
    //     System.out.println(d);
    // }

    // void add(int a){
    //     System.out.println(a*a);
    // }

    // static void subtract(int c){
    //     System.out.println(c-c);
    // }
    public static void main(String[] args) {
        //With Parameter - if abstract method accepts parameter then and then only we can pass parameters.
        // Both Methods Parameters Should same either one type or two types.

        // 1)instance method with parameter
        // Test2 t = new Demo2()::add;
        // t.add(7);

        // 2)static method with parameter
        // Test2 t = Demo2::subtract;
        // t.add(9);

        // 3)Constructor with parameter
        // Test2 t = Demo2::new;
        // t.add(300);
    }
}
