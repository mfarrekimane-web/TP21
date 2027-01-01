package ma.projet;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping({"/api/cars","/api/car","/voitures"})
public class CarController {
 private final CarService service;
 public CarController(CarService service){this.service=service;}
 @GetMapping public List<CarResponse> list(){return service.list();}
 @GetMapping("/{id}") public CarResponse get(@PathVariable Long id){return service.find(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CarResponse create(@RequestBody Car c){return service.create(c);}
}