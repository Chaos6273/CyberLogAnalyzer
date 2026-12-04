package kz.cyberlog.model;
import java.time.LocalDateTime;
public class NetworkEvent extends SecurityEvent {
    private final String actor;
    public NetworkEvent(LocalDateTime time,String ip,String actor,String details){ super(time,ip,details,Severity.MEDIUM); this.actor=(actor==null||actor.isBlank())?"system":actor.trim(); }
    public String getActor(){ return actor; }
    @Override public String getEventType(){ return "NETWORK"; }
    @Override public String getDescription(){ return "Network activity by '"+actor+"': "+getDetails(); }
    @Override public String toLogLine(){ return getTimestamp()+"|NETWORK|"+getSourceIp()+"|"+actor+"|"+getDetails(); }
}
