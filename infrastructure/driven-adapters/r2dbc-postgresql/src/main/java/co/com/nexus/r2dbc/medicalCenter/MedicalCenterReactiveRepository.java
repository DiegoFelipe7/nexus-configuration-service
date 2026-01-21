package co.com.nexus.r2dbc.medicalCenter;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalCenterReactiveRepository extends ReactiveCrudRepository<MedicalCenter, UUID>, ReactiveQueryByExampleExecutor<MedicalCenter>, ReactiveSortingRepository<MedicalCenter, UUID> {
    Flux<MedicalCenter> findAllBy(Pageable pageable);
    Mono<MedicalCenter> findByNit(String nit);
}
