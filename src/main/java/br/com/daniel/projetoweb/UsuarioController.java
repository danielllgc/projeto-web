package br.com.daniel.projetoweb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
public class UsuarioController {

    public static List<Usuario> usuarios = new ArrayList<>();

    @PostMapping("/cadastro")
    public String cadastrar(@RequestParam String usuario,
                            @RequestParam String senha) {

        Usuario novoUsuario = new Usuario(usuario, senha);
        usuarios.add(novoUsuario);

        return "redirect:/login.html";
    }
}