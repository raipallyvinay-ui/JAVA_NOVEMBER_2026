package week4;
class sunny{
    int height(){
        return 510;
    }
}
class joel extends sunny{
    int height(){
        return 6;
    }
}
public class InheritanceEx {
    static void main(String[] args) {

        joel obj = new joel();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods form 1 class to
another class

total 5

single
multilevel
hierarchial

java doesnt support multiple & hybrid
 */
