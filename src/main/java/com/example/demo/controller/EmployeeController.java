package com.example.demo.controller;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public EmployeeDto create(@RequestBody EmployeeDto dto) {
        return toDto(employeeService.createEmployee(dto));
    }

    @PutMapping("/{id}")
    public EmployeeDto update(@PathVariable Long id, @RequestBody EmployeeDto dto) {
        return toDto(employeeService.updateEmployee(id, dto));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }

    @GetMapping("/custom-page")
    public Page<EmployeeDto> getCustomPage(
            @RequestParam BigDecimal minSalary,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy) {
        return employeeService.getCustomPagedAndSortedEmployees(minSalary, page, size, sortBy).map(this::toDto);
    }

    @GetMapping("/sorted")
    public List<EmployeeDto> getSorted() {
        return employeeService.getEmployeesSortedByLastNameAndSalary().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-first-name")
    public List<EmployeeDto> getByFirstName(@RequestParam String firstName) {
        return employeeService.getEmployeesByFirstNameIgnoreCase(firstName).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-salary-range")
    public List<EmployeeDto> getBySalaryRange(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return employeeService.getEmployeesBySalaryRange(min, max).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/top-by-salary")
    public List<EmployeeDto> getTopBySalary(@RequestParam int n) {
        return employeeService.getTopNEmployeesBySalary(n).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-dept-and-last-name")
    public List<EmployeeDto> getByDeptAndLastName(@RequestParam Long departmentId, @RequestParam String lastName) {
        return employeeService.getEmployeesByDepartmentAndLastName(departmentId, lastName).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-dept-and-min-salary")
    public List<EmployeeDto> getByDeptAndMinSalary(@RequestParam Long departmentId, @RequestParam BigDecimal minSalary) {
        return employeeService.getEmployeesByDepartmentAndMinSalary(departmentId, minSalary).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private EmployeeDto toDto(Employee entity) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setSalary(entity.getSalary());
        if (entity.getDepartment() != null) {
            dto.setDepartmentId(entity.getDepartment().getId());
        }
        return dto;
    }
}
