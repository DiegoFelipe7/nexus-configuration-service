package co.com.nexus.model.insurance;

import co.com.nexus.model.shared.enums.InsuranceType;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class InsuranceModel {
    private UUID id;
    private String name;
    private String policyNumber;
    private InsuranceType type;
    private boolean active;
    private String searchKey;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public String generateSearchKey() {
        return String.format("%s|%s|%s", name, policyNumber, type.name()).toLowerCase();
    }
}
