package Repository;

import java.util.ArrayList;
import java.util.List;

public abstract class GenericRepository<T>
        implements IRepository<T> {

    protected List<T> items;

    public GenericRepository() {
        items = new ArrayList<>();
    }

    @Override
    public void add(T item) {
        items.add(item);
    }

    @Override
    public List<T> findAll() {
        return items;
    }
}