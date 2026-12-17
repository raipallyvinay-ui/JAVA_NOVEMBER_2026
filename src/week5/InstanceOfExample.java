package week5;

class ammamma{

}

class amma extends ammamma{

}

class son extends amma{

}
public class InstanceOfExample {
    public static void main(String[] args) {

        son obj = new son();

        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammamma);
        System.out.println(obj instanceof amma);

        ammamma obj1 = new amma();

        System.out.println();

        System.out.println(obj1 instanceof son);
        System.out.println(obj1 instanceof ammamma);
        System.out.println(obj1 instanceof amma);

    }
}
/*
instance is an operator used to check whether an object belongs to a particular class, subclass, or implement a
particular interface.

instance checks the actual object type,
not just the reference variable type.
 */