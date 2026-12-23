package week5;


    class Ammamma {
    }

    class Amma extends Ammamma {
    }

    class son extends Amma {
    }

    public class instanceOfExample {
        public static void main(String[] args) {

            son obj = new son();

            System.out.println(obj instanceof son);
            System.out.println(obj instanceof Ammamma);
            System.out.println(obj instanceof Amma);

            Ammamma obj1 = new Amma();

            System.out.println();

            System.out.println(obj1 instanceof son);
            System.out.println(obj1 instanceof Ammamma);
            System.out.println(obj1 instanceof Amma);
        }
    }

