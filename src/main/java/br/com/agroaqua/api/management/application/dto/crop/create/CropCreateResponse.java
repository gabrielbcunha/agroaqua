package br.com.agroaqua.api.management.application.dto.crop.create;

import br.com.agroaqua.api.management.domain.crop.Crop;
import java.math.BigDecimal;

public record CropCreateResponse (
        Long id,
        String name,
        String description,
        BigDecimal normalHumidity,
        int standardTimeToGrowInDays
){
    public static CropCreateResponse fromDomain(Crop crop){
        return new CropCreateResponse(
                crop.getId(),
                crop.getName(),
                crop.getDescription(),
                crop.getNormalHumidity(),
                crop.getStandardTimeToGrowInDays()
        );
    }
}
