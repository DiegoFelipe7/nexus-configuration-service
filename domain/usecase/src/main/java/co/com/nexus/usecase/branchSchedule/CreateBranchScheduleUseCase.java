package co.com.nexus.usecase.branchSchedule;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.branchSchedule.gateways.BranchScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.function.Function;

@RequiredArgsConstructor
public class CreateBranchScheduleUseCase implements Function<BranchScheduleModel, Mono<BranchScheduleModel>> {
    private final BranchScheduleRepository branchScheduleRepository;

    @Override
    public Mono<BranchScheduleModel> apply(BranchScheduleModel branchScheduleModel) {
        return Mono.just(branchScheduleModel)
                .filter(schedule -> schedule.isValidTimeRange())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid time range: start time must be before end time")))
                .filter(schedule -> schedule.isValidSlotMinutes())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid slot minutes: must be between 1 and 480")))
                .map(schedule -> schedule.toBuilder()
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                .flatMap(branchScheduleRepository::save);
    }
}