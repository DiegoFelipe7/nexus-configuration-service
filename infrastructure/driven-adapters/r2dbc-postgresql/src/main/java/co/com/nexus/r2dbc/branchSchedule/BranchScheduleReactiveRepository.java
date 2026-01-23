package co.com.nexus.r2dbc.branchSchedule;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface BranchScheduleReactiveRepository extends ReactiveCrudRepository<BranchSchedule, UUID>, ReactiveQueryByExampleExecutor<BranchSchedule> {

    Flux<BranchSchedule> findAllByBranchId(UUID branchId);
}