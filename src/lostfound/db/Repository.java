package lostfound.db;

import lostfound.model.Identifiable;
import java.util.*;

public class Repository<T extends Identifiable> {
    private final List<T> records = new ArrayList<>();

    public void add(T record) { records.add(record); }

    public Optional<T> findById(String id) {
        return records.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public boolean removeById(String id) {
        return records.removeIf(r -> r.getId().equals(id));
    }

    public List<T> getAll() { return new ArrayList<>(records); }
}