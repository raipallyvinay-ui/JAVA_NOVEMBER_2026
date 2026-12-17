package week4;
//class grandfather{
//    int height(){
//        return 500;
//    }
//}
//class father extends grandfather{

//}
class father{
    String name(){
        return "vinay";
    }
}
class son1 extends father{

}
class son2 extends father{

}
public class inheritance {
    static void main(String[] args) {
        son1 obj = new son1();
        System.out.println(obj.name());
    }
}

