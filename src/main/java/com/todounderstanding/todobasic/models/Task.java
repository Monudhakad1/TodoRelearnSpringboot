package com.todounderstanding.todobasic.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data  // use lombok add only one
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment the database id
    private Long id;
    private String title;
    private boolean completed;
}
