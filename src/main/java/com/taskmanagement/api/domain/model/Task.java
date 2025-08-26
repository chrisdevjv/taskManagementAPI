package com.taskmanagement.api.domain.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity(name = "tb_task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String taskTitle;

    @Column
    private String taskDescription;

    // Armazena a data e hora atual
    LocalDateTime dataHoraAtual = LocalDateTime.now();

    // Cria uma data e hora específica

    LocalDateTime taskDate = LocalDateTime.of(2025, 8, 25, 22, 30, 0);

    // Formata a data e hora para um padrão específico
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    @Column
    String formattedTaskDate = dataHoraAtual.format(formato);

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDateTime getTaskDate() {
        return taskDate;
    }

    public void setTaskDate(LocalDateTime taskDate) {
        this.taskDate = taskDate;
    }
}

