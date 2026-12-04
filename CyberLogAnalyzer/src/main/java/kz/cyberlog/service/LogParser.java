package kz.cyberlog.service;
import kz.cyberlog.exceptions.InvalidLogException;
import kz.cyberlog.model.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
public class LogParser {
    public LogEntry parseLine(String line) throws InvalidLogException {
        if(line==null || line.isBlank() || line.stripLeading().startsWith("#")) throw new InvalidLogException("Empty/comment line is not an event");
        String[] p=line.split("\\|",5); if(p.length!=5) throw new InvalidLogException("Expected 5 fields separated by |: "+line);
        try { LocalDateTime time=LocalDateTime.parse(p[0].trim()); String type=p[1].trim().toUpperCase(); String ip=p[2].trim(), user=p[3].trim(), details=p[4].trim();
            return switch(type){ case "FAILED_LOGIN" -> new FailedLoginEvent(time,ip,user,details); case "SUCCESS_LOGIN" -> new SuccessfulLoginEvent(time,ip,user,details); case "FILE_ACCESS" -> new FileAccessEvent(time,ip,user,details); case "NETWORK" -> new NetworkEvent(time,ip,user,details); default -> throw new InvalidLogException("Unsupported event type: "+type); };
        } catch(DateTimeParseException | IllegalArgumentException ex){ throw new InvalidLogException("Invalid event data: "+ex.getMessage(),ex); }
    }
}
