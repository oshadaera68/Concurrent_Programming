package Day9;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class SalaryCallTaskRunnable implements Runnable{
    private final Student student;

    public SalaryCallTaskRunnable(Student student) {
        this.student = student;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        int calculateTotal = student.calculateSalary();
        System.out.println(Thread.currentThread().getName());
        System.out.println("Thread");;
    }
}
