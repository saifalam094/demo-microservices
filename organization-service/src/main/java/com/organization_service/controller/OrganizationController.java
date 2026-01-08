package com.organization_service.controller;

import com.organization_service.dto.OrganizationDto;
import com.organization_service.service.OrganizationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {
    private final OrganizationService organizationService;

    @PostMapping
    public ResponseEntity<OrganizationDto> create(@RequestBody OrganizationDto dto){
        return new ResponseEntity<>(organizationService.createOrganization(dto), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<OrganizationDto> getById(@PathVariable Long id){
        return new ResponseEntity<>(organizationService.getOrganizationById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<OrganizationDto>> getAll(){
        return new ResponseEntity<>(organizationService.getAllOrganizations(), HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<OrganizationDto> update(@PathVariable Long id, @RequestBody OrganizationDto dto){
        return new ResponseEntity<>(organizationService.updateOrganization(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        organizationService.deleteOrganization(id);
        return new ResponseEntity<>("Organization deleted", HttpStatus.OK);
    }
}
