package CodewithHarry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EntityScan(basePackages = "CodewithHarry.entity")
@EnableJpaRepositories(basePackages = "CodewithHarry.Repo")
@ComponentScan(basePackages = "CodewithHarry")

@SpringBootApplication
public class CrudApiPriojectWithAngularApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudApiPriojectWithAngularApplication.class, args);
	}

}
