abstract class AbstractBase {
    int y;
    AbstractBase(int y) {
        this.y = y;
        System.out.println(y);
        System.out.println("AbstractBase Constructor called");
    }
    abstract void display();
}
class name2 extends AbstractBase {
    int x;
    name2(int x) {
        this.x = x;
        System.out.println(x);
        System.out.println("name2 Constructor called");
    }
    void display() {
        
        System.out.println("Implementation of abstract method in name2 class");
    }
}
public class Abstract {
    public static void main(String[] args) {
        AbstractBase ab = new name2(4);
    }
}
