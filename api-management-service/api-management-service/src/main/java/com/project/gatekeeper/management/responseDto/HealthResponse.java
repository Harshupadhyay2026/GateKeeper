package com.project.gatekeeper.management.responseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter

public class HealthResponse {
    private String status;
    private String serviceName;
    private String serviceDescription;
}
