package br.com.agroaqua.api.management.application.dto.plot.create;

import br.com.agroaqua.api.management.domain.plot.Plot;

import java.math.BigDecimal;

public record PlotCreateResponse(
        Long id,
        String code,
        Long cropId,
        BigDecimal length,
        BigDecimal width,
        BigDecimal totalArea,
        BigDecimal usedArea,
        BigDecimal availableArea
) {
    public static PlotCreateResponse fromDomain(Plot plot) {
        return new PlotCreateResponse(
                plot.getId(),
                plot.getCode(),
                plot.getCropId(),
                plot.getLength(),
                plot.getWidth(),
                plot.getTotalArea(),
                plot.getUsedArea(),
                plot.getAvailableArea()
        );
    }
}