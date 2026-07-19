package com.taskapi.repository;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.taskapi.model.Task;

/**
 * Almacenamiento en memoria (sin base de datos real) respaldado por un
 * {@link Map}. Los datos viven solo mientras la aplicación está en ejecución.
 */
@Repository
public class TaskRepository {

    private final Map<Long, Task> store = Collections.synchronizedMap(new LinkedHashMap<>());
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Task> findAll() {
        return List.copyOf(store.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Task save(Task task) {
        task.setId(idGenerator.incrementAndGet());
        store.put(task.getId(), task);
        return task;
    }

    public Optional<Task> update(Long id, Task task) {
        if (!store.containsKey(id)) {
            return Optional.empty();
        }
        task.setId(id);
        store.put(id, task);
        return Optional.of(task);
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    /** Limpia el almacenamiento; solo pensado para usarse entre tests. */
    public void clear() {
        store.clear();
        idGenerator.set(0);
    }
}
