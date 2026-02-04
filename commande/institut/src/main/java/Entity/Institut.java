package Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Institut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String email;
}
