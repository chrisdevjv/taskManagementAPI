package com.taskmanagement.api.domain.model;

import jakarta.persistence.*;

import java.util.List;

@Entity(name = "tb_schedule")
public class Schedule {

    @Id
    private int id;

    private String userName;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Task> tasks;
}
