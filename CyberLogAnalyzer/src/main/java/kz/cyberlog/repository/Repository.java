package kz.cyberlog.repository;
import java.util.List;
public interface Repository<T> { void save(T item); void saveAll(List<T> items); List<T> findAll(); void clear(); }
