package co.com.nexus.model.consultingRoom;

import co.com.nexus.model.shared.enums.ConsultingRoomStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ConsultingRoomModel {
    private UUID id;
    private UUID branchId;
    private Integer number;
    private Integer floor;
    private String name;
    private ConsultingRoomStatus status;
    private String searchKey;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public String generateSearchKey() {
        return String.format("%s|%s|%s|%s", number, floor, name, status).toLowerCase();
    }
}