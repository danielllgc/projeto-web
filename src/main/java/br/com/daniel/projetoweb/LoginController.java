package br.com.daniel.projetoweb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @PostMapping("/login")
    public String login(@RequestParam String usuario, @RequestParam String senha) {

        for (Usuario u : UsuarioController.usuarios) {
            if (u.getUsuario().equals(usuario) && u.getSenha().equals(senha)) {
                return "redirect:/home.html";
            }
        }

        return "redirect:/login.html?erro=true";
    }
}