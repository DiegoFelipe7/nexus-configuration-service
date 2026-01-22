package co.com.nexus.model.branchSchedule;

import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BranchScheduleModel {
    private UUID id;
    private UUID branchId;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public String generateSearchKey() {
        return String.format("%s|%s|%s-%s", 
                branchId.toString(), 
                dayOfWeek.name(), 
                startTime.toString(), 
                endTime.toString()).toLowerCase();
    }

    public boolean isValidTimeRange() {
        return startTime != null && endTime != null && startTime.isBefore(endTime);
    }

}