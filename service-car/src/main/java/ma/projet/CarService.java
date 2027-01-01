package ma.projet;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service public class CarService {
 private final CarRepository cars; private final ClientGateway clients;
 public CarService(CarRepository cars,ClientGateway clients){this.cars=cars;this.clients=clients;}
 private CarResponse enrich(Car c){return CarResponse.from(c,clients.find(c.clientId));}
 public List<CarResponse> list(){return cars.findAll().stream().map(this::enrich).toList();}
 public CarResponse find(Long id){return enrich(cars.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Voiture introuvable")));}
 public CarResponse create(Car c){if(c.clientId==null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"clientId obligatoire");ClientDto client=clients.find(c.clientId);c.id=null;return CarResponse.from(cars.save(c),client);}
}