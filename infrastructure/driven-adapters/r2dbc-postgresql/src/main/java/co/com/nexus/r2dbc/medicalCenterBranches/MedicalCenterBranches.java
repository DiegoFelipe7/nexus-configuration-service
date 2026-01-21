package co.com.nexus.r2dbc.medicalCenterBranches;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Data
@Table(name = "medical_center_branches")
public class MedicalCenterBranches {
    @Id
    private UUID id;
    private UUID medicalCenterId;
    private String name;
    private String address;
    private String city;
    private String country;
    private String email;
    private String searchKey;
    private String phone;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}