package co.com.nexus.api.insurance;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.insurance.dto.InsuranceRequest;
import co.com.nexus.api.insurance.mapper.InsuranceMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.insurance.CreateInsuranceUseCase;
import co.com.nexus.usecase.insurance.GetAllInsuranceUseCase;
import co.com.nexus.usecase.insurance.GetInsuranceByIdUseCase;
import co.com.nexus.usecase.insurance.UpdateInsuranceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InsuranceHandler {
    private final CreateInsuranceUseCase createInsuranceUseCase;
    private final GetAllInsuranceUseCase getAllInsuranceUseCase;
    private final GetInsuranceByIdUseCase getInsuranceByIdUseCase;
    private final UpdateInsuranceUseCase updateInsuranceUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createInsurance(ServerRequest request) {

        return request.bodyToMono(InsuranceRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createInsuranceUseCase.apply(InsuranceMapper.mapToUserModel(ele)), InsuranceModel.class));
    }

    public Mono<ServerResponse> getAllInsurances(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllInsuranceUseCase.apply(QueryParamsMapper.mapToQueryParams(request)), PagingResult.class);
    }

    public Mono<ServerResponse> getInsuranceById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getInsuranceByIdUseCase.apply(UUID.fromString(id)), InsuranceModel.class);
    }

    public Mono<ServerResponse> updateInsurance(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(InsuranceRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateInsuranceUseCase.apply(UUID.fromString(id), InsuranceMapper.mapToUserModel(ele)), InsuranceModel.class));
    }
}
