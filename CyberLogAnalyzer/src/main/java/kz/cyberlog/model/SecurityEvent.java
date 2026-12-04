package kz.cyberlog.model;
import java.time.LocalDateTime;
public abstract class SecurityEvent extends LogEntry {
    private final Severity severity;
    protected SecurityEvent(LocalDateTime timestamp, String sourceIp, String details, Severity severity){ super(timestamp, sourceIp, details); this.severity = severity == null ? Severity.LOW : severity; }
    public Severity getSeverity(){ return severity; }
}
