package co.com.nexus.r2dbc.branch;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface BranchReactiveRepository extends ReactiveCrudRepository<Branch, UUID>, ReactiveQueryByExampleExecutor<Branch>, ReactiveSortingRepository<Branch, UUID> {
    Flux<Branch> findAllBy(Pageable pageable);
}