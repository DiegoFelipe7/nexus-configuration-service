package co.com.nexus.usecase.specialty;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.model.specialty.gateways.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetSpecialtyByIdUseCase implements Function<UUID, Mono<SpecialtyModel>> {
    private final SpecialtyRepository specialtyRepository;

    @Override
    public Mono<SpecialtyModel> apply(UUID id) {
        return specialtyRepository.findById(id);
    }
}
