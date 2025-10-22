package ucsal.edu.br.HelloWorld.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucsal.edu.br.HelloWorld.model.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
}
