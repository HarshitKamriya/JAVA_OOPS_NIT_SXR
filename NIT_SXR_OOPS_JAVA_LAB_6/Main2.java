//Illustrate how inner class can be used with abstract class
// Outer abstract class
abstract class Outer {
    abstract void outerMethod();
    abstract class Inner {
        abstract void innerMethod();
    }
}
class Concrete extends Outer {
    @Override
    void outerMethod() {
        System.out.println("Outer method implementation.");
    }
    class InnerClass extends Inner {
        @Override
        void innerMethod() {
            System.out.println("Inner method implementation.");
        }
    }
}
public class Main2 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Concrete obj = new Concrete();
        obj.outerMethod(); 
        Concrete.InnerClass innerObj = obj.new InnerClass();
        innerObj.innerMethod(); 
    }
}
