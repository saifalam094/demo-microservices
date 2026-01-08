package com.department_service.service;

import com.department_service.dto.DepartmentDto;

import java.util.List;

public interface DepartmentService {
     DepartmentDto createDepartment(DepartmentDto departmentDto);
     DepartmentDto getDepartmentById(Long id);
     List<DepartmentDto> getAllDepartment();
     void deleteDepartment(Long id);
}
