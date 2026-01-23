package co.com.nexus.model.specialty;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class SpecialtyModel {
    private UUID id;
    private String code;
    private String name;
    private boolean active;

    public String generateSearchKey() {
        return String.format("%s|%s", code, name).toLowerCase();
    }
}
