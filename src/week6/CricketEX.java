package week6;

abstract class VijayShanker {
    abstract void helicopterShot();

    void flick(){
        System.out.println("i know flick");
    }

}

class Dhoni extends VijayShanker {

    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShot");

    }
}

public class CricketEX {
    public static void main(String[] args) {
        VijayShanker obj = new Dhoni();
        obj.helicopterShot();
        obj.flick();

    }
}

