package co.com.nexus.api.insurance.dto;

import co.com.nexus.model.shared.enums.InsuranceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class InsuranceRequest {
    private String name;
    private String policyNumber;
    private InsuranceType type;
}
