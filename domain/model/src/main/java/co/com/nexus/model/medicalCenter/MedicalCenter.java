package co.com.nexus.model.medicalCenter;

import co.com.nexus.model.shared.enums.CenterType;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;
//import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalCenter {
    private UUID id;
    private String nit;
    private CenterType centerType;
    private String name;
    private String email;
    private String phone;
    private String description;
    private String address;
    private String country;
    private String city;
    private LocalDate createdAt;
    private LocalDate updatedAt;

}
