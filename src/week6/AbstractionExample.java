package week6;
//abstract method
//concrete method(implementation)
abstract class varun {
    abstract void carEngine();

    void brake(){
        System.out.println("i know brakes");
    }
}
class basvaraj extends varun {
//    abstract void tyre();
    @Override
    void carEngine() {
        System.out.println("BMW Car Engine");
    }
}
public class AbstractionExample {
    static void main(String[] args) {
        varun obj = new basvaraj();
        obj.carEngine();
        obj.brake();
    }
}
/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */
