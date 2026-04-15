package com.example.rik.application.web;

import com.example.rik.application.dto.auth.LoginRequestDto;
import com.example.rik.application.dto.auth.RefreshTokenRequestDto;
import com.example.rik.application.dto.auth.SignInRequestDto;
import com.example.rik.domain.identity.ports.in.comand.CreateUserComand;
import com.example.rik.domain.identity.ports.in.comand.GrantToAWComand;
import com.example.rik.domain.auth.ports.in.comand.LoginComand;
import com.example.rik.domain.auth.ports.in.comand.RefreshTokenComand;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;
import com.example.rik.domain.auth.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    ResponseEntity<JwtResponse> login(@RequestBody @Valid LoginRequestDto request){
        LoginComand command = new LoginComand(request.getEmail(), request.getRawPassword());
        JwtResponse response= authService.login(command);
        return ResponseEntity.ok(response);
    }



    @PostMapping("/refresh")
    ResponseEntity<JwtResponse> refreshToken(@RequestBody @Valid RefreshTokenRequestDto request){
        RefreshTokenComand comand = new RefreshTokenComand(request.getRefreshToken());
        JwtResponse response= authService.refresh(comand);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }


}
