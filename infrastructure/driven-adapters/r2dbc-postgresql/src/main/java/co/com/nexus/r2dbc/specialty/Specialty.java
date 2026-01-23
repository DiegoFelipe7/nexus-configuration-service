package co.com.nexus.r2dbc.specialty;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = "specialties")
public class Specialty {
    @Id
    private UUID id;
    private String code;
    private String name;
    private boolean active;
}
