package week4;

class GoogleAccount {
    int id;
    String pwd;

    // Parameterized constructor
    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for password
    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    // Getter for password
    public String getPwd() {
        return pwd;
    }

    // Constructor with one parameter
    public GoogleAccount(int id) {
        this.id = id;
    }
}

public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount(5, "Nikhil");

        System.out.println("ID: " + obj.getId());
        System.out.println("Password: " + obj.getPwd());

        obj.setPwd("Nikhil yadav");

        System.out.println("Updated Password: " + obj.getPwd());
    }

}
