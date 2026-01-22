package co.com.nexus.usecase.specialty;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.model.specialty.gateways.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.function.Function;

@RequiredArgsConstructor
public class CreateSpecialtyUseCase implements Function<SpecialtyModel, Mono<SpecialtyModel>> {
    private final SpecialtyRepository specialtyRepository;

    @Override
    public Mono<SpecialtyModel> apply(SpecialtyModel specialtyModel) {
        return specialtyRepository.save(specialtyModel);
    }
}
