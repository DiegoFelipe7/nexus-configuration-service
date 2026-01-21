package co.com.nexus.model.medicalCenterBranches;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalCenterBranchesModel {
    private UUID id;
    private UUID medicalCenterId;
    private String name;
    private String address;
    private String city;
    private String country;
    private String phone;
    private String email;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
