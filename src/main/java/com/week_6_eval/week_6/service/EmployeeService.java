package com.week_6_eval.week_6.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.week_6_eval.week_6.entity.Employee;
import com.week_6_eval.week_6.exception.ResourceNotFoundException;
import com.week_6_eval.week_6.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository){
        this.repository = repository;
    }

    public Employee addEmployee(Employee emp){
        return repository.save(emp);
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    public List<Employee> getByDepartment(String dept){
        return repository.findByDepartment(dept);
    }

    public List<Employee> getBySalary(double salary){
        return repository.findBySalaryGreaterThan(salary);
    }
    public Employee updateEmployee(Long id, Employee emp){

        Employee e = getEmployeeById(id);

        e.setFirstname(emp.getFirstname());
        e.setLastname(emp.getFirstname());
        e.setDepartment(emp.getDepartment());
        e.setSalary(emp.getSalary());

        return repository.save(e);
    }

    public void deleteEmployee(Long id){
        repository.deleteById(id);
    }
}