package com.employee_service.service;

import com.employee_service.dto.APIResponseDto;
import com.employee_service.dto.EmployeeDto;
import com.employee_service.entity.Employee;

import java.util.List;

public interface EmployeeService {
          EmployeeDto createEmployee(EmployeeDto employeeDto);
          APIResponseDto getEmployeeById(Long id);
          List<EmployeeDto>getAllEmployee();
          EmployeeDto updateExistEmployee(EmployeeDto employeeDto ,Long id);
          void deleteEmployee(Long id);
}
