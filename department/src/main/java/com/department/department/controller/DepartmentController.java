package com.department.department.controller;

import com.department.department.entity.Department;
import com.department.department.entity.Employee;
import com.department.department.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    @PostMapping("/departments")
    public Department createDepartment(@Valid @RequestBody Department department) {
        return departmentService.createDepartment(department);
    }

    @PostMapping("/{id}/employees")
    public ResponseEntity<Employee> addEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        return departmentService.addEmployeeToDepartment(id, employee);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartment(@PathVariable Long id) {
        return departmentService.getDepartmentWithEmployees(id);
    }
}
