package week4;

class student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class EncapsilstionEx {
    public static void main(String[] args) {

        student obj = new student();
        obj.sid = 101;
        obj.sname = "teja";
        System.out.println(obj.sid);
        System.out.println(obj.sname);


    }
}

