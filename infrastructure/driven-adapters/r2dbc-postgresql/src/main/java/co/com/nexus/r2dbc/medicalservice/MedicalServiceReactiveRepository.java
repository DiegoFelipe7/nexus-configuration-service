package co.com.nexus.r2dbc.medicalservice;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface MedicalServiceReactiveRepository extends ReactiveCrudRepository<MedicalService, UUID>, ReactiveQueryByExampleExecutor<MedicalService>, ReactiveSortingRepository<MedicalService, UUID> {
    Flux<MedicalService> findAllBy(Pageable pageable);
}
