package week4;

import java.sql.SQLOutput;

class Tea{
    String branchname2;
    int pricepercup2;
    int cupsold2;
    int employee2;

    public Tea(String branchname2, int pricepercup2, int cupsold2, int employee2) {
        this.branchname2 = branchname2;
        this.pricepercup2 = pricepercup2;
        this.cupsold2 = cupsold2;
        this.employee2 = employee2;
    }
    void display(){
        System.out.println(branchname2);
        System.out.println(pricepercup2);
        System.out.println(cupsold2);
        System.out.println(employee2);
    }
}


public class TeaShop {
    public static void main(String[] args) {
        Tea obj = new Tea("lingampally", 20, 50, 10);
//        System.out.println(obj.branchname2);
        obj.display();

    }

}

//            String branchname = "begumpet";
//            int pricepercup = 10;
//            int cupsold = 20;
//            int employee = 2;
//        System.out.println(branchname);
//        System.out.println(pricepercup);
//        System.out.println(cupsold);
//        System.out.println(employee);

//        String branchname1 = "S.R nagar";
//        int pricepercup1 = 15;
//        int cupsold1 = 30;
//        int employee1 = 5;
//        System.out.println(branchname1);
//        System.out.println(pricepercup1);
//        System.out.println(cupsold1);
//        System.out.println(employee1);






