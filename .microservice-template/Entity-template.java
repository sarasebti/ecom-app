package <PACKAGE_NAME>.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class <ENTITY_NAME> {
    @Id
    private String id;
    // Ajoutez vos champs ici
}

// NOTE: L'ordre des annotations Lombok est important:
// 1. @NoArgsConstructor
// 2. @AllArgsConstructor  
// 3. @Getter
// 4. @Setter
// 5. @Builder
// 6. @ToString




