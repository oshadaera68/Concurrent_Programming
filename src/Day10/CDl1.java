package Day10;

import java.util.concurrent.CountDownLatch;

public class CDl1 {
    public static void main(String[] args) {

        CountDownLatch countDownLatch1 = new CountDownLatch(5);

        System.out.println(countDownLatch1.getCount());

        Thread stu1 = new Thread(() -> {
            System.out.println("Writing chapter 1-2");
            countDownLatch1.countDown();
        });

        Thread stu2 = new Thread(() -> {
            System.out.println("Writing chapter 3-4");
            countDownLatch1.countDown();
        });

        Thread stu3 = new Thread(() -> {
            System.out.println("Writing chapter 4-5");
            countDownLatch1.countDown();
        });

        Thread stu4 = new Thread(() -> {
            System.out.println("Writing chapter 5-6");
            countDownLatch1.countDown();
        });

        Thread stu5 = new Thread(() -> {
            System.out.println("Writing chapter 6-7");
            countDownLatch1.countDown();
        });

        stu1.start();
        stu2.start();
        stu3.start();
        stu4.start();
        stu5.start();

        try {
            countDownLatch1.await();
            System.out.println("Prepare presentation");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}