package Tutorials.Day1;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class CounterMain {
    public static void main(String[] args) {
        Counter counter = new Counter(15);
        DataProcessor dataProcessor = new DataProcessor(counter);
        ReportGenerator reportGenerator = new ReportGenerator(counter);

        dataProcessor.start();
        reportGenerator.start();
    }
}
