package ucsal.edu.br.HelloWorld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/*Define a classe como um controller Rest*/
@RestController
public class HelloController {

    /*Mapeia requisições do tipo GET para a URL especificada /sayHello*/
    @GetMapping("/sayHello")
    public String sayHello(
            @RequestParam(value = "name", defaultValue = "World")
            String name
    ) {
        return "Hello " + name + "!\n" + home();
    }

    /*Mapeia requisições do tipo GET para a URL especificada /*/
    @GetMapping("/")
    public String home() {
        return "Bem-vindo à minha primeira app Spring Boot!";
    }
}
