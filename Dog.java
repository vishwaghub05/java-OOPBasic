package OOPBasic.OtherOOP;
import OOPBasic.Access.Pets;

public class Dog extends Pets{
    public void showeating(){
        eat();
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.showeating();
        d.eat();
    }
}
