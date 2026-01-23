package co.com.nexus.model.branch.gateways;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface BranchRepository {
    Flux<BranchModel> findAll();
    Mono<BranchModel> findById(UUID id);
    Mono<BranchModel> save(BranchModel branch);
    Mono<Void> deleteById(UUID id);
}
