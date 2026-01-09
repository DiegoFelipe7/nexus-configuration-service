package co.com.nexus.model.documentType;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class DocumentTypeModel {
    private UUID id;
    private String code;
    private String name;
    private String description;
    private boolean active;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
