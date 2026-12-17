package week5;
class TejaDad{
    void laddu(){
        System.out.println("teja dad won the laddu and the trophy");
    }
}
class Teja extends TejaDad{
    void laddu(){
        System.out.println("teja won the laddu and the trophy");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }
}
public class RuntimePolymorphismEx {
    public static void main(String[] args){
//        TejaDad obj1  = new TejaDad();
//        Teja obj2= new Teja();

        TejaDad obj = new Teja();
        Teja obj3 = new Teja();
        obj.laddu();
        obj3.jumka();
    }
}
/*
TejaDad obj = new Teja();
reference       actual object
 */