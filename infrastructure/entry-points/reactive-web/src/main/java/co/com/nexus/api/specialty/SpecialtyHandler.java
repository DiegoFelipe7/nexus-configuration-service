package co.com.nexus.api.specialty;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.specialty.dto.SpecialtyRequest;
import co.com.nexus.api.specialty.mapper.SpecialtyMapper;
import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.usecase.specialty.CreateSpecialtyUseCase;
import co.com.nexus.usecase.specialty.GetSpecialtyByIdUseCase;
import co.com.nexus.usecase.specialty.UpdateSpecialtyUseCase;
import co.com.nexus.usecase.specialty.DeleteSpecialtyUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SpecialtyHandler {
    private final CreateSpecialtyUseCase createSpecialtyUseCase;
    private final GetSpecialtyByIdUseCase getSpecialtyByIdUseCase;
    private final UpdateSpecialtyUseCase updateSpecialtyUseCase;
    private final DeleteSpecialtyUseCase deleteSpecialtyUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createSpecialty(ServerRequest request) {
        return request.bodyToMono(SpecialtyRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createSpecialtyUseCase.apply(SpecialtyMapper.toModel(req)), SpecialtyModel.class));
    }

    public Mono<ServerResponse> getSpecialtyById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getSpecialtyByIdUseCase.apply(UUID.fromString(id)), SpecialtyModel.class);
    }

    public Mono<ServerResponse> updateSpecialty(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(SpecialtyRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateSpecialtyUseCase.apply(UUID.fromString(id), SpecialtyMapper.toModel(req)), SpecialtyModel.class));
    }

    public Mono<ServerResponse> deleteSpecialty(ServerRequest request) {
        String id = request.pathVariable("id");
        return deleteSpecialtyUseCase.apply(UUID.fromString(id))
                .then(ServerResponse.noContent().build());
    }
}
