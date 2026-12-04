package kz.cyberlog.model;
import java.time.LocalDateTime;
public class SecurityAlert {
    private final String title, sourceIp, evidence; private final Severity severity; private final LocalDateTime detectedAt;
    public SecurityAlert(String title,String sourceIp,Severity severity,String evidence){ this.title=title; this.sourceIp=sourceIp; this.severity=severity; this.evidence=evidence; this.detectedAt=LocalDateTime.now(); }
    public String getTitle(){return title;} public String getSourceIp(){return sourceIp;} public Severity getSeverity(){return severity;} public String getEvidence(){return evidence;} public LocalDateTime getDetectedAt(){return detectedAt;}
    @Override public String toString(){return "["+severity+"] "+title+" | IP="+sourceIp+" | "+evidence;}
}
