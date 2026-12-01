package com.project.gatekeeper.management.controller;

import com.project.gatekeeper.management.requestDto.TenantOrganizationRequest;
import com.project.gatekeeper.management.responseDto.OrganizationResponse;
import com.project.gatekeeper.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant/organization")
public class TenantOrganizationController {

    private final OrganizationService organizationService;

    public TenantOrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    //get
    @GetMapping
    public ResponseEntity<OrganizationResponse> getOwnOrganization() {
        return ResponseEntity.ok(organizationService.getOwnOrganization());
    }

    //update --> only name not slug

    @PutMapping
    public ResponseEntity<OrganizationResponse> updateOwnOrganization(
           @Valid @RequestBody TenantOrganizationRequest request) {
        return ResponseEntity.ok(organizationService.updateOwnOrganization(request));
    }

}
