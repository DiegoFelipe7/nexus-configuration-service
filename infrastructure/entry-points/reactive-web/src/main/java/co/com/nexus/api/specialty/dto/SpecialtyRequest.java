package co.com.nexus.api.specialty.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Solicitud para crear una especialidad médica")
public class SpecialtyRequest {
    @NotNull(message = "El código de la especialidad es requerido")
    @Schema(description = "Código único de la especialidad", example = "CARDIO", required = true)
    private String code;
    @NotNull(message = "El nombre de la especialidad es requerido")
    @Schema(description = "Nombre de la especialidad", example = "Cardiología")
    private String name;
    @Schema(description = "Indica si el la especialidad está activo", example = "true", defaultValue = "true")
    private boolean active = true;
}
