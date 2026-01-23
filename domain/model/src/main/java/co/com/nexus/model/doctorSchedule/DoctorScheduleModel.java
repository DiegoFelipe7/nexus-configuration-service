package co.com.nexus.model.doctorSchedule;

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
public class DoctorScheduleModel {
    private UUID id;
    private UUID doctorId;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public String generateSearchKey() {
        return String.format("%s|%s|%s-%s", 
                doctorId.toString(), 
                dayOfWeek.name(), 
                startTime.toString(), 
                endTime.toString()).toLowerCase();
    }

    public boolean isValidTimeRange() {
        return startTime != null && endTime != null && startTime.isBefore(endTime);
    }


}