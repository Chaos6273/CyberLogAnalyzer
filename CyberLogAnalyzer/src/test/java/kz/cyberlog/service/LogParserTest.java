package kz.cyberlog.service;
import kz.cyberlog.exceptions.InvalidLogException;
import kz.cyberlog.model.FailedLoginEvent;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class LogParserTest {
 @Test void parsesFailedLogin() throws Exception { var event=new LogParser().parseLine("2026-11-21T08:02:00|FAILED_LOGIN|203.0.113.10|admin|Invalid password"); assertInstanceOf(FailedLoginEvent.class,event); assertEquals("203.0.113.10",event.getSourceIp()); }
 @Test void rejectsMalformedLine(){ assertThrows(InvalidLogException.class,()->new LogParser().parseLine("not-a-valid-line")); }
}
