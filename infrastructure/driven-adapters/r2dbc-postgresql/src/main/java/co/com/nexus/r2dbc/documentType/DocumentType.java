package co.com.nexus.r2dbc.documentType;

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
@Table(name = "document_types")
public class DocumentType {
    @Id
    private UUID id;
    private String code;
    private String name;
    private String description;
    private String searchKey;
    private boolean active;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
