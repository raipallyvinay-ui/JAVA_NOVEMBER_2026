package WEEK2;

class vishwa {
    vishwa(){
        System.out.println("hello everyone");
    }
    int students;
    int teachers;

    void teaching(){
        System.out.println(teachers);

    }
}
public class mallaReddyExample {
   public static void main(String[] args) {
       vishwa college = new vishwa();
       college.teachers = 143;
       college.teaching();

    }
}
