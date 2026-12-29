package com.pulseapi.mapper;

import com.pulseapi.dto.EndpointRequestDTO;
import com.pulseapi.dto.EndpointResponseDTO;
import com.pulseapi.entity.MonitoredEndpoint;

public class MonitoredEndpointMapper {
    //Convert request DTO into Entity
    public static MonitoredEndpoint toEntity(EndpointRequestDTO dto) {
        MonitoredEndpoint endpoint = new MonitoredEndpoint();
        endpoint.setName(dto.getName());
        endpoint.setUrl(dto.getUrl());
        endpoint.setHttpMethod(dto.getHttpMethod().toUpperCase());
        endpoint.setEnabled(dto.isEnabled());

        return endpoint;
    }
    //Convert Entity into response DTO
    public static EndpointResponseDTO toResponseDTO(MonitoredEndpoint endpoint) {
        return new EndpointResponseDTO(
            endpoint.getId(),
            endpoint.getName(),
            endpoint.getUrl(),
            endpoint.getHttpMethod(),
            endpoint.isEnabled(),
            endpoint.getCreatedAt()
        );
    }
}
