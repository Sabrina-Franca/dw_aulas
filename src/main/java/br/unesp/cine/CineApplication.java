package br.unesp.cine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/* 
@EntityScan(basePackages={"br.unesp.cine.model"})
@ComponentScan(basePackages={"br.*"})
@EnableJpaRepositories(basePackages={"br.unesp.cine.repository"})
@EnableTransactionManagement
@EnableWebMvc
@RestController
@EnableAutoConfiguration 
*/
public class CineApplication {

	public static void main(String[] args) {
		SpringApplication.run(CineApplication.class, args);
	}

}
