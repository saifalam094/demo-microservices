package com.employee_service.mapper;

import com.employee_service.dto.EmployeeDto;
import com.employee_service.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mapEmployeeToEmployeeDto(Employee employee) {
        return new EmployeeDto(employee.getId(), employee.getFirstName(),
                employee.getLastName(), employee.getEmail());
    }

    public static Employee mapToEmployeeDtoToEmployee(EmployeeDto employeeDto) {
        return new Employee(employeeDto.getId(),
                employeeDto.getFirstName(), employeeDto.getLastName(), employeeDto.getEmail());
    }
}
