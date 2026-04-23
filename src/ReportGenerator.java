import java.io.FileWriter;
import java.util.Map;

public class ReportGenerator {

    ActivityAggregator aggregator;
    String outputFile;

    public ReportGenerator(ActivityAggregator aggregator, String outputFile) {
        this.aggregator = aggregator;
        this.outputFile = outputFile;
    }

    public void generate() {
        try {
            FileWriter writer = new FileWriter(outputFile);
            writer.write("===== USER ACTIVITY REPORT =====\n");

            for (Map.Entry<String, Integer> entry : aggregator.activityMap.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + " actions\n");
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Error writing report");
        }
    }
}
