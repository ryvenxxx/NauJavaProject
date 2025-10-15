package ru.VadimSubbota.NauJava.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import ru.VadimSubbota.NauJava.entity.Task;

import java.util.ArrayList;
import java.util.List;

@Component
public class TaskRepository implements CrudRepository<Task, Long> {
    private final List<Task> taskContainer;

    @Autowired
    public TaskRepository(List<Task> taskContainer) {
        this.taskContainer = taskContainer;
    }

    @Override
    public void create(Task task) {
        taskContainer.add(task);
    }

    @Override
    public Task read(Long id) {
        for (Task task : taskContainer) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }

    @Override
    public void update(Task newTask) {
        for (Task oldTask : taskContainer) {
            if (oldTask.getId().equals(newTask.getId())) {
                oldTask.setName(newTask.getName());
                oldTask.setDescription(newTask.getDescription());
                oldTask.setStatus(newTask.getStatus());
            }
        }
    }

    @Override
    public void delete(Long id) {
        taskContainer.removeIf(task -> task.getId().equals(id));
    }

    @Override
    public List<Task> findAll() {
        List<Task> tasks = new ArrayList<>();
        for (Task task : taskContainer) {
            tasks.add(task);
        }
        return tasks;
    }
}
