package week6;
abstract class vijayshanker{
    abstract void helicoptershot();
    void flick(){
        System.out.println("i know flick");
    }
}
class Dhoni extends vijayshanker{

    @Override
    void helicoptershot() {
        System.out.println("i know helicoptershot");
    }
}
public class CricketExample {
    static void main(String[] args) {
        vijayshanker obj = new Dhoni();
        obj.helicoptershot();
        obj.flick();
    }
}
