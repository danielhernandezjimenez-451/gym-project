package com.dani.authenticationservice.controller;


import com.dani.authenticationservice.dto.AuthResponse;
import com.dani.authenticationservice.entity.UserEntity;
import com.dani.authenticationservice.repository.JpaUserRepository;
import com.dani.authenticationservice.service.JwtService;
import com.dani.authenticationservice.dto.AuthRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JpaUserRepository jpaUserRepository;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public void register(@RequestBody AuthRequest request) {
        UserEntity user = new UserEntity();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        user.setRole("USER");
        jpaUserRepository.save(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        String token = jwtService.generateToken(request.username());

        return new ResponseEntity<>(new AuthResponse(token), HttpStatus.OK);
    }




}
