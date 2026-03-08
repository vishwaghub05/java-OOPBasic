package OOPBasic.OtherOOP;

public class StaticExample {
    static int a = 4;
    static int b;
    static {
        System.out.println("This is static block");
        b= a*5;
    }

    public static void main(String[] args) {
        System.out.println(a+" "+b);
        b+=4;
        System.out.println(a+" "+b);
    }
}
