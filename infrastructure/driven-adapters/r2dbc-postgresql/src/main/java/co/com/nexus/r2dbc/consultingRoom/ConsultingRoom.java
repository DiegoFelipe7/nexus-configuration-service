package co.com.nexus.r2dbc.consultingRoom;

import co.com.nexus.model.shared.enums.ConsultingRoomStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Data
@Table(name = "consulting_rooms")
public class ConsultingRoom {
    @Id
    private UUID id;
    private UUID branchId;
    private Integer number;
    private Integer floor;
    private String name;
    private ConsultingRoomStatus status;
    private String searchKey;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}