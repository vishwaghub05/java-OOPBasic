package OOPBasic.OtherOOP;

public class SE2 {
    int age;
    String name;
    int salary;
    boolean married;
    static long population;
    SE2(int age,String name,int salary,boolean married){
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.married = married;
        population+=1;
    }
}


