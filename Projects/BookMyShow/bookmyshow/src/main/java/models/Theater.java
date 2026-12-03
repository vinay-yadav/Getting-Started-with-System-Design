package models;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity 
public class Theater extends BaseModel {
    private String name;
    private Region region;
    private List<Screen> screens;
}
