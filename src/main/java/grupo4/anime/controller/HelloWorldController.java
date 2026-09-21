package grupo4.anime.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint mínimo para comprobar que la API está arriba y respondiendo. */
@RestController
public class HelloWorldController {

    @GetMapping("/helloWorld")
    public String Welcome(){
        return "Hello World!";
    }
}
