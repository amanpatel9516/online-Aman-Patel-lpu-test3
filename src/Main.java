import java.io.File;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        File logsDir = new File("logs");
        File[] files = logsDir.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("No files found.");
            return;
        }

        ActivityAggregator aggregator = new ActivityAggregator();
        ArrayList<Thread> threads = new ArrayList<>();

        for (File file : files) {
            LogProcessor processor = new LogProcessor(file.getAbsolutePath(), aggregator);
            Thread t = new Thread(processor);
            threads.add(t);
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        ReportGenerator report = new ReportGenerator(aggregator, "report.txt");
        report.generate();

        System.out.println("Done. Report saved to report.txt");
    }
}
