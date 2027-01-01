package ma.projet;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.Duration;
@Component public class ClientGateway {
 private final WebClient web;
 public ClientGateway(WebClient.Builder b){web=b.baseUrl("http://SERVICE-CLIENT").build();}
 public ClientDto find(Long id){return web.get().uri("/api/clients/{id}",id).retrieve().bodyToMono(ClientDto.class).block(Duration.ofSeconds(5));}
}