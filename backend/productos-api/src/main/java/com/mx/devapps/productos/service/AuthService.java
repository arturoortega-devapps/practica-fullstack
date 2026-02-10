package com.mx.devapps.productos.service;

import com.mx.devapps.productos.dto.LoginRequestDto;
import com.mx.devapps.productos.dto.UserRequestDto;
import com.mx.devapps.productos.model.Role;
import com.mx.devapps.productos.model.Usuario;
import com.mx.devapps.productos.repository.RoleRepository;
import com.mx.devapps.productos.repository.UsuarioRepository;
import com.mx.devapps.productos.utils.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger LOG = LoggerFactory.getLogger(AuthService.class);

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UsuarioRepository usuarioRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(LoginRequestDto request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        return jwtUtil.generateToken(request.getEmail());
    }

    public void register(UserRequestDto request){
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("ROLE_USER no encontrado"));

        Usuario user = new Usuario(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()),
                request.getEmail()

        );
        user.getRoles().add(userRole);
        usuarioRepository.save(user);
    }
}
