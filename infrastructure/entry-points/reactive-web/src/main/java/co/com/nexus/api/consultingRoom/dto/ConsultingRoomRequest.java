package co.com.nexus.api.consultingRoom.dto;

import co.com.nexus.model.shared.enums.ConsultingRoomStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ConsultingRoomRequest {
    
    @NotNull(message = "El ID del centro médico es obligatorio")
    private UUID branchId;
    @NotNull(message = "El nombre del consultorio médico es obligatorio")
    private String name;
    @NotNull(message = "El número de sala es obligatorio")
    @Min(value = 1, message = "El número de sala debe ser mayor a 0")
    private Integer number;
    @NotNull(message = "El piso es obligatorio")
    @Min(value = 1, message = "El piso debe ser mayor a 0")
    private Integer floor;
    @NotNull(message = "El estado es obligatorio")
    private ConsultingRoomStatus status;
}