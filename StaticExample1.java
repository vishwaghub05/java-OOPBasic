package OOPBasic.OtherOOP;

public class StaticExample1 {
    public static void main(String[] args) {
        StaticExample1 obj = new StaticExample1();
        obj.fun1();
        fun();
    }
    void fun1(){
        greeting();
    }
    static void fun(){
        //greeting();
        StaticExample1 obj = new StaticExample1();
        obj.greeting();
    }
    void greeting(){
        System.out.println("hello");
    }
}
