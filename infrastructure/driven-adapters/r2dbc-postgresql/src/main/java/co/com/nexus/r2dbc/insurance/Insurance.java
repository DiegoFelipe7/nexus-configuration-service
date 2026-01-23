package co.com.nexus.r2dbc.insurance;

import co.com.nexus.model.shared.enums.InsuranceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Data
@Table(name = "insurances")
public class Insurance {
    @Id
    private UUID id;
    private String name;
    private String policyNumber;
    private InsuranceType type;
    private boolean active;
    private String searchKey;
    private LocalDate createdAt;
    private LocalDate updatedAt;


}
