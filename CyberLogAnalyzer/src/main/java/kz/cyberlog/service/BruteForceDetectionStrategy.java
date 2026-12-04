package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.util.*; import java.util.stream.Collectors;
public class BruteForceDetectionStrategy implements DetectionStrategy {
    private final int threshold; public BruteForceDetectionStrategy(int threshold){if(threshold<2) throw new IllegalArgumentException("threshold must be >= 2"); this.threshold=threshold;}
    @Override public String getName(){return "Brute Force detector";}
    @Override public List<SecurityAlert> detect(List<LogEntry> events){
        Map<String,List<LogEntry>> byIp=events.stream().filter(e->e instanceof FailedLoginEvent).collect(Collectors.groupingBy(LogEntry::getSourceIp));
        return byIp.entrySet().stream().filter(e->e.getValue().size()>=threshold).map(e->new SecurityAlert("Possible Brute Force attack",e.getKey(),e.getValue().size()>=10?Severity.CRITICAL:Severity.HIGH,e.getValue().size()+" failed login attempts (threshold "+threshold+")")).toList();
    }
}
