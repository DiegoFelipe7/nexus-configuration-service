package co.com.nexus.api.branchSchedule.mapper;

import co.com.nexus.api.branchSchedule.dto.BranchScheduleRequest;
import co.com.nexus.model.branchSchedule.BranchScheduleModel;

import java.time.LocalDateTime;
import java.util.UUID;

public final class BranchScheduleMapper {

    private BranchScheduleMapper() {
        throw new IllegalStateException("Utility class");
    }
    public static BranchScheduleModel mapToModel(BranchScheduleRequest request) {
        return BranchScheduleModel.builder()
                .id(request.getId())
                .branchId(request.getBranchId())
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .active(request.isActive())
                .build();
    }


}