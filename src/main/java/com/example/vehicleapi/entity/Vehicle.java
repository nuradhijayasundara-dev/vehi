package com.example.vehicleapi.entity;


import jakarta.persistence.*;
import lombok.*;
@Data
@Entity
@Getter
@Setter
@Table(name = "Vehicle")
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String driver;
    private String type;
    
}
