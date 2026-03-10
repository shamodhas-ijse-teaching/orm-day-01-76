package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 3/10/2026 10:21 AM
 * Project: Day-01
 * --------------------------------------------
 **/

// From lombok
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

// annotations - meta data

// ORM
// From JPA
@Entity // Map to DB Table
public class Customer {
    @Id // For Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // for ID auto
    private int id;

    private String name;
    private String address;
}
