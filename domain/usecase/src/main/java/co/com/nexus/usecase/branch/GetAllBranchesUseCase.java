package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.MedicalCenterBranchesModel;
import co.com.nexus.model.branch.gateways.MedicalCenterBranchesRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllBranchesUseCase implements Function<QueryParams, Mono<PagingResult<MedicalCenterBranchesModel>>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<PagingResult<MedicalCenterBranchesModel>> apply(QueryParams queryParams) {
        return medicalCenterBranchesRepository.findAll(queryParams);
    }
}