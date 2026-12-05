package br.com.agroaqua.api.management.application.dto.handling.create;

import br.com.agroaqua.api.management.domain.handling.Handling;
import br.com.agroaqua.api.management.domain.handling.HandlingCategory;

import java.time.LocalDateTime;

public record HandlingCreateResponse(
        Long id,
        Long employeeId,
        Long plotId,
        HandlingCategory category,
        String description,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime
) {
    public static HandlingCreateResponse fromDomain(Handling handling) {
        return new HandlingCreateResponse(
                handling.getId(),
                handling.getEmployeeId(),
                handling.getPlotId(),
                handling.getCategory(),
                handling.getDescription(),
                handling.getStartDateTime(),
                handling.getEndDateTime()
        );
    }

}