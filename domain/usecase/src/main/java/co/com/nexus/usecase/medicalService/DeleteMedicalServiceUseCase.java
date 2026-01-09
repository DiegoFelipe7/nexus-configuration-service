package co.com.nexus.usecase.medicalService;

import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteMedicalServiceUseCase implements Function<UUID, Mono<Void>> {
    private final MedicalServiceRepository medicalServiceRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return medicalServiceRepository.deleteById(id);
    }
}
