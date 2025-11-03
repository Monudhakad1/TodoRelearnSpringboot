package com.todounderstanding.todobasic.repository;

import com.todounderstanding.todobasic.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepo extends JpaRepository<Task,Long> {
    
}
