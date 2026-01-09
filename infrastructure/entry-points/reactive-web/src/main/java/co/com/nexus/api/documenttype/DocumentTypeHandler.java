package co.com.nexus.api.documenttype;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.documenttype.dto.DocumentTypeRequest;
import co.com.nexus.api.documenttype.mapper.DocumentTypeMapper;
import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.documenttype.CreateDocumentTypeUseCase;
import co.com.nexus.usecase.documenttype.GetAllDocumentTypeUseCase;
import co.com.nexus.usecase.documenttype.GetDocumentTypeByIdUseCase;
import co.com.nexus.usecase.documenttype.UpdateDocumentTypeUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DocumentTypeHandler {
    private final CreateDocumentTypeUseCase createDocumentTypeUseCase;
    private final GetAllDocumentTypeUseCase getAllDocumentTypeUseCase;
    private final GetDocumentTypeByIdUseCase getDocumentTypeByIdUseCase;
    private final UpdateDocumentTypeUseCase updateDocumentTypeUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createDocumentType(ServerRequest request) {

        return request.bodyToMono(DocumentTypeRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createDocumentTypeUseCase.apply(DocumentTypeMapper.mapToUserModel(ele)), DocumentTypeModel.class));
    }

    public Mono<ServerResponse> getAllDocumentTypes(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllDocumentTypeUseCase.apply(DocumentTypeMapper.mapToQueryParams(request)), PagingResult.class);
    }

    public Mono<ServerResponse> getDocumentTypeById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getDocumentTypeByIdUseCase.apply(UUID.fromString(id)), DocumentTypeModel.class);
    }

    public Mono<ServerResponse> updateDocumentType(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(DocumentTypeRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateDocumentTypeUseCase.apply(UUID.fromString(id), DocumentTypeMapper.mapToUserModel(ele)), DocumentTypeModel.class));
    }
}
