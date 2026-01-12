package co.com.nexus.api.medicalService;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.medicalService.dto.MedicalServiceRequest;
import co.com.nexus.api.medicalService.mapper.MedicalServiceMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.medicalService.CreateMedicalServiceUseCase;
import co.com.nexus.usecase.medicalService.GetAllMedicalServiceUseCase;
import co.com.nexus.usecase.medicalService.GetMedicalServiceByIdUseCase;
import co.com.nexus.usecase.medicalService.UpdateMedicalServiceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MedicalServiceHandler {
    private final CreateMedicalServiceUseCase createMedicalServiceUseCase;
    private final GetAllMedicalServiceUseCase getAllMedicalServiceUseCase;
    private final GetMedicalServiceByIdUseCase getMedicalServiceByIdUseCase;
    private final UpdateMedicalServiceUseCase updateMedicalServiceUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createMedicalService(ServerRequest request) {

        return request.bodyToMono(MedicalServiceRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createMedicalServiceUseCase.apply(MedicalServiceMapper.mapToUserModel(ele)), MedicalServiceModel.class));
    }

    public Mono<ServerResponse> getAllMedicalServices(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllMedicalServiceUseCase.apply(QueryParamsMapper.mapToQueryParams(request)), PagingResult.class);
    }

    public Mono<ServerResponse> getMedicalServiceById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getMedicalServiceByIdUseCase.apply(UUID.fromString(id)), MedicalServiceModel.class);
    }

    public Mono<ServerResponse> updateMedicalService(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(MedicalServiceRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateMedicalServiceUseCase.apply(UUID.fromString(id), MedicalServiceMapper.mapToUserModel(ele)), MedicalServiceModel.class));
    }
}
