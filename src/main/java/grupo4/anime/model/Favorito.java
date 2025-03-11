package grupo4.anime.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "favoritos")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Favorito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int iduser;
    private int idanime;

    public Favorito(int iduser, int idanime) {
        this.iduser = iduser;
        this.idanime = idanime;
    }
}
