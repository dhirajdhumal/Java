package FunctionalInterface.MethodReference;

public class Demo4 {
    static int now(){
        return 100;
    }

    public static void main(String[] args) {
        
        Test4 t = Demo4::now;
        int x = t.add();
        System.out.println(x);
    }
}
