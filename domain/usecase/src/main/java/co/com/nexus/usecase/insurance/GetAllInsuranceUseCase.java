package co.com.nexus.usecase.insurance;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.insurance.gateways.InsuranceRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllInsuranceUseCase implements Function<QueryParams, Mono<PagingResult<InsuranceModel>>> {
    private final InsuranceRepository insuranceRepository;

    @Override
    public Mono<PagingResult<InsuranceModel>> apply(QueryParams queryParams) {
        return insuranceRepository.findAllInsurance(queryParams);
    }
}
