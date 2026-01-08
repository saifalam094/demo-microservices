package com.organization_service.service;

import com.organization_service.dto.OrganizationDto;
import com.organization_service.entity.Organization;
import com.organization_service.mapper.OrganizationMapper;
import com.organization_service.repository.OrganizationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {
    private final OrganizationRepository organizationRepository;

    @Override
    public OrganizationDto createOrganization(OrganizationDto dto) {
        Organization organization = OrganizationMapper.mapToEntity(dto);
        Organization saved = organizationRepository.save(organization);
        return OrganizationMapper.mapToDto(saved);
    }

    @Override
    public OrganizationDto getOrganizationById(Long id) {
        Organization org = organizationRepository.findById(id).orElseThrow(() -> new RuntimeException("Organization not found"));
        return OrganizationMapper.mapToDto(org);
    }

    @Override
    public List<OrganizationDto> getAllOrganizations() {
        return organizationRepository.findAll().stream().map(OrganizationMapper::mapToDto).collect(Collectors.toList());
    }

    @Override
    public OrganizationDto updateOrganization(Long id, OrganizationDto dto) {
        Organization org = organizationRepository.findById(id).orElseThrow(() -> new RuntimeException("Organization not found"));
        org.setOrganizationName(dto.getOrganizationName());
        org.setOrganizationCode(dto.getOrganizationCode());
        org.setOrganizationDescription(dto.getOrganizationDescription());
        Organization saved = organizationRepository.save(org);
        return OrganizationMapper.mapToDto(saved);
    }

    @Override
    public void deleteOrganization(Long id) {
        organizationRepository.deleteById(id);
    }
}
