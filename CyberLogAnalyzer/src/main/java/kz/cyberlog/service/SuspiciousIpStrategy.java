package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.util.*;
public class SuspiciousIpStrategy implements DetectionStrategy {
    private final int eventThreshold; public SuspiciousIpStrategy(int eventThreshold){if(eventThreshold<2) throw new IllegalArgumentException("eventThreshold must be >= 2");this.eventThreshold=eventThreshold;}
    @Override public String getName(){return "High-volume IP detector";}
    @Override public List<SecurityAlert> detect(List<LogEntry> events){
        Map<String,Long> counts=events.stream().collect(java.util.stream.Collectors.groupingBy(LogEntry::getSourceIp,java.util.stream.Collectors.counting()));
        return counts.entrySet().stream().filter(e->e.getValue()>=eventThreshold).map(e->new SecurityAlert("Unusually active IP",e.getKey(),e.getValue()>=20?Severity.HIGH:Severity.MEDIUM,e.getValue()+" total events (threshold "+eventThreshold+")")).toList();
    }
}
