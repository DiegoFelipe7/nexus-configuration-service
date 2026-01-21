package co.com.nexus.usecase.branchSchedule;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.branchSchedule.gateways.BranchScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.function.Function;

@RequiredArgsConstructor
public class UpdateBranchScheduleUseCase implements Function<BranchScheduleModel, Mono<BranchScheduleModel>> {
    private final BranchScheduleRepository branchScheduleRepository;

    @Override
    public Mono<BranchScheduleModel> apply(BranchScheduleModel branchScheduleModel) {
        return Mono.just(branchScheduleModel)
                .filter(schedule -> schedule.getStartTime().isBefore(schedule.getEndTime()))
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Start time must be before end time")))
                .flatMap(schedule -> {
                    schedule.setUpdatedAt(LocalDateTime.now());
                    return branchScheduleRepository.save(schedule);
                });
    }
}