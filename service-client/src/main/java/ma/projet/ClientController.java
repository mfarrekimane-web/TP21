package ma.projet;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping({"/api/clients","/api/client","/clients"})
public class ClientController {
 private final ClientService service;
 public ClientController(ClientService service){this.service=service;}
 @GetMapping public List<Client> list(){return service.list();}
 @GetMapping("/{id}") public Client get(@PathVariable Long id){return service.find(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Client create(@RequestBody Client c){c.id=null;return service.save(c);}
 @PutMapping("/{id}") public Client update(@PathVariable Long id,@RequestBody Client c){service.find(id);c.id=id;return service.save(c);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}