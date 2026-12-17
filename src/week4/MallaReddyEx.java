package week4;
class MallaReddy{
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MallaReddy(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
public class MallaReddyEx {
    static void main(String[] args) {
        MallaReddy obj = new MallaReddy(166,"vinay");
        System.out.println(obj.getId());

    }
}
