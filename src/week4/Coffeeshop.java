package week4;

class coffeee{
    String branchname2;
    int pricepercup2;
    int cupsold2;
    int employee2;

    public coffeee(String branchname2, int pricepercup2, int cupsold2, int employee2) {
        this.branchname2 = branchname2;
        this.pricepercup2 = pricepercup2;
        this.cupsold2 = cupsold2;
        this.employee2 = employee2;
    }
//    void display(){
//        System.out.println(branchname2);
}


public class Coffeeshop {
    public static void main(String[] args) {
        coffeee obj =  new coffeee("Begumpet",10,20,2);
        System.out.println(obj.branchname2);;
    }
}
