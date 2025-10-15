package ru.VadimSubbota.NauJava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import ru.VadimSubbota.NauJava.entity.Task;
import ru.VadimSubbota.NauJava.entity.TaskStatus;
import ru.VadimSubbota.NauJava.repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void createTask(Long id, String name, String description) {
        Task task = new Task();
        task.setId(id);
        task.setName(name);
        task.setDescription(description);
        taskRepository.create(task);
    }

    @Override
    public Task findById(Long id) {
        return taskRepository.read(id);
    }

    @Override
    public void deleteById(Long id) {
        taskRepository.delete(id);
    }

    @Override
    public void updateTask(Long id, String newName, String newDescription) {
        Task task = findById(id);
        task.setName(newName);
        task.setDescription(newDescription);
        taskRepository.update(task);
    }

    @Override
    public void completeTask(Long id) {
        Task task = findById(id);
        task.setStatus(TaskStatus.COMPLETED);
        taskRepository.update(task);
    }

    @Override
    public void cancelTask(Long id) {
        Task task = findById(id);
        task.setStatus(TaskStatus.CANCELLED);
        taskRepository.update(task);
    }

    public List<String> findAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        List<String> list = new ArrayList<>();
        for (Task task : tasks) {
            list.add("Задача #" + task.getId() + " : " + task.getName() +
                    ", Описание: " + task.getDescription() + "Статус: " + task.getStatus());
        }
        return list;
    }
}
