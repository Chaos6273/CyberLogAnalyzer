package kz.cyberlog.model;
import java.util.List;
public interface Analyzable<T,R> { R analyze(List<T> data); }
