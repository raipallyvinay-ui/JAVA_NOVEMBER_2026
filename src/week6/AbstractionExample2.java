package week6;
abstract class shape{
    abstract void area();
}
class rectangle extends shape{

    @Override
    void area() {
        System.out.println(10 * 20);
    }
}
class square extends shape{

    @Override
    void area() {
        System.out.println(10 * 10);
    }
}
public class AbstractionExample2 {
    static void main(String[] args) {
        shape obj = new rectangle();
        shape obj2 = new square();

        obj.area();
        obj2.area();
    }
}
