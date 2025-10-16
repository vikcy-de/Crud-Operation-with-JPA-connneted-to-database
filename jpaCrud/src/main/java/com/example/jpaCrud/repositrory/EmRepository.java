package com.example.jpaCrud.repositrory;

import com.example.jpaCrud.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByRoll(String roll);

}
