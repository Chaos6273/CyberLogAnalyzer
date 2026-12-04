package kz.cyberlog.model;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;
public abstract class LogEntry implements Comparable<LogEntry> {
    private final UUID id; private final LocalDateTime timestamp; private final String sourceIp; private final String details;
    protected LogEntry(LocalDateTime timestamp, String sourceIp, String details) {
        this.id = UUID.randomUUID(); this.timestamp = Objects.requireNonNull(timestamp, "timestamp");
        this.sourceIp = requireText(sourceIp, "sourceIp"); this.details = Objects.requireNonNullElse(details, "").trim();
    }
    private static String requireText(String value, String field) { if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " must not be blank"); return value.trim(); }
    public UUID getId(){ return id; } public LocalDateTime getTimestamp(){ return timestamp; } public String getSourceIp(){ return sourceIp; } public String getDetails(){ return details; }
    public abstract String getEventType(); public abstract String getDescription(); public abstract String toLogLine();
    @Override public int compareTo(LogEntry other){ return timestamp.compareTo(other.timestamp); }
    @Override public String toString(){ return timestamp + " | " + getEventType() + " | " + sourceIp + " | " + getDescription(); }
}
