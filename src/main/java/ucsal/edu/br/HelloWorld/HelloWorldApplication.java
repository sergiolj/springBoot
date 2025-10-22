package ucsal.edu.br.HelloWorld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ucsal.edu.br.HelloWorld.model.Person;
import ucsal.edu.br.HelloWorld.repository.PersonRepository;

import java.time.Period;

@SpringBootApplication
public class HelloWorldApplication implements CommandLineRunner {
	@Autowired
	private PersonRepository personRepository;

	public static void main(String[] args) {
		SpringApplication.run(HelloWorldApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Carga inicial de dados no H2");
		Person p1 = new Person("Sérgio", "Lopes Júnior");
		Person p2 = new Person("John", "Smith");
		Person p3 = new Person("John", "Doe");

		personRepository.save(p1);
		personRepository.save(p2);
		personRepository.save(p3);

		System.out.println("Dados salvos com sucesso!");
	}
}
