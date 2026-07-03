package com.taskflow.repository;

import com.taskflow.model.Task;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TaskRepository {

    private Map<Long, Task> tasks = new HashMap<>();
    private Long idCounter = 1L;

    public Task save(Task task) {
        task.setId(idCounter++);
        tasks.put(task.getId(), task);
        return task;
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public void delete(Long id) {
        tasks.remove(id);
    }

    public Task update(Long id, Task task) {
        tasks.put(id, task);
        return task;
    }
}
