package FunctionalInterface.MethodReference;

public class Demo3 {
    int fun(){
        return 542;
    }
    public static void main(String[] args) {
        // Methods with return type
        //Both Methods return type must be same.

        Test3 t = new Demo3()::fun;
        int x = t.add();
        System.out.println(x);
    }
}
