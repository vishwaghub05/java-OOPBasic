package OOPBasic.OtherOOP;

public class ThisExample {
    private static int count;
    public ThisExample increment(){
        count++;
        return this;
    }
    public static void showCount(){
        System.out.println(count);
    }
    public static void main(String[] args) {
        new ThisExample().increment().increment();
        showCount();
    }
}
