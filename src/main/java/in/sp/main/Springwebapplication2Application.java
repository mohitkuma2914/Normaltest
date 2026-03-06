package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableJpaRepositories(basePackages = "in.sp.main.repository")  // ← REPO PACKAGE
@EntityScan(basePackages = "in.sp.main.entities")
public class Springwebapplication2Application {

	public static void main(String[] args) {
		SpringApplication.run(Springwebapplication2Application.class, args);
	}

}
