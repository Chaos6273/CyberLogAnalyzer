package kz.cyberlog.repository;
import kz.cyberlog.model.LogEntry;
import java.util.*;
public class LogRepository implements Repository<LogEntry> {
    private final List<LogEntry> entries = new ArrayList<>();
    @Override public void save(LogEntry item){ entries.add(Objects.requireNonNull(item)); }
    @Override public void saveAll(List<LogEntry> items){ if(items!=null) items.forEach(this::save); }
    @Override public List<LogEntry> findAll(){ return new ArrayList<>(entries); }
    @Override public void clear(){ entries.clear(); }
}
