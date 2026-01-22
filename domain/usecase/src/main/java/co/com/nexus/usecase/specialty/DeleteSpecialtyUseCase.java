package co.com.nexus.usecase.specialty;

import co.com.nexus.model.specialty.gateways.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteSpecialtyUseCase implements Function<UUID, Mono<Void>> {
    private final SpecialtyRepository specialtyRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return specialtyRepository.deleteById(id);
    }
}
