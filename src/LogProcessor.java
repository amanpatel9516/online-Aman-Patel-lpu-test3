import java.io.BufferedReader;
import java.io.FileReader;

public class LogProcessor implements Runnable {

    String filePath;
    ActivityAggregator aggregator;

    public LogProcessor(String filePath, ActivityAggregator aggregator) {
        this.filePath = filePath;
        this.aggregator = aggregator;
    }

    @Override
    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                String[] parts = line.split(" ");

                if (parts.length != 3 || !parts[0].contains("T")) {
                    continue;
                }

                LogEntry entry = new LogEntry(parts[0], parts[1], parts[2]);
                aggregator.recordEntry(entry);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + filePath);
        }
    }
}
