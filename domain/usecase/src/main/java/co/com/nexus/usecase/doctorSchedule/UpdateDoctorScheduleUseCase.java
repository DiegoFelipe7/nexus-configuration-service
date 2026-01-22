package co.com.nexus.usecase.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.function.Function;

@RequiredArgsConstructor
public class UpdateDoctorScheduleUseCase implements Function<DoctorScheduleModel, Mono<DoctorScheduleModel>> {
    private final DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public Mono<DoctorScheduleModel> apply(DoctorScheduleModel doctorScheduleModel) {
        return Mono.just(doctorScheduleModel)
                .filter(schedule -> schedule.getId() != null)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("ID is required for update")))
                .filter(schedule -> schedule.isValidTimeRange())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid time range: start time must be before end time")))
                .filter(schedule -> schedule.isValidSlotMinutes())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid slot minutes: must be between 1 and 480")))
                .flatMap(schedule -> doctorScheduleRepository.findById(schedule.getId())
                        .switchIfEmpty(Mono.error(new IllegalArgumentException("Doctor schedule not found with id: " + schedule.getId())))
                        .map(existing -> schedule.toBuilder()
                                .createdAt(existing.getCreatedAt())
                                .updatedAt(LocalDateTime.now())
                                .build()))
                .flatMap(doctorScheduleRepository::save);
    }
}