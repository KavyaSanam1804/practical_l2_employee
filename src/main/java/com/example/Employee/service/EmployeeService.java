package com.example.Employee.service;

import com.example.Employee.entity.Employee;
import com.example.Employee.repositary.EmployeeRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepositary repositary;

    public EmployeeService(EmployeeRepositary repositary) {
        this.repositary = repositary;
    }

    public Employee create(Employee employee) {
        return repositary.save(employee);
    }

    public List<Employee> getAll(){
        return repositary.findAll();
    }

    public Employee getById(Long id) {
        return repositary.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }


    public Employee update(Long id, Employee updatedEmployee) {

        Employee existing = repositary.findById(id)
                .orElseThrow(() -> new RuntimeException("employee not found"));

        existing.setName(updatedEmployee.getName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setDepartment(updatedEmployee.getDepartment());

        return repositary.save(existing);
    }


    public void delete(Long id) {
        Employee employee=getById(id);
        repositary.delete(employee);
    }


}
