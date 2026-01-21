package co.com.nexus.model.medicalService;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalServiceModel {
    private UUID id;
    private String code;
    private String name;
    private BigDecimal price;
    private Long durationInMinutes;
    private String description;
    private String searchKey;
    private boolean active;
    private LocalDate createdAt;
    private LocalDate updatedAt;


    public String generateSearchKey() {
        return String.format("%s|%s|%s", code, name, price).toLowerCase();
    }
}
