package week4;
class GoogleAccount {
    int id;
    String pwd;

    public int getId() {
        return id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount(166,"1234");
        System.out.println(obj.getId());

        obj.setPwd("4567");
        System.out.println(obj.pwd);

    }
}
