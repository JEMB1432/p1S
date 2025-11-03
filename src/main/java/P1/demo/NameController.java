package P1.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NameController {
    @GetMapping("/Hola-NAME")
    public String HolaName() {
        return "Hola José Eduardo Mejía Barrera";
    }
}
