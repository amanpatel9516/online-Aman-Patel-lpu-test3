import java.util.concurrent.ConcurrentHashMap;

public class ActivityAggregator {

    ConcurrentHashMap<String, Integer> activityMap = new ConcurrentHashMap<>();

    public synchronized void recordEntry(LogEntry entry) {
        String user = entry.userId;
        if (activityMap.containsKey(user)) {
            activityMap.put(user, activityMap.get(user) + 1);
        } else {
            activityMap.put(user, 1);
        }
    }
}
