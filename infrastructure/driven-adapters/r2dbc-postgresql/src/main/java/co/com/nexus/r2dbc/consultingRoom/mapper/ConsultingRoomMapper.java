package co.com.nexus.r2dbc.consultingRoom.mapper;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.r2dbc.consultingRoom.ConsultingRoom;

public final class ConsultingRoomMapper {
    private ConsultingRoomMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static ConsultingRoomModel mapToModel(ConsultingRoom consultingRoom) {
        return ConsultingRoomModel.builder()
                .id(consultingRoom.getId())
                .branchId(consultingRoom.getBranchId())
                .name(consultingRoom.getName())
                .number(consultingRoom.getNumber())
                .floor(consultingRoom.getFloor())
                .status(consultingRoom.getStatus())
                .searchKey(consultingRoom.getSearchKey())
                .createdAt(consultingRoom.getCreatedAt())
                .updatedAt(consultingRoom.getUpdatedAt())
                .build();
    }

    public static ConsultingRoom mapToEntity(ConsultingRoomModel consultingRoom) {
        return ConsultingRoom.builder()
                .id(consultingRoom.getId())
                .branchId(consultingRoom.getBranchId())
                .name(consultingRoom.getName())
                .number(consultingRoom.getNumber())
                .floor(consultingRoom.getFloor())
                .status(consultingRoom.getStatus())
                .searchKey(consultingRoom.generateSearchKey())
                .createdAt(consultingRoom.getCreatedAt())
                .updatedAt(consultingRoom.getUpdatedAt())
                .build();
    }
}