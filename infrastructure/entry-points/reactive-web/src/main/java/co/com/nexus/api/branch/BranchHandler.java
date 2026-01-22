package co.com.nexus.api.branch;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.branch.dto.BranchRequest;
import co.com.nexus.api.branch.mapper.BranchMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.MedicalCenterBranchesModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.branch.CreateBranchUseCase;
import co.com.nexus.usecase.branch.DeleteBranchUseCase;
import co.com.nexus.usecase.branch.GetAllBranchesUseCase;
import co.com.nexus.usecase.branch.GetBranchByIdUseCase;
import co.com.nexus.usecase.branch.UpdateBranchUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BranchHandler {
    private final CreateBranchUseCase createBranchUseCase;
    private final GetAllBranchesUseCase getAllBranchesUseCase;
    private final GetBranchByIdUseCase getBranchByIdUseCase;
    private final UpdateBranchUseCase updateBranchUseCase;
    private final DeleteBranchUseCase deleteBranchUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createBranch(ServerRequest request) {
        return request.bodyToMono(BranchRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createBranchUseCase.apply(BranchMapper.toModel(req)), BranchModel.class));
    }

    public Mono<ServerResponse> getAllBranches(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllBranchesUseCase.apply(
                                QueryParamsMapper.mapToQueryParams(request)),
                        PagingResult.class);
    }

    public Mono<ServerResponse> getBranchById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getBranchByIdUseCase.apply(UUID.fromString(id)),
                        BranchModel.class);
    }

    public Mono<ServerResponse> updateBranch(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(BranchRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateBranchUseCase.apply(
                                        UUID.fromString(id),
                                        BranchMapper.toModel(req)),
                                BranchModel.class));
    }

    public Mono<ServerResponse> deleteBranch(ServerRequest request) {
        String id = request.pathVariable("id");
        return deleteBranchUseCase.apply(UUID.fromString(id))
                .then(ServerResponse.noContent().build());
    }
}