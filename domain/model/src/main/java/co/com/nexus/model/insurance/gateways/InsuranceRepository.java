package co.com.nexus.model.insurance.gateways;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface InsuranceRepository {
    Mono<PagingResult<InsuranceModel>> findAllInsurance(QueryParams queryParams);

    Mono<InsuranceModel> findById(UUID id);

    Mono<InsuranceModel> save(InsuranceModel insurance);

    Mono<Void> deleteById(UUID id);
}
