package com.pulseapi.dto;

import java.time.LocalDateTime;

public class EndpointResponseDTO {
    private Long id;
    private String name;
    private String url;
    private String httpMethod;
    private boolean enabled;
    private LocalDateTime createdAt;

    public EndpointResponseDTO() {
    }

    public EndpointResponseDTO(
            Long id,
            String name,
            String url,
            String httpMethod,
            boolean enabled,
            LocalDateTime createdAt) {

        this.id = id;
        this.name = name;
        this.url = url;
        this.httpMethod = httpMethod;
        this.enabled = enabled;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
