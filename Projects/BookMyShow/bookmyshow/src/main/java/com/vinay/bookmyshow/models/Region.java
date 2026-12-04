package com.vinay.bookmyshow.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity 
public class Region extends BaseModel {
    private String name;

    // 1 : M
    // 1 : 1
    @OneToMany 
    private List<Theater> theaterList;

    // @ManyToMany
    // private List<Movie> movies;
}
