package co.com.nexus.r2dbc.branchSchedule.mapper;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.r2dbc.branchSchedule.BranchSchedule;

import java.util.List;
import java.util.stream.Collectors;

public class BranchScheduleMapper {

    public static BranchScheduleModel mapToModel(BranchSchedule entity) {
        if (entity == null) {
            return null;
        }
        return BranchScheduleModel.builder()
                .id(entity.getId())
                .branchId(entity.getBranchId())
                .dayOfWeek(entity.getDayOfWeek())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .slotMinutes(entity.getSlotMinutes())
                .active(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static BranchSchedule mapToEntity(BranchScheduleModel model) {
        if (model == null) {
            return null;
        }
        return BranchSchedule.builder()
                .id(model.getId())
                .branchId(model.getBranchId())
                .dayOfWeek(model.getDayOfWeek())
                .startTime(model.getStartTime())
                .endTime(model.getEndTime())
                .slotMinutes(model.getSlotMinutes())
                .active(model.isActive())
                .createdAt(model.getCreatedAt())
                .updatedAt(model.getUpdatedAt())
                .build();
    }

    public static List<BranchScheduleModel> mapToModelList(List<BranchSchedule> entities) {
        if (entities == null) {
            return List.of();
        }
        return entities.stream()
                .map(BranchScheduleMapper::mapToModel)
                .collect(Collectors.toList());
    }
}