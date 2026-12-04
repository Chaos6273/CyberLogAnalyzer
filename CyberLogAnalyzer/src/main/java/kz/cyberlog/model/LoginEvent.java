package kz.cyberlog.model;
import java.time.LocalDateTime;
public abstract class LoginEvent extends SecurityEvent {
    private final String username;
    protected LoginEvent(LocalDateTime timestamp, String sourceIp, String username, String details, Severity severity){ super(timestamp, sourceIp, details, severity); if(username == null || username.isBlank()) throw new IllegalArgumentException("username must not be blank"); this.username=username.trim(); }
    public String getUsername(){ return username; }
}
