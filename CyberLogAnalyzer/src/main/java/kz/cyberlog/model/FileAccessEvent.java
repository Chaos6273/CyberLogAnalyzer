package kz.cyberlog.model;
import java.time.LocalDateTime;
public class FileAccessEvent extends SecurityEvent {
    private final String username;
    public FileAccessEvent(LocalDateTime time,String ip,String user,String details){ super(time,ip,details,Severity.LOW); if(user==null||user.isBlank()) throw new IllegalArgumentException("username must not be blank"); username=user.trim(); }
    public String getUsername(){ return username; }
    @Override public String getEventType(){ return "FILE_ACCESS"; }
    @Override public String getDescription(){ return "File access by '"+username+"': "+getDetails(); }
    @Override public String toLogLine(){ return getTimestamp()+"|FILE_ACCESS|"+getSourceIp()+"|"+username+"|"+getDetails(); }
}
