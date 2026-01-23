package co.com.nexus.r2dbc.medicalCenter;

import co.com.nexus.model.shared.enums.CenterType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = "medical_centers")
public class MedicalCenter {
    @Id
    private UUID id;
    private String nit;
    private CenterType centerType;
    private String name;
    private String email;
    private String phone;
    private String searchKey;
    private String description;
    private String address;
    private String country;
    private String city;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
