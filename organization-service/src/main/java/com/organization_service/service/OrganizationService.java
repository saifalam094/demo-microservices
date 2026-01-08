package com.organization_service.service;

import com.organization_service.dto.OrganizationDto;

import java.util.List;

public interface OrganizationService {
    OrganizationDto createOrganization(OrganizationDto dto);
    OrganizationDto getOrganizationById(Long id);
    List<OrganizationDto> getAllOrganizations();
    OrganizationDto updateOrganization(Long id, OrganizationDto dto);
    void deleteOrganization(Long id);
}
