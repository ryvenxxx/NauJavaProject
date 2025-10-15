package ru.VadimSubbota.NauJava.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ru.VadimSubbota.NauJava.service.TaskService;

import java.util.List;

@Component
public class CommandProcessor {
    private final TaskService taskService;

    @Autowired
    public CommandProcessor(TaskService taskService) {
        this.taskService = taskService;
    }

    public void processCommand(String input) {
        String[] cmd = input.split(" ");
        switch (cmd[0]) {
            case "create" -> {
                taskService.createTask(Long.valueOf(cmd[1]), cmd[2], cmd[3]);
                System.out.println("Задание успешно добавлено...");
            }
            case "list" -> {
                List<String> list = taskService.findAllTasks();
                for (String task : list) {
                    System.out.println(task);
                    System.out.println("----------------------------------------------------------------------------");
                }
            }
            case "update" -> {
                taskService.updateTask(Long.valueOf(cmd[1]), cmd[2], cmd[3]);
                System.out.println("Задание успешно обновлено...");
            }
            case  "delete" -> {
                taskService.deleteById(Long.valueOf(cmd[1]));
                System.out.println("Задание удалено...");
            }
            case "complete" -> {
                taskService.completeTask(Long.valueOf(cmd[1]));
            }
            case "cancel" -> {
                taskService.cancelTask(Long.valueOf(cmd[1]));
            }
            default -> System.out.println("Введена неизвестная команда...");
        }
    }
}
