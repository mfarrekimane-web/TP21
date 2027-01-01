package ma.projet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.reactive.function.client.WebClient;
@SpringBootApplication public class CarApplication {
 public static void main(String[] args){SpringApplication.run(CarApplication.class,args);}
 @Bean @LoadBalanced WebClient.Builder builder(){return WebClient.builder();}
}