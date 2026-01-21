package co.com.nexus.api.consultingRoom.mapper;

import co.com.nexus.api.consultingRoom.dto.ConsultingRoomRequest;
import co.com.nexus.model.consultingRoom.ConsultingRoomModel;

import java.util.List;

public final class ConsultingRoomMapper {
    private ConsultingRoomMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static List<ConsultingRoomModel> toModel(List<ConsultingRoomRequest> consultingRoomRequests) {
        return consultingRoomRequests.stream().map(request ->
                ConsultingRoomModel.builder()
                        .branchId(request.getBranchId())
                        .number(request.getNumber())
                        .name(request.getName())
                        .floor(request.getFloor())
                        .status(request.getStatus())
                        .build())
                .toList();
    }

    public static ConsultingRoomModel toModel(ConsultingRoomRequest request) {
        return ConsultingRoomModel.builder()
                .branchId(request.getBranchId())
                .name(request.getName())
                .number(request.getNumber())
                .floor(request.getFloor())
                .status(request.getStatus())
                .build();
    }

    public static ConsultingRoomModel toModel(ConsultingRoomRequest request, ConsultingRoomModel existing) {
        return existing.toBuilder()
                .branchId(request.getBranchId())
                .number(request.getNumber())
                .name(request.getName())
                .floor(request.getFloor())
                .status(request.getStatus())
                .build();
    }
}