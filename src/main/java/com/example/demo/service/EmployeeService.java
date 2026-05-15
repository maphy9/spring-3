package com.example.demo.service;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee createEmployee(EmployeeDto dto) {
        Employee emp = new Employee();
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setSalary(dto.getSalary());
        if (dto.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(dto.getDepartmentId()).orElse(null);
            emp.setDepartment(dept);
        }
        return employeeRepository.save(emp);
    }

    public Employee updateEmployee(Long id, EmployeeDto dto) {
        Employee emp = employeeRepository.findById(id).orElseThrow();
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setSalary(dto.getSalary());
        if (dto.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(dto.getDepartmentId()).orElse(null);
            emp.setDepartment(dept);
        } else {
            emp.setDepartment(null);
        }
        return employeeRepository.save(emp);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public Page<Employee> getCustomPagedAndSortedEmployees(BigDecimal minSalary, int page, int size, String sortBy) {
        return employeeRepository.findBySalaryGreaterThan(minSalary, PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public List<Employee> getEmployeesSortedByLastNameAndSalary() {
        return employeeRepository.findAllByOrderByLastNameAscSalaryDesc();
    }

    public List<Employee> getEmployeesByFirstNameIgnoreCase(String firstName) {
        return employeeRepository.findByFirstNameIgnoreCase(firstName);
    }

    public List<Employee> getEmployeesBySalaryRange(BigDecimal min, BigDecimal max) {
        return employeeRepository.findBySalaryBetween(min, max);
    }

    public List<Employee> getTopNEmployeesBySalary(int n) {
        return employeeRepository.findByOrderBySalaryDesc(PageRequest.of(0, n));
    }

    public List<Employee> getEmployeesByDepartmentAndLastName(Long departmentId, String lastName) {
        return employeeRepository.findByDepartmentIdAndLastName(departmentId, lastName);
    }

    public List<Employee> getEmployeesByDepartmentAndMinSalary(Long departmentId, BigDecimal minSalary) {
        return employeeRepository.findByDepartmentIdAndSalaryGreaterThan(departmentId, minSalary);
    }
}
