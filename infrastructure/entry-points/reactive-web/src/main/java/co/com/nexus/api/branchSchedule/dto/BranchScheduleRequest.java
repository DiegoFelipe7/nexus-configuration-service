package co.com.nexus.api.branchSchedule.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Solicitud para crear o actualizar un horario de sucursal")
public class BranchScheduleRequest {

    @Schema(description = "ID único del horario (solo para actualizaciones)")
    private UUID id;

    @NotNull(message = "El ID de la sucursal es requerido")
    @Schema(description = "ID único de la sucursal médica", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
    private UUID branchId;

    @NotNull(message = "El día de la semana es requerido")
    @Schema(description = "Día de la semana", example = "MONDAY", required = true, allowableValues = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"})
    private DayOfWeek dayOfWeek;

    @NotNull(message = "La hora de inicio es requerida")
    @Schema(description = "Hora de inicio del horario", example = "08:00", required = true)
    private LocalTime startTime;

    @NotNull(message = "La hora de fin es requerida")
    @Schema(description = "Hora de fin del horario", example = "18:00", required = true)
    private LocalTime endTime;

    @NotNull(message = "Los minutos por slot son requeridos")
    @Min(value = 1, message = "Los minutos por slot deben ser mayor a 0")
    @Max(value = 480, message = "Los minutos por slot no pueden ser mayor a 480 (8 horas)")
    @Schema(description = "Duración en minutos de cada slot de cita", example = "30", required = true)
    private Integer slotMinutes;

    @Schema(description = "Indica si el horario está activo", example = "true", defaultValue = "true")
    private boolean active = true;
}