package com.todounderstanding.todobasic.Services;

import com.todounderstanding.todobasic.models.Task;
import com.todounderstanding.todobasic.repository.TaskRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServices {

    private final TaskRepo taskRepo;
    public TaskServices(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

    public List<Task> getTasks() {
       return taskRepo.findAll();
    }

    public void createTasks(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepo.save(task); // saving in database

    }

    public void deleteTaskById(Long id) {
        taskRepo.deleteById(id);
    }

    public void toggleTask(Long id){
        Task task = taskRepo.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
        task.setCompleted(!task.isCompleted());
    }
}
