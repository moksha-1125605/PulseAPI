package com.pulseapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EndpointRequestDTO {
    @NotBlank(message = "Endpoint name cannot be empty")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "URL cannot be empty")
    @Size(max = 500, message = "URL cannot exceed 500 characters")
    @Pattern(
        regexp = "^https?://.+",
        message = "URL must start with http:// or https://"
    )
    private String url;

    @NotBlank(message = "HTTP method cannot be empty")
    @Pattern(
        regexp = "GET|POST|PUT|PATCH|DELETE",
        flags = Pattern.Flag.CASE_INSENSITIVE,
        message = "HTTP method must be GET, POST, PUT, PATCH or DELETE"
    )
    private String httpMethod;
    private boolean enabled = true;

    public EndpointRequestDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
