package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.util.*; import java.util.stream.Collectors;
public class StatisticsService {
    public Map<String,Long> countByType(List<LogEntry> events){return events.stream().collect(Collectors.groupingBy(LogEntry::getEventType,TreeMap::new,Collectors.counting()));}
    public Map<String,Long> countByIp(List<LogEntry> events){return events.stream().collect(Collectors.groupingBy(LogEntry::getSourceIp,Collectors.counting()));}
    public List<LogEntry> search(List<LogEntry> events,String query){String q=query.toLowerCase(Locale.ROOT);return events.stream().filter(e->e.getSourceIp().toLowerCase(Locale.ROOT).contains(q)||e.getDescription().toLowerCase(Locale.ROOT).contains(q)||e.getEventType().toLowerCase(Locale.ROOT).contains(q)).sorted().toList();}
    public long failedLogins(List<LogEntry> events){return events.stream().filter(FailedLoginEvent.class::isInstance).count();}
    public Set<String> uniqueIps(List<LogEntry> events){return events.stream().map(LogEntry::getSourceIp).collect(Collectors.toCollection(TreeSet::new));}
}
