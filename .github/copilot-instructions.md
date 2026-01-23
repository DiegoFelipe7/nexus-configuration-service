# Nexus Medical Configuration Service - Copilot Instructions

## Información del Proyecto

**Nexus Medical Configuration Service** es un microservicio desarrollado en **Java 17** con **Spring WebFlux** siguiendo una **arquitectura hexagonal (Ports & Adapters)** completamente **reactiva**.

### Tecnologías Principales
- **Java 17**
- **Spring WebFlux** (Reactivo)
- **R2DBC PostgreSQL** (Base de datos reactiva)
- **Project Reactor** (Mono/Flux)
- **Lombok** (Reducir boilerplate)
- **Gradle** (Build tool)
- **JUnit 5** (Testing)

---

## Arquitectura del Sistema

### Estructura de Módulos

El proyecto está organizado en **módulos Gradle** que implementan la arquitectura hexagonal:

```
nexus-configuration-service/
├── applications/
│   └── app-service/                    # Aplicación principal, configuración Spring
├── domain/
│   ├── model/                          # Entidades, Value Objects, Gateways ├──
│   └── usecase/                        # Casos de uso (lógica de aplicación)
└── infrastructure/
    ├── driven-adapters/
    │   └── r2dbc-postgresql/           # Implementación de repositorios
    └── entry-points/
        └── reactive-web/               # Controllers reactivos (WebFlux)
```

---

## Principios de Arquitectura

### 1️⃣ **Domain Layer** (Núcleo del sistema)
- **Ubicación**: `/domain/model/` y `/domain/usecase/`
- **No depende** de frameworks ni infraestructura
- **Contiene**:
  - **Modelos de dominio** (`*Model.java`)
  - **Gateways/Repositories** (interfaces en `gateways/`)
  - **Casos de uso** (`*UseCase.java`)
  - **Enums y constantes** compartidas

### 2️⃣ **Infrastructure Layer**

#### **Driven Adapters** (`/infrastructure/driven-adapters/`)
- **R2DBC PostgreSQL**: Implementan los gateways del dominio
- **Clases principales**:
  - Entidades R2DBC (`*Entity.java` o sin sufijo)
  - Mappers (`*Mapper.java`)
  - Repository adapters (`*ReactiveRepositoryAdapter.java`)
  - Repositorios Spring Data (`*ReactiveRepository.java`)

#### **Entry Points** (`/infrastructure/entry-points/`)
- **Reactive Web**: Handlers y routers para endpoints REST
- **Clases principales**:
  - Handlers (`*Handler.java`)
  - DTOs (`dto/`)
  - Mappers de API (`*Mapper.java`)
  - Routers (`*Router.java`)

---

## Convenciones de Código

### Patrones de Naming

#### **Modelos de Dominio**
```java
@Builder(toBuilder = true)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MedicalServiceModel {
    private UUID id;
    private String code;
    private String name;
    private String description;
    private boolean active;
    private String searchKey;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    
    public String generateSearchKey() {
        return String.format("%s|%s|%s", code, name, description).toLowerCase();
    }
}
```

#### **Gateways/Repositories**
```java
public interface DocumentTypeRepository {
    Mono<PagingResult<DocumentTypeModel>> findAll(QueryParams queryParams);
    Mono<DocumentTypeModel> findById(UUID id);
    Mono<DocumentTypeModel> save(DocumentTypeModel entity);
    Mono<Void> deleteById(UUID id);
}
```

#### **Casos de Uso**
```java
@RequiredArgsConstructor
public class CreateDocumentTypeUseCase implements Function<DocumentTypeModel, Mono<DocumentTypeModel>> {
    private final DocumentTypeRepository repository;
    
    @Override
    public Mono<DocumentTypeModel> apply(DocumentTypeModel model) {
        return repository.save(model);
    }
}
```

#### **Entry Points (Handlers)**
```java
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
                    .body(createDocumentTypeUseCase.apply(DocumentTypeMapper.toModel(ele)), DocumentTypeModel.class));
  }

  public Mono<ServerResponse> getAllDocumentTypes(ServerRequest request) {
    return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(getAllDocumentTypeUseCase.apply(QueryParamsMapper.mapToQueryParams(request)), PagingResult.class);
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
                    .body(updateDocumentTypeUseCase.apply(UUID.fromString(id), DocumentTypeMapper.toModel(ele)), DocumentTypeModel.class));
  }
}
```

#### **Driven Adapters**
```java
@Repository
public class DocumentTypeReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        DocumentTypeModel, DocumentType, UUID, DocumentTypeReactiveRepository
        > implements DocumentTypeRepository {


    public DocumentTypeReactiveRepositoryAdapter(DocumentTypeReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, DocumentTypeModel.DocumentTypeModelBuilder.class).build());
        this.template = template;
    }
    
    @Override
    public Mono<DocumentTypeModel> save(DocumentTypeModel model) {
        return repository.save(DocumentTypeMapper.mapToEntity(model))
                .map(DocumentTypeMapper::mapToModel);
    }
}
```

---

## Reglas de Implementación

### **Modelos de Dominio**
- ✅ Usar `@Builder(toBuilder = true)` para inmutabilidad
- ✅ Incluir `generateSearchKey()` para búsquedas
- ✅ Usar `UUID` como identificador
- ✅ Fechas: `LocalDate`, `LocalDateTime`, `LocalTime`
- ✅ Validaciones de negocio (ej: `isValidTimeRange()`)
- ❌ No dependencias de Spring o frameworks

### **Casos de Uso**
- ✅ Implementar interfaces funcionales (`Function`, `BiFunction`)
- ✅ Usar `@RequiredArgsConstructor` para inyección
- ✅ Retornar tipos reactivos (`Mono`, `Flux`)
- ✅ Validaciones y lógica de negocio
- ❌ No acceso directo a driven adapters

### **Entry Points**
- ✅ Handlers con `@Component`
- ✅ Validación con `ObjectValidator`
- ✅ Mapeo DTO ↔ Model
- ✅ Respuestas HTTP reactivas
- ❌ No lógica de negocio en handlers

### **Driven Adapters**
- ✅ Extender `ReactiveAdapterOperations` cuando sea posible
- ✅ Usar Spring Data R2DBC
- ✅ Implementar mappers bidireccionales
- ✅ Manejo de excepciones con `NexusException`
- ✅ `@Transactional` para operaciones complejas

---

## Estructura de Paginación

```java
// QueryParams estándar
public class QueryParams {
    private Integer page = 0;
    private Integer size = 10;
    private String sortField = "";
    private String searchKey = "";
    private SortOrder sortOrder = SortOrder.ASCENDING;
}

// Resultado paginado
public record PagingResult<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {}
```

---

## Manejo de Errores

```java
// Excepción personalizada del dominio
public class NexusException extends RuntimeException {
    private final int httpStatus;
    
    public NexusException(String message, int httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}

// Uso en repositorios
return repository.findById(id)
    .switchIfEmpty(Mono.error(new NexusException("ENTITY NOT FOUND", HttpStatus.NOT_FOUND)));
```

---

## Módulos Existentes

El sistema actualmente maneja las siguientes entidades:

1. **Medical Centers** - Centros médicos
2. **Medical Center Branches** - Sucursales de centros médicos  
3. **Document Types** - Tipos de documentos
4. **Insurance** - Seguros médicos
5. **Medical Services** - Servicios médicos
6. **Consulting Rooms** - Salas de consulta
7. **Branch Schedules** - Horarios de sucursales
8. **Doctor Schedules** - Horarios de doctores

Cada módulo sigue la estructura:
```
domain/model/[entity]/
├── [Entity]Model.java
├── gateways/[Entity]Repository.java

domain/usecase/[entity]/
├── Create[Entity]UseCase.java
├── Get[Entity]ByIdUseCase.java
├── GetAll[Entity]UseCase.java
├── Update[Entity]UseCase.java
├── Delete[Entity]UseCase.java

infrastructure/driven-adapters/r2dbc-postgresql/src/main/java/co/com/nexus/r2dbc/[entity]/
├── [Entity].java                           # Entidad R2DBC
├── [Entity]ReactiveRepository.java         # Spring Data Repository
├── [Entity]ReactiveRepositoryAdapter.java  # Implementación del gateway
└── mapper/[Entity]Mapper.java              # Entity ↔ Model mapper

infrastructure/entry-points/reactive-web/src/main/java/co/com/nexus/api/[entity]/
├── [Entity]Handler.java                    # Handler reactivo
├── [Entity]Router.java                     # Definición de rutas
├── dto/[Entity]Request.java               # DTO de request
└── mapper/[Entity]Mapper.java             # DTO ↔ Model mapper
```

---

**¡Sigue estas instrucciones para mantener consistencia y calidad en el desarrollo del Nexus Medical Configuration Service!**