package com.coworkhub.dto;

import com.coworkhub.entity.IncidentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Map;

public final class IncidentDtos {
    private IncidentDtos() {
    }

    public record CreateIncidentRequest(
            @NotNull IncidentType tipo,
            @NotBlank @Size(max = 500) String descripcion
    ) {
    }

    public record IncidentResponse(
            Long id,
            Long reservaId,
            IncidentType tipo,
            String descripcion,
            LocalDateTime fecha
    ) {
    }

    public record IncidentSummary(
            Long salaId,
            long total,
            Map<IncidentType, Long> porTipo
    ) {
    }
}
