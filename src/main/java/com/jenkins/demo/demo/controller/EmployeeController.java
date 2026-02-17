package com.jenkins.demo.demo.controller;

import com.jenkins.demo.demo.entity.Employee;
import com.jenkins.demo.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class EmployeeController {
@Autowired
private EmployeeService employeeService;

@PostMapping("save")
    public Employee saveEmployee(@RequestBody Employee employee){
     return employeeService.saveEmp(employee);
}

@GetMapping("/emp/{id}")
    public Employee getEmployee(@PathVariable("id")Integer empId){
    return employeeService.fetch(empId);
}
}
