package com.forohub.foro.controller;

import com.forohub.foro.config.JwtFilter;
import com.forohub.foro.domain.Usuario;
import com.forohub.foro.domain.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.forohub.foro.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository usuarioRepository;


    @PostMapping("/register")
    public String register(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepository.save(usuario);
        return "Usuario registrado";
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {

        Usuario user = usuarioRepository.findByUsername(usuario.getUsername());

        if (user == null) {
            return "Usuario no encontrado";
        }

        if (!passwordEncoder.matches(usuario.getPassword(), user.getPassword())) {
            return "Contraseña incorrecta";
        }

        return jwtService.generateToken(user.getUsername());
    }

}
