package co.com.nexus.model.medicalService.gateways;

import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalServiceRepository {
    Mono<PagingResult<MedicalServiceModel>> findAllMedicalService(QueryParams queryParams);

    Mono<MedicalServiceModel> findById(UUID id);

    Mono<MedicalServiceModel> save(MedicalServiceModel medicalService);

    Mono<Void> deleteById(UUID id);
}
