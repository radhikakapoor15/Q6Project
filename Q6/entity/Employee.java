package com.example.Q6.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//    @NotNull(message="Name is mandatory")
//    @Size(min=2,max=10)
    private String name;
//    @NotNull(message = "Mobile number is required")
//    @Min(value=10,message = "Mobile number must be atleat 10")
//    @Max(value=12,message = "Mobile number may not be greater than 12")
    private int mobno;
    private String address;
    @OneToMany
private List<Attendance> attendance;
    @OneToMany
    private List<Performance> performances;

}
