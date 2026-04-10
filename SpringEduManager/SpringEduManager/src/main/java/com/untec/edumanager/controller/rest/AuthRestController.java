package com.untec.edumanager.controller.rest;

import com.untec.edumanager.security.JwtUtil;
import com.untec.edumanager.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Endpoint REST para autenticación y obtención del JWT.
 *
 * <p>Ejemplo de request:</p>
 * <pre>
 *   POST /api/auth/login
 *   { "username": "admin", "password": "admin123" }
 * </pre>
 *
 * <p>Respuesta:</p>
 * <pre>
 *   { "token": "eyJhbGciOiJIUzI1NiJ9..." }
 * </pre>
 *
 * @author UNTEC
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private final AuthenticationManager  authManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtUtil                jwtUtil;

    /**
     * POST /api/auth/login — autentica y devuelve un JWT.
     *
     * @param credentials mapa con "username" y "password"
     * @return JWT token o 401 si las credenciales son incorrectas
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales incorrectas"));
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        String token = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(Map.of(
                "token",    token,
                "username", username,
                "roles",    userDetails.getAuthorities().toString()
        ));
    }
}
