package co.com.nexus.model.branchSchedule.gateways;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.DayOfWeek;
import java.util.UUID;

public interface BranchScheduleRepository {
    Flux<BranchScheduleModel> findAllById(UUID id);
    
    Mono<BranchScheduleModel> findById(UUID id);
    
    Mono<BranchScheduleModel> save(BranchScheduleModel branchSchedule);
    
    Mono<Void> deleteById(UUID id);
}