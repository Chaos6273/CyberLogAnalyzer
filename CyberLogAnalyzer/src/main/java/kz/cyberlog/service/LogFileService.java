package kz.cyberlog.service;
import kz.cyberlog.exceptions.*; import kz.cyberlog.model.LogEntry;
import java.io.IOException; import java.nio.file.*; import java.util.*;
public class LogFileService {
    private final LogParser parser; public LogFileService(LogParser parser){this.parser=parser;}
    public List<LogEntry> load(Path path) throws LogFileException {
        try { if(!Files.exists(path)) throw new IOException("File does not exist: "+path); List<LogEntry> result=new ArrayList<>(); int lineNo=0;
            for(String line:Files.readAllLines(path)){ lineNo++; if(line.isBlank()||line.stripLeading().startsWith("#")) continue; try{result.add(parser.parseLine(line));}catch(InvalidLogException ex){System.err.println("Skipping line "+lineNo+": "+ex.getMessage());} } return result;
        } catch(IOException ex){throw new LogFileException("Cannot read log file: "+path,ex);} }
    public void save(Path path,List<LogEntry> entries) throws LogFileException {
        try { Path parent=path.toAbsolutePath().getParent(); if(parent!=null) Files.createDirectories(parent); List<String> lines=entries.stream().map(LogEntry::toLogLine).toList(); Files.write(path,lines,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING); } catch(IOException ex){throw new LogFileException("Cannot save events to: "+path,ex);} }
}
