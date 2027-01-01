package ma.projet;
import jakarta.persistence.*;
@Entity public class Client {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String nom; public Double age;
}