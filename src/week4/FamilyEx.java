package week4;
class grandmother {
    void chubby(){
        System.out.println("chubbiness");
    }
}
class mother extends grandmother{

}
class son extends mother{

    void chubby(){
        System.out.println("morase chubbiness");
    }
}
public class FamilyEx {
    static void main(String[] args) {

        son obj = new son();
        obj.chubby();
    }
}
