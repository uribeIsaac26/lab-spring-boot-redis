package com.example.lab_spring_boot_redis.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLInsert;

import java.time.LocalDate;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private LocalDate birthDate;

    @PrePersist
    protected void onCreate(){
        this.birthDate = LocalDate.now();
    }
}
