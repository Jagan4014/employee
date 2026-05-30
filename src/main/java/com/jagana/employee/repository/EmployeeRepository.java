package com.jagana.employee.repository;

import com.jagana.employee.entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employees,Long>{
    Optional<Employees> findByEmail(String email);
    List<Employees> findBydepartment(String department);
}
