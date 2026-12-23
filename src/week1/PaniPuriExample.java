class ChatBandar{
    int puri;
    int katlet;

    void katletMaking(){
        System.out.println(puri);
    }
    void puriMaking(){
        System.out.println(katlet);
    }
}
public class PaniPuriExample {
    public static  void main(String[] args){
        ChatBandar obj=new ChatBandar();
        obj.puri=10;
        obj.katlet=20;
        obj.katletMaking();
        obj.puriMaking();
    }
}
