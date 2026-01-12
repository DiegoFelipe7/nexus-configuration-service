package co.com.nexus.api.medicalCenter.dto;

import co.com.nexus.model.shared.enums.CenterType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalCenterRequest {
    private String nit;
    private CenterType centerType;
    private String name;
    private String email;
    private String phone;
    private String description;
    private String address;
    private String country;
    private String city;
}
