package co.com.nexus.r2dbc.medicalService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Data
@Table(name = "medical_services")
public class MedicalService {
    @Id
    private UUID id;
    private String code;
    private String name;
    private BigDecimal price;
    private String description;
    private boolean active;
    private String searchKey;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
