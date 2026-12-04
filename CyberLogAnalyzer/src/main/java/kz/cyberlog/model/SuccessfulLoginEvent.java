package kz.cyberlog.model;
import java.time.LocalDateTime;
public class SuccessfulLoginEvent extends LoginEvent {
    public SuccessfulLoginEvent(LocalDateTime time,String ip,String user,String details){ super(time,ip,user,details,Severity.LOW); }
    @Override public String getEventType(){ return "SUCCESS_LOGIN"; }
    @Override public String getDescription(){ return "Successful login for user '"+getUsername()+"'"; }
    @Override public String toLogLine(){ return getTimestamp()+"|SUCCESS_LOGIN|"+getSourceIp()+"|"+getUsername()+"|"+getDetails(); }
}
