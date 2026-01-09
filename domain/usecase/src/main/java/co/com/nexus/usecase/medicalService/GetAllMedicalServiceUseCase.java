package co.com.nexus.usecase.medicalService;

import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllMedicalServiceUseCase implements Function<QueryParams, Mono<PagingResult<MedicalServiceModel>>> {
    private final MedicalServiceRepository medicalServiceRepository;

    @Override
    public Mono<PagingResult<MedicalServiceModel>> apply(QueryParams queryParams) {
        return medicalServiceRepository.findAllMedicalService(queryParams);
    }
}
