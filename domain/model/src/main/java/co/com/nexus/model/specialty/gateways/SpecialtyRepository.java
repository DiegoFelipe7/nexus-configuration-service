package co.com.nexus.model.specialty.gateways;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;
import java.util.UUID;

public interface SpecialtyRepository {
    Mono<PagingResult<SpecialtyModel>> findAll(QueryParams queryParams);
    Mono<SpecialtyModel> findById(UUID id);
    Mono<SpecialtyModel> save(SpecialtyModel specialty);
    Mono<Void> deleteById(UUID id);
}
