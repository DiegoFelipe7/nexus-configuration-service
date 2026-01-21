package co.com.nexus.model.medicalCenter;

import co.com.nexus.model.shared.enums.CenterType;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalCenterModel {
    private UUID id;
    private String nit;
    private CenterType centerType;
    private String name;
    private String email;
    private String phone;
    private String description;
    private String searchKey;
    private String address;
    private String country;
    private String city;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public String generateSearchKey() {
        return String.format("%s|%s|%s|%s", nit, name, email, centerType.name()).toLowerCase();
    }

}
