package com.vinay.bookmyshow.models;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter 
@Entity 
public class Movie extends BaseModel {
    String name;
    // List<String> actors;
}
