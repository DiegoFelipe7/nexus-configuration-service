package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.gateways.BranchRepository;
import reactor.core.publisher.Mono;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateBranchUseCase implements Function<BranchModel, Mono<BranchModel>> {
    private final BranchRepository branchRepository;

    @Override
    public Mono<BranchModel> apply(BranchModel branchModel) {
        return branchRepository.save(branchModel);
    }
}