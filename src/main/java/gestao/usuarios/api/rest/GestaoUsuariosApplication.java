package gestao.usuarios.api.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;



@SpringBootApplication
@EntityScan(basePackages = {"gestao.usuarios.api.rest.model"})
@ComponentScan(basePackages = {"gestao.usuarios.*"})
@EnableJpaRepositories(basePackages = {"gestao.usuarios.api.rest.repository"})
@EnableTransactionManagement
@EnableWebMvc
@RestController
@EnableAutoConfiguration
public class GestaoUsuariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaoUsuariosApplication.class, args);
	}

}
