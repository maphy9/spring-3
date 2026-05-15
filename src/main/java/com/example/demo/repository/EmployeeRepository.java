package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Page<Employee> findBySalaryGreaterThan(BigDecimal salary, Pageable pageable);

    List<Employee> findAllByOrderByLastNameAscSalaryDesc();

    List<Employee> findByFirstNameIgnoreCase(String firstName);

    List<Employee> findBySalaryBetween(BigDecimal minSalary, BigDecimal maxSalary);

    List<Employee> findByOrderBySalaryDesc(Pageable pageable);

    List<Employee> findByDepartmentIdAndLastName(Long departmentId, String lastName);

    List<Employee> findByDepartmentIdAndSalaryGreaterThan(Long departmentId, BigDecimal salary);
}
