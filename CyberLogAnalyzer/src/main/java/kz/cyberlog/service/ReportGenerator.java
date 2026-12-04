package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.io.IOException; import java.nio.file.*; import java.time.LocalDateTime; import java.util.*;
public class ReportGenerator implements Exportable {
    public String generate(List<LogEntry> events,List<SecurityAlert> alerts){StringBuilder b=new StringBuilder(); b.append("CYBERLOG ANALYZER - SECURITY REPORT\nGenerated: ").append(LocalDateTime.now()).append("\nEvents: ").append(events.size()).append("\nAlerts: ").append(alerts.size()).append("\n\nEVENT COUNTS\n");
        new StatisticsService().countByType(events).forEach((k,v)->b.append(k).append(": ").append(v).append('\n')); b.append("\nSECURITY ALERTS\n"); if(alerts.isEmpty())b.append("No alerts detected.\n"); else alerts.forEach(a->b.append(a).append('\n')); return b.toString();}
    @Override public void export(String content,Path destination)throws IOException{Path parent=destination.toAbsolutePath().getParent();if(parent!=null)Files.createDirectories(parent);Files.writeString(destination,content,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);}
}
