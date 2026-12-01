package com.project.gatekeeper.management.repository;

import com.project.gatekeeper.management.entity.ApiRoute;
import com.project.gatekeeper.management.entity.OrganizationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApiRouteRepository extends JpaRepository<ApiRoute,Long> {

    boolean existsByOrganizationIdAndRouteId(Long organizationId, String routeId);

    List<ApiRoute> findAllByOrganizationId(Long organizationId);

    List<ApiRoute> findAllByActiveTrueAndOrganizationStatus(OrganizationStatus status);

   Optional<ApiRoute> findByIdAndOrganizationId(Long id, Long organizationId);
}

