package co.com.nexus.api.medicalCenterBranches;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.medicalCenterBranches.dto.MedicalCenterBranchesRequest;
import co.com.nexus.api.medicalCenterBranches.mapper.MedicalCenterBranchesMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.medicalCenterBranches.CreateMedicalCenterBranchesUseCase;
import co.com.nexus.usecase.medicalCenterBranches.DeleteMedicalCenterBranchesUseCase;
import co.com.nexus.usecase.medicalCenterBranches.GetAllMedicalCenterBranchesUseCase;
import co.com.nexus.usecase.medicalCenterBranches.GetMedicalCenterBranchesByIdUseCase;
import co.com.nexus.usecase.medicalCenterBranches.UpdateMedicalCenterBranchesUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MedicalCenterBranchesHandler {
    private final CreateMedicalCenterBranchesUseCase createMedicalCenterBranchesUseCase;
    private final GetAllMedicalCenterBranchesUseCase getAllMedicalCenterBranchesUseCase;
    private final GetMedicalCenterBranchesByIdUseCase getMedicalCenterBranchesByIdUseCase;
    private final UpdateMedicalCenterBranchesUseCase updateMedicalCenterBranchesUseCase;
    private final DeleteMedicalCenterBranchesUseCase deleteMedicalCenterBranchesUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createMedicalCenterBranches(ServerRequest request) {
        return request.bodyToMono(MedicalCenterBranchesRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createMedicalCenterBranchesUseCase.apply(
                                MedicalCenterBranchesMapper.mapToModel(req)), 
                                MedicalCenterBranchesModel.class));
    }

    public Mono<ServerResponse> getAllMedicalCenterBranches(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllMedicalCenterBranchesUseCase.apply(
                        QueryParamsMapper.mapToQueryParams(request)), 
                        PagingResult.class);
    }

    public Mono<ServerResponse> getMedicalCenterBranchesById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getMedicalCenterBranchesByIdUseCase.apply(UUID.fromString(id)), 
                        MedicalCenterBranchesModel.class);
    }

    public Mono<ServerResponse> updateMedicalCenterBranches(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(MedicalCenterBranchesRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateMedicalCenterBranchesUseCase.apply(
                                UUID.fromString(id), 
                                MedicalCenterBranchesMapper.mapToModel(req)), 
                                MedicalCenterBranchesModel.class));
    }

    public Mono<ServerResponse> deleteMedicalCenterBranches(ServerRequest request) {
        String id = request.pathVariable("id");
        return deleteMedicalCenterBranchesUseCase.apply(UUID.fromString(id))
                .then(ServerResponse.noContent().build());
    }
}