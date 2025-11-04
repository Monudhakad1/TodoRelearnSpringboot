package com.todounderstanding.todobasic.controllers;

import com.todounderstanding.todobasic.Services.TaskServices;
import com.todounderstanding.todobasic.models.Task;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskServices taskService;
    public TaskController(TaskServices taskServices) {
        this.taskService = taskServices;
    }

    @GetMapping
    public String getTasks(Model model) {
        List<Task> tasks = taskService.getTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping
    public String createTasks(@RequestParam String title) {
        taskService.createTasks(title);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/delete")
    public String deleteTaskById(@PathVariable Long id) {
        taskService.deleteTaskById(id);
        return "redirect:/tasks";
    }
    @PostMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) {
        taskService.toggleTask(id);
        return "redirect:/tasks";
    }
}
