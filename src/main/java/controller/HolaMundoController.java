package com.holamundo.cl.holamundo.controller; // Revisa que este sea tu paquete real

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    @GetMapping("/hola")
    public String hola() {
        return "¡Hola Mundo desde Spring Boot!";
    }
}