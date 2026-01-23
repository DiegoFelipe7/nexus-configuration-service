package co.com.nexus.usecase.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllDoctorScheduleUseCase implements Function<QueryParams, Mono<PagingResult<DoctorScheduleModel>>> {
    private final DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public Mono<PagingResult<DoctorScheduleModel>> apply(QueryParams queryParams) {
        return doctorScheduleRepository.findAll(queryParams);
    }
}