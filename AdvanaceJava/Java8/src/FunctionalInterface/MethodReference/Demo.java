package FunctionalInterface.MethodReference;

public class Demo {

    public Demo() {
        System.out.println("Dhiraj");
    }

    void fun(){
        System.out.println("This is a Instance Method");
    }
    
    static void print(){
        System.out.println("This is a Static Method");
    }

    public static void main(String[] args) {
        //Why we use Method/Constructor ref
        // -to use already written method by developer to give the body to our method like our abstract method.

        //Without Parameter

        //We dont write like this d.fun()
        //We use :: instead of . and we use only method name like fun instead of fun().
        //like d::fun

        //1) We just need to create a Object and we refer the instance method to the abstarct method body
        // Demo d = new Demo();
        // Test t = d::fun;
        // t.add();l

        //2) We can directly create a new object also and refer to the interface method body
        // Test t = new Demo()::fun;
        // t.add();

        //3) We can refer the static method also. because of static method we dont need to create its object.
        // Test t = Demo::print;
        // t.add();

        //4) we can refer Constructor to the abstract body
        //When we want to pass constructor at that time we directly write like this className/constructorName::new
        // Test t = Demo::new;
        // t.add();


     
  

        // Test t = new Demo()::fun;
        // t.add();

        Test t = Demo::print;
        t.add();
    }
    
}
