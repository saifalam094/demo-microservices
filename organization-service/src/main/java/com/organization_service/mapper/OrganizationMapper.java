package com.organization_service.mapper;

import com.organization_service.dto.OrganizationDto;
import com.organization_service.entity.Organization;

public class OrganizationMapper {
    public static Organization mapToEntity(OrganizationDto dto){
        return Organization.builder()
                .id(dto.getId())
                .organizationName(dto.getOrganizationName())
                .organizationCode(dto.getOrganizationCode())
                .organizationDescription(dto.getOrganizationDescription())
                .build();
    }

    public static OrganizationDto mapToDto(Organization org){
        return new OrganizationDto(org.getId(), org.getOrganizationName(), org.getOrganizationCode(), org.getOrganizationDescription());
    }
}
