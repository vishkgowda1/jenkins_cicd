package com.jenkins.demo.demo.service;

import com.jenkins.demo.demo.entity.Employee;
import jakarta.persistence.criteria.CriteriaBuilder;

public interface EmployeeService {


  public  Employee saveEmp(Employee employee);

   public Employee fetch(Integer empId);
}
