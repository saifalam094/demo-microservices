package com.employee_service.controller;

import com.employee_service.dto.APIResponseDto;
import com.employee_service.dto.EmployeeDto;
import com.employee_service.entity.Employee;
import com.employee_service.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    @PostMapping()
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto employeeDto1 = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(employeeDto1, HttpStatus.OK);


    }

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getEmployeeById(@PathVariable("id") Long employeeId) {
        APIResponseDto apiResponseDto = employeeService.getEmployeeById(employeeId);
        return new ResponseEntity<>(apiResponseDto, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
        List<EmployeeDto> getAllEmployee = employeeService.getAllEmployee();
        return new ResponseEntity<>(getAllEmployee, HttpStatus.OK);
    }
    @PutMapping("{id}")
    public  ResponseEntity<EmployeeDto> updateEmployee(@RequestBody  EmployeeDto employeeDto , @PathVariable Long id){
          EmployeeDto employeeDto1= employeeService.updateExistEmployee(employeeDto ,id);
          return  new ResponseEntity<>(employeeDto1,HttpStatus.OK);
    }
    @DeleteMapping ("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id" ) Long employeeId){
             employeeService.deleteEmployee(employeeId);
             return new ResponseEntity<>("Employee has been deleted",HttpStatus.OK);
    }
}
