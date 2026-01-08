package com.department_service.service;

import com.department_service.dto.DepartmentDto;
import com.department_service.entity.Department;
import com.department_service.mapper.DepartmentMapper;
import com.department_service.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImpl implements  DepartmentService{
        @Autowired
      private DepartmentRepository departmentRepository;
    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
       Department department= DepartmentMapper.mapDepartmentDtoToDepartment(departmentDto);
             departmentRepository.save(department);
             return  DepartmentMapper.mapDepartmentToDepartmnetDto(department);
    }

    @Override
    public DepartmentDto getDepartmentById(Long id) {
         Department departmentById= departmentRepository.findById(id).orElseThrow(()->new RuntimeException("department not found"));
           return DepartmentMapper.mapDepartmentToDepartmnetDto(departmentById);
    }

    @Override
    public List<DepartmentDto> getAllDepartment() {
           List<Department>getAllDept=  departmentRepository.findAll();
            return getAllDept.stream().map(DepartmentMapper::mapDepartmentToDepartmnetDto).collect(Collectors.toList());
    }

    @Override
    public void deleteDepartment(Long id) {
            departmentRepository.deleteById(id);
    }
}
