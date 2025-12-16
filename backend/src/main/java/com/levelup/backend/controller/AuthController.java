package com.levelup.backend.controller;

import com.levelup.backend.entity.Usuario;
import com.levelup.backend.repository.UsuarioRepository;
import com.levelup.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/registro")
    public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return ResponseEntity.badRequest().body("Error: El correo ya está registrado.");
        }

        // 1. Encriptamos la contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // 2. Asignamos Rol por defecto si no viene
        if (usuario.getRol() == null || usuario.getRol().isEmpty()) {
            usuario.setRol("ROLE_USER");
        }

        usuarioRepository.save(usuario);
        return ResponseEntity.ok(Map.of("mensaje", "Registro exitoso"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUsuario(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        try {
            // 3. Autenticamos con Spring Security
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password));

            // 4. Si pasa, buscamos el usuario para sacar su rol
            Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();

            // 5. Generamos el token
            String token = jwtUtil.generateToken(usuario.getEmail(), usuario.getRol());

            // 6. Devolvemos token y datos clave
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("email", usuario.getEmail());
            response.put("rol", usuario.getRol());
            response.put("nombre", usuario.getNombre());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}