package ma.projet;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service public class ClientService {
 private final ClientRepository repo;
 public ClientService(ClientRepository repo){this.repo=repo;}
 public List<Client> list(){return repo.findAll();}
 public Client find(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Client introuvable"));}
 public Client save(Client c){return repo.save(c);}
 public void delete(Long id){repo.delete(find(id));}
}