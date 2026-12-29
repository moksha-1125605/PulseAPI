package com.pulseapi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "monitored_endpoints")
public class MonitoredEndpoint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length=100)
    private String name;
    @Column(nullable = false, length = 500)
    private String url;
    @Column(nullable = false, length = 100)
    private String httpMethod;
    @Column(nullable = false)
    private boolean enabled = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    //Default constructor
    public MonitoredEndpoint(){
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
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
