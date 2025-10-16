package com.example.jpaCrud.service;

import com.example.jpaCrud.model.Employee;
import com.example.jpaCrud.repositrory.EmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmpService {

    @Autowired
    EmRepository empRepsitory;
    public List<Employee> getemp() {
        return empRepsitory.findAll();
    }

    public void createEmployee(Employee employee) {empRepsitory.save(employee);}

    public void updateEmp(Employee employee) {
    empRepsitory.save(employee);
    }

    public void deleteEmp(int i) {empRepsitory.deleteById(i);}

    public Employee getEmpo(int j) {return empRepsitory.findById(j).orElse(new Employee());}

    public List<Employee> filterer(String roll) {
        return empRepsitory.findByRoll(roll);
    }
}
