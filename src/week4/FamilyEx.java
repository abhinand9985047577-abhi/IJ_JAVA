package week4;

class Grandmother{
    void chubby(){
        System.out.println("chubbinees");
    }
}
class mother extends Grandmother{

}
class arjun extends mother{
    void chubby(){
        System.out.println("more chubbinees");
    }
}

public class FamilyEx {
    public static void main(String[] args){

        arjun obj = new arjun();
        obj.chubby();
        


    }
}
