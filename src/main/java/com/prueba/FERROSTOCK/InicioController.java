
package com.prueba.FERROSTOCK;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    // Página principal
    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    // Página de inicio de sesión
    @GetMapping("/login")
    public String login() {
        return "login";
        
    }
        // Panel principal
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}
