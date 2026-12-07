package com.vinay.splitwise.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "userGroup")
@Getter 
@Setter 
public class Group extends BaseModel {
    private String name;

    @ManyToMany 
    private List<User> memebers;

    @OneToMany 
    private List<Expense> expenses;

    @ManyToOne 
    private User createdBy;
}
