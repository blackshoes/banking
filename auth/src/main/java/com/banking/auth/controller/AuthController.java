package com.banking.auth.controller;

import com.banking.auth.CustomUserDetailsService;
import com.banking.auth.JwtService;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.core.OAuth2Token;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.server.authorization.OAuth2AuthorizationService;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenGenerator;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    @GetMapping
    public String test(){
        return "test AuthController";
    }
    private final CustomUserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    // ------------------ Đăng ký ------------------
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            userDetailsService.saveNewUser(request.getUsername(), request.getPassword(), "USER", passwordEncoder);
            return ResponseEntity.ok(Map.of("message", "User registered successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        UserDetails user = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(Map.of("token", token));
    }
    /*
    private final AuthenticationManager authenticationManager;
    private final RegisteredClientRepository registeredClientRepository;
    private final OAuth2AuthorizationService authorizationService;
    private final OAuth2TokenGenerator<? extends OAuth2Token> tokenGenerator;
    private final PasswordEncoder passwordEncoder;



    // ------------------ Đăng nhập ------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));
        }

        // Lấy client đã đăng ký (ví dụ: demo-client)
        RegisteredClient client = registeredClientRepository.findByClientId("oidc-client");
        if (client == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Client not found");

        // Tạo token
        OAuth2Authorization authorization = OAuth2Authorization.withRegisteredClient(client)
                .principalName(authentication.getName())
                .authorizationGrantType(AuthorizationGrantType.PASSWORD) // custom grant
                .token(tokenGenerator.generate(
                        new OAuth2TokenContext() {
                            @Override public RegisteredClient getRegisteredClient() { return client; }
                            @Override public Principal getPrincipal() { return authentication; }
                            @Override public AuthorizationGrantType getAuthorizationGrantType() { return AuthorizationGrantType.PASSWORD; }
                            @Override public Map<String, Object> getAttributes() { return Map.of(); }
                            @Override public OAuth2TokenType getTokenType() { return OAuth2TokenType.ACCESS_TOKEN; }
                            @Override public OAuth2Authorization getAuthorization() { return null; }
                            @Override public Set<String> getAuthorizedScopes() { return Set.of("read","write"); }
                        }
                ))
                .build();

        authorizationService.save(authorization);

        OAuth2AccessToken accessToken = authorization.getAccessToken().getToken();
        OAuth2RefreshToken refreshToken = authorization.getRefreshToken().getToken();

        return ResponseEntity.ok(Map.of(
                "access_token", accessToken.getTokenValue(),
                "expires_at", accessToken.getExpiresAt(),
                "refresh_token", refreshToken.getTokenValue()
        ));
    }*/
}
@Data
class RegisterRequest { private String username; private String password; }
@Data
class LoginRequest { private String username; private String password; }