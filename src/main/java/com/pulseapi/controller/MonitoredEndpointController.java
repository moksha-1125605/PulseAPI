
package com.pulseapi.controller;

import com.pulseapi.dto.EndpointRequestDTO;
import com.pulseapi.dto.EndpointResponseDTO;
import com.pulseapi.service.MonitoredEndpointService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/endpoints")
public class MonitoredEndpointController {

    private final MonitoredEndpointService service;

    public MonitoredEndpointController(MonitoredEndpointService service) {
        this.service = service;
    }

    // Create Endpoint
    @PostMapping
    public ResponseEntity<EndpointResponseDTO> createEndpoint(
            @Valid @RequestBody EndpointRequestDTO dto) {

        EndpointResponseDTO savedEndpoint = service.saveEndpoint(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedEndpoint);
    }

    // Get All Endpoints
    @GetMapping
    public ResponseEntity<List<EndpointResponseDTO>> getAllEndpoints() {

        return ResponseEntity.ok(service.getAllEndpoints());
    }

    // Get Endpoint By ID
    @GetMapping("/{id}")
    public ResponseEntity<EndpointResponseDTO> getEndpointById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getEndpointById(id));
    }

    // Update Endpoint
    @PutMapping("/{id}")
    public ResponseEntity<EndpointResponseDTO> updateEndpoint(
            @PathVariable Long id,
            @Valid @RequestBody EndpointRequestDTO dto) {

        return ResponseEntity.ok(service.updateEndpoint(id, dto));
    }

    // Delete Endpoint
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEndpoint(
            @PathVariable Long id) {

        service.deleteEndpoint(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<EndpointResponseDTO>> searchByName(@RequestParam @jakarta.validation.constraints.NotBlank String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }
    

    @GetMapping("/filter/status")
    public ResponseEntity<List<EndpointResponseDTO>> filterByEnabled(@RequestParam boolean enabled) {
        return ResponseEntity.ok(service.filterByEnabled(enabled));
    }
    
    @GetMapping("/filter/method")
    public ResponseEntity<List<EndpointResponseDTO>> filterByHttpMethod(@RequestParam String httpMethod) {
        return ResponseEntity.ok(service.filterByHttpMethod(httpMethod));
    }
    
}
