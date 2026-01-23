package co.com.nexus.usecase.specialty;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.model.specialty.gateways.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateSpecialtyUseCase implements BiFunction<UUID, SpecialtyModel, Mono<SpecialtyModel>> {
    private final SpecialtyRepository specialtyRepository;

    @Override
    public Mono<SpecialtyModel> apply(UUID id, SpecialtyModel specialtyModel) {
        return specialtyRepository.findById(id)
            .flatMap(existing -> {
                existing.setCode(specialtyModel.getCode());
                existing.setName(specialtyModel.getName());
                existing.setActive(specialtyModel.isActive());
                return specialtyRepository.save(existing);
            });
    }
}
