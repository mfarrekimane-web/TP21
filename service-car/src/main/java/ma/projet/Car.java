package ma.projet;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonAlias;
@Entity public class Car {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @JsonAlias("brand") public String marque;
 @JsonAlias("model") public String modele;
 public String matricule;
 @JsonAlias("client_id") public Long clientId;
}