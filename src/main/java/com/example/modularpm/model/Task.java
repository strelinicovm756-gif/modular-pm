package com.example.modularpm.model;

import jakarta.persistence.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;


@Entity
@Table(name = "tasks")

public class Task {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_task", nullable = false, length = 50)
    private String nameTask;
    @Column(name = "subtitle", nullable = false, length = 50)
    private String subtitle;
    @Column(name = "description",nullable = false, length = 500)
    private String description;

    public Task(){}

    public Long getId() {return id;}
    public String getNameTask(){return nameTask;}
    public String getSubtitle(){return subtitle;}
    public String getDescription(){return description;}

    public void setNameTask(String nameTask){this.nameTask = nameTask;}
    public void setSubtitle(String subtitle){this.subtitle = subtitle;}
    public void setDescription(String description){this.description = description;}
    //Test
    public void setId(Long id){this.id = id;}

}
