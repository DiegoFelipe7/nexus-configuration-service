package co.com.nexus.usecase.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllMedicalCenterBranchesUseCase implements Function<QueryParams, Mono<PagingResult<MedicalCenterBranchesModel>>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<PagingResult<MedicalCenterBranchesModel>> apply(QueryParams queryParams) {
        return medicalCenterBranchesRepository.findAll(queryParams);
    }
}