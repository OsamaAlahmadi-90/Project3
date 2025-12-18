package com.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(14) not null unique")
    private String accountNumber;

    @Column(columnDefinition = "double not null")
    private Double balance;

    @Column(columnDefinition = "boolean default false")
    private Boolean isActive;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}
