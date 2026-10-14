package Day4;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class LifeCycle {
    public static void main(String[] args) {
        Thread test = new Thread(()->{

        }, "Test");

        // new state
        System.out.println("New " + test.getState());
        test.start();


    }
}
