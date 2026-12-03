package models;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity 
public class User extends BaseModel {
    private String name;
    private String email;
    private List<Booking> bookings;
}
