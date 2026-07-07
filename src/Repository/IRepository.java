package Repository;

import java.util.List;

public interface IRepository<T> {

    void add(T item);

    void update(String id, T item);

    void delete(String id);

    T findById(String id);

    List<T> findAll();
}