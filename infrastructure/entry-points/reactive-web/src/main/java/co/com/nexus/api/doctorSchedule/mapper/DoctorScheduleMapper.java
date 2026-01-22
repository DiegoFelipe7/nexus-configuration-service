package co.com.nexus.api.doctorSchedule.mapper;

import co.com.nexus.api.doctorSchedule.dto.DoctorScheduleRequest;
import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;

import java.time.LocalDateTime;
import java.util.UUID;

public class DoctorScheduleMapper {

    public static DoctorScheduleModel mapToModel(DoctorScheduleRequest request) {
        return DoctorScheduleModel.builder()
                .id(request.getId())
                .doctorId(request.getDoctorId())
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .active(request.isActive())
                .build();
    }
}