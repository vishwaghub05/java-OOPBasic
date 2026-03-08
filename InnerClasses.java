package OOPBasic.OtherOOP;

public class InnerClasses {
    static class Test{
        static String name;
        Test(String name){
            Test.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        Test.name = "Vishwa";
        Test.name = "Dhoni";
        System.out.println(Test.name);
    }
}
