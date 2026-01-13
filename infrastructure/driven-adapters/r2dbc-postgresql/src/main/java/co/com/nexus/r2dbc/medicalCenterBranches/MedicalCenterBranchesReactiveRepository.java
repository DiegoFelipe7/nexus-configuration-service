package co.com.nexus.r2dbc.medicalCenterBranches;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface MedicalCenterBranchesReactiveRepository extends ReactiveCrudRepository<MedicalCenterBranches, UUID>, ReactiveQueryByExampleExecutor<MedicalCenterBranches>, ReactiveSortingRepository<MedicalCenterBranches, UUID> {
    Flux<MedicalCenterBranches> findAllBy(Pageable pageable);
}