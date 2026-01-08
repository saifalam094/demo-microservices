package com.department_service.controller;

import com.department_service.dto.DepartmentDto;
import com.department_service.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
       @PostMapping
      public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto){
             DepartmentDto departmentDto1=    departmentService.createDepartment(departmentDto);
                   return new ResponseEntity<>(departmentDto1, HttpStatus.CREATED);

      }
      @GetMapping("{id}")
      ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable("id") Long departmentId){
           DepartmentDto getDepartmentById=    departmentService.getDepartmentById(departmentId);
             return new ResponseEntity<>(getDepartmentById,HttpStatus.OK);
      }
      @GetMapping
      ResponseEntity<List<DepartmentDto>>getAllDept(){
             List<DepartmentDto> getAlldeptFromDb=  departmentService.getAllDepartment();
             return new ResponseEntity<>(getAlldeptFromDb,HttpStatus.OK);

      }
      ResponseEntity<String> deleteByID(@PathVariable("id") Long id){
           departmentService.deleteDepartment(id);
           return new ResponseEntity<>("Department has been deleted : "+id,HttpStatus.OK);
      }
}
