package com.department.department.service;

import com.department.department.entity.Department;
import com.department.department.entity.Employee;
import com.department.department.repository.DepartmentRepository;
import com.department.department.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepo;

    @Autowired
    private EmployeeRepository employeeRepo;

    public Department createDepartment(Department department) {
        return departmentRepo.save(department);
    }

    public ResponseEntity<Employee> addEmployeeToDepartment(Long deptId, Employee employee) {
        Optional<Department> optionalDepartment = departmentRepo.findById(deptId);
        if (optionalDepartment.isEmpty()){
            return ResponseEntity.notFound().build();
        }
            Department department = optionalDepartment.get();
        employee.setDepartment(String.valueOf(department));
            department.getEmployees().add(employee);
            departmentRepo.save(department);  // Cascade saves employee too
            return ResponseEntity.ok(employee);
    }

    public ResponseEntity<Department> getDepartmentWithEmployees(Long id) {
        return departmentRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
