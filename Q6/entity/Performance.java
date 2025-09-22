package com.example.Q6.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Performance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long performanceid;
    private Long empid;
//    @NotNull(message = "Name field can not be empty")
//    @Size(min=2,max=10)
    private String name;
    private String performancereview;
    private String description;
    @ManyToOne
    @JoinColumn(name="employee_id")
    private Employee employee;

}
