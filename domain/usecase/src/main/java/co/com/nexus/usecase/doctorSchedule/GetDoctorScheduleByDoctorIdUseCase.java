package co.com.nexus.usecase.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetDoctorScheduleByDoctorIdUseCase implements Function<UUID, Flux<DoctorScheduleModel>> {
    private final DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public Flux<DoctorScheduleModel> apply(UUID doctorId) {
        return doctorScheduleRepository.findAllByDoctorId(doctorId);
    }
}