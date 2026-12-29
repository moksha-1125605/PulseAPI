package com.pulseapi.service;

import com.pulseapi.dto.EndpointRequestDTO;
import com.pulseapi.dto.EndpointResponseDTO;
import com.pulseapi.mapper.MonitoredEndpointMapper;
import com.pulseapi.entity.MonitoredEndpoint;
import com.pulseapi.exception.EndpointNotFoundException;
import com.pulseapi.repository.MonitoredEndpointRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MonitoredEndpointService {
    private final  MonitoredEndpointRepository repository;
    public MonitoredEndpointService(MonitoredEndpointRepository repository){
        this.repository = repository;
    }   

    //Create an Endpoint
    public EndpointResponseDTO saveEndpoint(EndpointRequestDTO dto){
        MonitoredEndpoint endpoint = MonitoredEndpointMapper.toEntity(dto);
        MonitoredEndpoint savedEndpoint = repository.save(endpoint);
        return MonitoredEndpointMapper.toResponseDTO(savedEndpoint);
    }

    //Get All Endpoints
    public List<EndpointResponseDTO> getAllEndpoints() {
        return repository.findAll()
                 .stream()
                 .map(MonitoredEndpointMapper::toResponseDTO)
                 .toList();
    }

    //Get Endpoint by ID
    public EndpointResponseDTO getEndpointById(Long id) {
        MonitoredEndpoint endpoint = repository.findById(id)
                .orElseThrow(() ->
                        new EndpointNotFoundException("Endpoint with ID " + id + " not found"));
        
        return MonitoredEndpointMapper.toResponseDTO(endpoint);
    }

    //Delete by Endpoint ID
    public void deleteEndpoint(Long id) {
         MonitoredEndpoint endpoint = repository.findById(id)
            .orElseThrow(() ->
                    new EndpointNotFoundException(
                            "Endpoint with ID " + id + " not found"
                    )
            );
        repository.delete(endpoint);
    }

    //Update Endpoint
    public EndpointResponseDTO updateEndpoint(
        Long id, EndpointRequestDTO dto) {

        MonitoredEndpoint existingEndpoint = repository.findById(id)
                 .orElseThrow(() ->
                         new EndpointNotFoundException("Endpoint with ID " + id + " not found"));

            existingEndpoint.setName(dto.getName());
            existingEndpoint.setUrl(dto.getUrl());
            existingEndpoint.setHttpMethod(dto.getHttpMethod());
            existingEndpoint.setEnabled(dto.isEnabled());

            MonitoredEndpoint updatedEndpoint = repository.save(existingEndpoint);
            return MonitoredEndpointMapper.toResponseDTO(updatedEndpoint);
    }

    public List<EndpointResponseDTO> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(MonitoredEndpointMapper::toResponseDTO)
                .toList();
    }

    public List<EndpointResponseDTO> filterByEnabled(boolean enabled) {
        return repository.findByEnabled(enabled)
                .stream()
                .map(MonitoredEndpointMapper::toResponseDTO)
                .toList();
    }

    public List<EndpointResponseDTO> filterByHttpMethod(String httpMethod) {
        return repository.findByHttpMethodIgnoreCase(httpMethod.trim())
                 .stream()
                 .map(MonitoredEndpointMapper::toResponseDTO)
                 .toList();
    }
}

