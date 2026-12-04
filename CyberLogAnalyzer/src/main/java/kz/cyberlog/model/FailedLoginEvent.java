package kz.cyberlog.model;
import java.time.LocalDateTime;
public class FailedLoginEvent extends LoginEvent {
    public FailedLoginEvent(LocalDateTime time,String ip,String user,String details){ super(time,ip,user,details,Severity.MEDIUM); }
    @Override public String getEventType(){ return "FAILED_LOGIN"; }
    @Override public String getDescription(){ return "Failed login for user '"+getUsername()+"': "+getDetails(); }
    @Override public String toLogLine(){ return getTimestamp()+"|FAILED_LOGIN|"+getSourceIp()+"|"+getUsername()+"|"+getDetails(); }
}
