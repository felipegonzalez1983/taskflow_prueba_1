package com.taskflow.service;

import com.taskflow.model.Task;
import com.taskflow.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    public Task create(Task task) {
        return repository.save(task);
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public Task getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    public Task update(Long id, Task task) {
        getById(id);
        task.setId(id);
        return repository.update(id, task);
    }

    public void delete(Long id) {
        getById(id);
        repository.delete(id);
    }

    public List<Task> findByEstado(String estado) {
        return repository.findAll()
                .stream()
                .filter(t -> t.getEstado().equalsIgnoreCase(estado))
                .toList();
    }
}

