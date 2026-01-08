package com.employee_service.service;

import com.employee_service.dto.APIResponseDto;
import com.employee_service.dto.DepartmentDto;
import com.employee_service.dto.EmployeeDto;
import com.employee_service.dto.OrganizationDto;
import com.employee_service.entity.Employee;
import com.employee_service.mapper.EmployeeMapper;
import com.employee_service.repository.EmployeeRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;
//     private RestTemplate restTemplate;
    private WebClient webClient;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployeeDtoToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapEmployeeToEmployeeDto(savedEmployee);
    }
    @CircuitBreaker(name = "EMPLOYEE-SERVICE", fallbackMethod = "getEmployeeFallback")
    @Override
    public APIResponseDto getEmployeeById(Long id) {
        Employee employeeById = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id :" + id));
//     ResponseEntity<DepartmentDto>responseEntity= restTemplate.getForEntity("http://localhost:8080/api/departments/"+employeeById.getId(), DepartmentDto.class);
//               DepartmentDto departmentDto=     responseEntity.getBody();
        DepartmentDto departmentDto=webClient.get()
                .uri("http://localhost:8080/api/departments/"+employeeById.getId())
                .retrieve()
                .bodyToMono(DepartmentDto.class).block();
     OrganizationDto organizationDto=webClient.get()
             .uri("http://localhost:8082/api/organizations/" + employeeById.getId())
             .retrieve()
             .bodyToMono(OrganizationDto.class).block();

        EmployeeDto employeeDto = EmployeeMapper.mapEmployeeToEmployeeDto(employeeById);
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setEmployeeDto(employeeDto);
        apiResponseDto.setDepartmentDto(departmentDto);
        apiResponseDto.setOrganizationDto(organizationDto);
        return apiResponseDto;
    }
    public APIResponseDto getEmployeeFallback(Long id, Throwable ex) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeDto employeeDto = EmployeeMapper.mapEmployeeToEmployeeDto(employee);

        DepartmentDto departmentDto = new DepartmentDto();
        OrganizationDto organizationDto=new OrganizationDto();
        departmentDto.setDepartmentName("Default Department");
        departmentDto.setDepartmentCode("N/A");
        departmentDto.setDepartmentDescription("Service down - fallback response");
        organizationDto.setOrganizationName("Default Department");
        organizationDto.setOrganizationCode("N/A");
        organizationDto.setOrganizationDescription("Service down - fallback response");

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployeeDto(employeeDto);
        apiResponseDto.setDepartmentDto(departmentDto);
        apiResponseDto.setOrganizationDto(organizationDto);

        return apiResponseDto;
    }

    @Override

    public List<EmployeeDto> getAllEmployee() {
        List<Employee> getAllEmployee = employeeRepository.findAll();
        return getAllEmployee.stream().map(EmployeeMapper::mapEmployeeToEmployeeDto).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateExistEmployee(EmployeeDto employeeDto, Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("not found :" + id));
        employee.setEmail(employeeDto.getEmail());
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        Employee updatedEmployee = employeeRepository.save(employee);
        EmployeeDto employeeDto1 = EmployeeMapper.mapEmployeeToEmployeeDto(updatedEmployee);
        return employeeDto1;
    }

    @Override
    public void deleteEmployee(Long id) {
            employeeRepository.deleteById(id);
    }
}
