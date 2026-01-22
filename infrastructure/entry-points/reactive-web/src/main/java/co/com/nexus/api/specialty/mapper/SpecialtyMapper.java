package co.com.nexus.api.specialty.mapper;

import co.com.nexus.api.specialty.dto.SpecialtyRequest;
import co.com.nexus.model.specialty.SpecialtyModel;

public final class SpecialtyMapper {
    private SpecialtyMapper() {
        throw new IllegalArgumentException("Utility class");
    }

    public static SpecialtyModel toModel(SpecialtyRequest request) {
        return SpecialtyModel.builder()
                .code(request.getCode())
                .name(request.getName())
                .active(request.isActive())
                .build();
    }
}
