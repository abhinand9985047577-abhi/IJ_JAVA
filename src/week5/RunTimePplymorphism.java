package week5;


class kushidad {

    void chinnu() {
        System.out.println("Kushidad won");
    }
}

class kushi extends kushidad {

    @Override
    void chinnu() {
        System.out.println("Kushi won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }
}

public class RunTimePplymorphism {

    public static void main(String[] args) {

        kushidad obj1 = new kushidad();
        kushi obj2 = new kushi();

        kushidad obj = new kushi();

        obj.chinnu();

        obj2.jumka();
    }
}

/*
  kushidad obj=new kushi();
  reference    actual object
 */


