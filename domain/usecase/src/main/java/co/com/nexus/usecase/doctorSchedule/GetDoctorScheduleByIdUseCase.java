package co.com.nexus.usecase.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetDoctorScheduleByIdUseCase implements Function<UUID, Mono<DoctorScheduleModel>> {
    private final DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public Mono<DoctorScheduleModel> apply(UUID id) {
        return doctorScheduleRepository.findById(id);
    }
}