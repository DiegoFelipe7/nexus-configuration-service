package co.com.nexus.model.medicalCenter.gateways;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalCenterRepository {
    Mono<PagingResult<MedicalCenterModel>> findAll(QueryParams queryParams);
    Mono<MedicalCenterModel> findById(UUID id);
    Mono<MedicalCenterModel> save(MedicalCenterModel medicalCenterModel);
    Mono<MedicalCenterModel> findByNit(String nit);
}
