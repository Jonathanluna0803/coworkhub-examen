package com.coworkhub.controller;

import com.coworkhub.dto.IncidentDtos.CreateIncidentRequest;
import com.coworkhub.dto.IncidentDtos.IncidentResponse;
import com.coworkhub.dto.IncidentDtos.IncidentSummary;
import com.coworkhub.service.IncidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Incidencias", description = "Reporte y consulta de incidencias de salas")
public class IncidentController {
    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping("/reservas/{id}/incidencia")
    @PreAuthorize("hasRole('MEMBER')")
    @Operation(summary = "Reportar una incidencia sobre una reserva propia")
    public ResponseEntity<IncidentResponse> report(@PathVariable Long id, @Valid @RequestBody CreateIncidentRequest request, Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.report(id, request, authentication));
    }

    @GetMapping("/salas/{id}/incidencias")
    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @Operation(summary = "Listar incidencias de una sala")
    public List<IncidentResponse> list(@PathVariable Long id) {
        return service.listByRoom(id);
    }

    @GetMapping("/salas/{id}/incidencias/resumen")
    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @Operation(summary = "Consultar el total de incidencias por tipo de una sala")
    public IncidentSummary summary(@PathVariable Long id) {
        return service.summaryByRoom(id);
    }
}
