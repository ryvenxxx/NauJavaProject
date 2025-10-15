package ru.VadimSubbota.NauJava.service;

import ru.VadimSubbota.NauJava.entity.Task;

import java.util.List;

public interface TaskService {
    void createTask(Long id, String name,  String description);
    Task findById(Long id);
    void deleteById(Long id);
    void updateTask(Long id, String newName, String newDescription);
    void completeTask(Long id);
    void cancelTask(Long id);
    List<String> findAllTasks();
}
