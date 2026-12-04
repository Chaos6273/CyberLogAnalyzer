package kz.cyberlog.service;
import kz.cyberlog.model.*; import java.util.List;
public interface DetectionStrategy { String getName(); List<SecurityAlert> detect(List<LogEntry> events); }
