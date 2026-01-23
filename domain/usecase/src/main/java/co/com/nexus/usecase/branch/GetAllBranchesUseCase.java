package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.gateways.BranchRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

@RequiredArgsConstructor
public class GetAllBranchesUseCase implements Supplier<Flux<BranchModel>> {
    private final BranchRepository branchRepository;

    @Override
    public Flux<BranchModel> get() {
        return branchRepository.findAll();
    }
}