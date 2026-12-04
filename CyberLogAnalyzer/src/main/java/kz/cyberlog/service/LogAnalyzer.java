package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.util.*;
public class LogAnalyzer implements Analyzable<LogEntry,List<SecurityAlert>> {
    private final List<DetectionStrategy> strategies;
    public LogAnalyzer(List<DetectionStrategy> strategies){this.strategies=new ArrayList<>(strategies);}
    @Override public List<SecurityAlert> analyze(List<LogEntry> data){return strategies.stream().flatMap(s->s.detect(data).stream()).sorted(Comparator.comparing(SecurityAlert::getSeverity).reversed()).toList();}
    public List<DetectionStrategy> getStrategies(){return List.copyOf(strategies);}
}
