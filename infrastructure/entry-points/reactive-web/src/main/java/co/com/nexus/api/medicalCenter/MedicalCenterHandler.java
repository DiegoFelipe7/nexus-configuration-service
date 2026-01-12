package co.com.nexus.api.medicalCenter;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.insurance.dto.InsuranceRequest;
import co.com.nexus.api.insurance.mapper.InsuranceMapper;
import co.com.nexus.api.medicalCenter.dto.MedicalCenterRequest;
import co.com.nexus.api.medicalCenter.mapper.MedicalCenterMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.medicalCenter.CreateMedicalCenterUseCase;
import co.com.nexus.usecase.medicalCenter.GetAllMedicalCenterUseCase;
import co.com.nexus.usecase.medicalCenter.GetMedicalCenterByIdUseCase;
import co.com.nexus.usecase.medicalCenter.UpdateMedicalCenterUseCase;
import co.com.nexus.usecase.medicalService.GetAllMedicalServiceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MedicalCenterHandler {
    private final GetAllMedicalCenterUseCase getAllMedicalCenterUseCase;
    private final GetMedicalCenterByIdUseCase getMedicalCenterByIdUseCase;
    private final CreateMedicalCenterUseCase createMedicalCenterUseCase;
    private final UpdateMedicalCenterUseCase updateMedicalCenterUseCase;
    private final ObjectValidator objectValidator;


    public Mono<ServerResponse> getAllMedicalServices(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllMedicalCenterUseCase.apply(QueryParamsMapper.mapToQueryParams(request)), PagingResult.class);
    }


    public Mono<ServerResponse> getMedicalCenterById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getMedicalCenterByIdUseCase.apply(UUID.fromString(id)), MedicalCenterModel.class);
    }

    public Mono<ServerResponse> createMedicalCenter(ServerRequest request) {
        return request.bodyToMono(MedicalCenterRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createMedicalCenterUseCase.apply(MedicalCenterMapper.mapToMedicalCenterModel(ele)), MedicalCenterModel.class));
    }


    public Mono<ServerResponse> updateMedicalCenter(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(MedicalCenterRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateMedicalCenterUseCase.apply(UUID.fromString(id), MedicalCenterMapper.mapToMedicalCenterModel(ele)), MedicalCenterModel.class));
    }


}
