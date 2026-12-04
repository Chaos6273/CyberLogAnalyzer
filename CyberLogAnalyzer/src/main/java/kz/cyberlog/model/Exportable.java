package kz.cyberlog.model;
import java.io.IOException;
import java.nio.file.Path;
public interface Exportable { void export(String content, Path destination) throws IOException; }
