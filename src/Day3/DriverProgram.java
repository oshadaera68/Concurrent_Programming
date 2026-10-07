package Day3;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgram {
    public static void main(String[] args) {
        Plate plate = new Plate();
        Mother mother = new Mother(plate);
        Child child = new Child(plate);

        Thread t1 = new Thread(mother, "mother");
        Thread t2 = new Thread(child, "child");

        t1.start();
        t2.start();
    }
}
