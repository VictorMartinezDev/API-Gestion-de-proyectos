package com.practica.gestionproyectos.service;

import com.practica.gestionproyectos.dto.AuthResponseDTO;
import com.practica.gestionproyectos.dto.LoginDTO;
import com.practica.gestionproyectos.dto.RegisterDTO;
import com.practica.gestionproyectos.exception.UserAlreadyExistsException;

import com.practica.gestionproyectos.model.User;
import com.practica.gestionproyectos.repository.UserRepository;
import com.practica.gestionproyectos.security.JWTGenerator;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTGenerator jWTGenerator;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JWTGenerator jWTGenerator) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jWTGenerator = jWTGenerator;
    }

    public String userRegister(RegisterDTO registerDTO) {

        if (userRepository.findByEmail(registerDTO.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("El email " +  registerDTO.getEmail() + " ya existe");
        }

        User user = new User();
        user.setUserName(registerDTO.getUsername());
        user.setEmail(registerDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setRole("USER");
        userRepository.save(user);
        return "Usuario registrado exitosamente";
    }

    public AuthResponseDTO userLogin(LoginDTO loginDTO) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jWTGenerator.generateToken(authentication);

        AuthResponseDTO authResponseDTO = new AuthResponseDTO(token);
        return authResponseDTO;
    }
}
