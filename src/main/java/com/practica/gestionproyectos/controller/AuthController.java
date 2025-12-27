package com.practica.gestionproyectos.controller;

import com.practica.gestionproyectos.dto.AuthResponseDTO;
import com.practica.gestionproyectos.dto.LoginDTO;
import com.practica.gestionproyectos.dto.RegisterDTO;
import com.practica.gestionproyectos.security.JWTGenerator;
import com.practica.gestionproyectos.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;

    public AuthController(AuthenticationManager authenticationManager, UserService userService, JWTGenerator jwtGenerator) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDTO registerDTO) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.userRegister(registerDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginDTO loginDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.userLogin(loginDTO));
    }



}
