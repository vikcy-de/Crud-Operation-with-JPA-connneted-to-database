package com.example.jpaCrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {
    @Id
    private int Emprollno;
    private String EmpId;
    private  String Empname;
    private  float conRate;
    private String roll;

}
