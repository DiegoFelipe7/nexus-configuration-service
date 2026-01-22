package co.com.nexus.r2dbc.specialty.mapper;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.r2dbc.specialty.Specialty;

public final class SpecialtyMapper {
    private SpecialtyMapper() {}

    public static SpecialtyModel mapToModel(Specialty specialty) {
        return SpecialtyModel.builder()
                .id(specialty.getId())
                .code(specialty.getCode())
                .name(specialty.getName())
                .active(specialty.isActive())
                .build();
    }

    public static Specialty mapToEntity(SpecialtyModel model) {
        return Specialty.builder()
                .id(model.getId())
                .code(model.getCode())
                .name(model.getName())
                .active(model.isActive())
                .build();
    }
}
