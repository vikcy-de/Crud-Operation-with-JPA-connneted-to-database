package com.example.jpaCrud.controller;

import com.example.jpaCrud.model.Employee;
import com.example.jpaCrud.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class EmpController {
    @Autowired
    EmpService empService;
    @GetMapping("/login")
    public List<Employee> getEmpDetials(){
        return empService.getemp();
    }
    @PostMapping("/add")
    public String createEmployee(@RequestBody Employee employee){
        empService.createEmployee(employee);
        return " Posted Successfully";
    }
    @PutMapping("update")
    public String updateEmo(@RequestBody Employee employee){
        empService.updateEmp(employee);
        return "Successfully update";
    }
    @DeleteMapping("delete/{id}")
public String deleteEmp(@PathVariable("id") int i){
        empService.deleteEmp(i);
        return "Successfully delete";
    }
    @GetMapping ("/login/{id}")
    public Employee getOneEmployDetials(@PathVariable("id") int j)  {
        return empService.getEmpo(j);
    }
    @GetMapping("/{roll}")
    public List<Employee> filter(@PathVariable String roll){
        return empService.filterer(roll);
    }
}
