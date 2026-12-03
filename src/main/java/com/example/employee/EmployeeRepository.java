package com.example.employee;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employee.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

}