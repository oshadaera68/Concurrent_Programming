package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class VisibilityDemo {
    private volatile boolean flag = false; // try to make to working memory to sharing memory available

    public static void main(String[] args) throws InterruptedException {
        VisibilityDemo demo = new VisibilityDemo();
        System.out.println("Program started");
        Thread t1 = new Thread(() -> {
            int i = 0;
            while (!demo.checkFlag()) {
                i++;
            }

            System.out.println("Execution is over " + i);
        });

        t1.start();
        System.out.println("Thread is Executing");
        Thread.sleep(200);
        System.out.println("Going to call check flag");
        demo.changeFlag();
        t1.join();
        System.out.println("Program Stopped");

    }

    public void changeFlag() {
        this.flag = true;
    }

    public boolean checkFlag() {
        return flag;
    }
}
