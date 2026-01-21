package co.com.nexus.api.branchSchedule.mapper;

import co.com.nexus.api.branchSchedule.dto.BranchScheduleRequest;
import co.com.nexus.model.branchSchedule.BranchScheduleModel;

import java.time.LocalDateTime;
import java.util.UUID;

public class BranchScheduleMapper {

    public static BranchScheduleModel mapToModel(BranchScheduleRequest request) {
        if (request == null) {
            return null;
        }
        return BranchScheduleModel.builder()
                .id(request.getId())
                .branchId(request.getBranchId())
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .slotMinutes(request.getSlotMinutes())
                .active(request.isActive())
                .build();
    }

    public static BranchScheduleModel mapToModelWithId(BranchScheduleRequest request, UUID id) {
        BranchScheduleModel model = mapToModel(request);
        return model != null ? model.toBuilder().id(id).build() : null;
    }
}