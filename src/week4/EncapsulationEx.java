package week4;
class student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }

    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class EncapsulationEx {
    static void main(String[] args) {
        student obj = new student();
        obj.setSid(-101);
        obj.setSname("vinay kumar");

        System.out.println(obj.sid);
        System.out.println(obj.sname);

    }
}
/*
Encapsulation

binding data & method together in an single entity
(to protect data through methods)

keep the variable private,
access variables through methods
 */