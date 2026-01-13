package co.com.nexus.model.medicalCenterBranches.gateways;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalCenterBranchesRepository {
    Mono<PagingResult<MedicalCenterBranchesModel>> findAll(QueryParams queryParams);
    
    Mono<MedicalCenterBranchesModel> findById(UUID id);
    
    Mono<MedicalCenterBranchesModel> save(MedicalCenterBranchesModel medicalCenterBranches);
    
    Mono<Void> deleteById(UUID id);
}
