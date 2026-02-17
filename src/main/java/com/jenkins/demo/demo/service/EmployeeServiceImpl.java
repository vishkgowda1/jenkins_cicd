package com.jenkins.demo.demo.service;

import com.jenkins.demo.demo.entity.Employee;
import com.jenkins.demo.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee saveEmp(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee fetch(Integer empId) {
        return employeeRepository.findById(empId).get();
    }
}
