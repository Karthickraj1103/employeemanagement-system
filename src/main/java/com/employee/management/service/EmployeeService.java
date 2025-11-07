package com.employee.management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee.management.model.Employee;
import com.employee.management.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee emp = repository.findById(id).orElse(null);
        if (emp != null) {
            emp.setName(employeeDetails.getName());
            emp.setDepartment(employeeDetails.getDepartment());
            emp.setEmail(employeeDetails.getEmail());
            return repository.save(emp);
        }
        return null;
    }

    public String deleteEmployee(Long id) {
        repository.deleteById(id);
        return "Employee removed: " + id;
    }
}
