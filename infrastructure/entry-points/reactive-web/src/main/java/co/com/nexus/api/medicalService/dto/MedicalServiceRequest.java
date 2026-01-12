package co.com.nexus.api.medicalService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalServiceRequest {
    private String code;
    private String name;
    private String description;
    private BigDecimal price;
}
