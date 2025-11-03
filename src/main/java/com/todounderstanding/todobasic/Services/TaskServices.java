package com.todounderstanding.todobasic.Services;

import com.todounderstanding.todobasic.models.Task;
import com.todounderstanding.todobasic.repository.TaskRepo;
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
}
