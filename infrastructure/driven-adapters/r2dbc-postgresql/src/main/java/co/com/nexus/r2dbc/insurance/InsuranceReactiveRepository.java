package co.com.nexus.r2dbc.insurance;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;


public interface InsuranceReactiveRepository extends ReactiveCrudRepository<Insurance, UUID>, ReactiveQueryByExampleExecutor<Insurance>, ReactiveSortingRepository<Insurance, UUID> {
    Flux<Insurance> findAllBy(Pageable pageable);

}
