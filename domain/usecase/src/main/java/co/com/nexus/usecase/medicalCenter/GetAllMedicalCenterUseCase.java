package co.com.nexus.usecase.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllMedicalCenterUseCase implements Function<QueryParams, Mono<PagingResult<MedicalCenterModel>>> {
    private final MedicalCenterRepository medicalCenterRepository;

    @Override
    public Mono<PagingResult<MedicalCenterModel>> apply(QueryParams queryParams) {
        return medicalCenterRepository.findAll(queryParams);
    }
}
