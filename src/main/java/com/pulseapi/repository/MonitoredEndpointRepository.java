package com.pulseapi.repository;

import com.pulseapi.entity.MonitoredEndpoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonitoredEndpointRepository 
    extends JpaRepository<MonitoredEndpoint, Long> {
        List<MonitoredEndpoint> findByNameContainingIgnoreCase(String name);
        List<MonitoredEndpoint> findByEnabled(boolean enabled);
        List<MonitoredEndpoint> findByHttpMethodIgnoreCase(String httpMethod);
}

