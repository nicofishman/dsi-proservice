package ar.utn.ba.ddsi.proservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "ar.utn.ba.ddsi.proservices.models.entities")
public class ProserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProserviceApplication.class, args);
	}

}
