package week1;
class Vishwa{
    Vishwa(){
        System.out.println("hello Vishwa");
    }
    int students;
    int teachers;
    void teaching(){
        System.out.println(teachers);
    }
}
public class MallareddyExample {
    public static void main(String[] args){
        Vishwa college=new Vishwa();
        college.teachers=55;
        college.teaching();
    }
}

