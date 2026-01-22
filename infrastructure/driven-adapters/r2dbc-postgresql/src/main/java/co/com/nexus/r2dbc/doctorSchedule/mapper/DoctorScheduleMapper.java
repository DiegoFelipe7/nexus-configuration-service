package co.com.nexus.r2dbc.doctorSchedule.mapper;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.r2dbc.doctorSchedule.DoctorSchedule;

import java.util.List;
import java.util.stream.Collectors;

public class DoctorScheduleMapper {

    public static DoctorScheduleModel mapToModel(DoctorSchedule entity) {
        if (entity == null) {
            return null;
        }
        return DoctorScheduleModel.builder()
                .id(entity.getId())
                .doctorId(entity.getDoctorId())
                .dayOfWeek(entity.getDayOfWeek())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .slotMinutes(entity.getSlotMinutes())
                .active(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static DoctorSchedule mapToEntity(DoctorScheduleModel model) {
        if (model == null) {
            return null;
        }
        return DoctorSchedule.builder()
                .id(model.getId())
                .doctorId(model.getDoctorId())
                .dayOfWeek(model.getDayOfWeek())
                .startTime(model.getStartTime())
                .endTime(model.getEndTime())
                .slotMinutes(model.getSlotMinutes())
                .active(model.isActive())
                .createdAt(model.getCreatedAt())
                .updatedAt(model.getUpdatedAt())
                .build();
    }

    public static List<DoctorScheduleModel> mapToModelList(List<DoctorSchedule> entities) {
        if (entities == null) {
            return List.of();
        }
        return entities.stream()
                .map(DoctorScheduleMapper::mapToModel)
                .collect(Collectors.toList());
    }
}