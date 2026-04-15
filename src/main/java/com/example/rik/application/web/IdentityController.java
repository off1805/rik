package com.example.rik.application.web;

import com.example.rik.application.dto.auth.SignInRequestDto;
import com.example.rik.domain.auth.ports.in.response.JwtResponse;
import com.example.rik.domain.identity.ports.in.GetUsersUseCase;
import com.example.rik.domain.identity.ports.in.comand.CreateUserComand;
import com.example.rik.domain.identity.ports.in.comand.GetUsersCommand;
import com.example.rik.domain.identity.ports.in.comand.GrantToAWComand;
import com.example.rik.domain.identity.ports.in.response.UserDetails;
import com.example.rik.domain.identity.services.IdentityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class IdentityController {

    private final IdentityService identityService;

    @PostMapping("/sign-in")
    ResponseEntity<JwtResponse> signIn(@RequestBody @Valid SignInRequestDto request){
        CreateUserComand command = new CreateUserComand(request.getEmail(), request.getRawPassword(),request.getFirstName(), request.getLastName(), request.getPhoneNumber());
        JwtResponse response= identityService.create(command);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{userId}/grant-to-admin-wifi")
    ResponseEntity<String> grantToAW(@PathVariable("userId") UUID userId){
        GrantToAWComand comand= new GrantToAWComand(userId);
        identityService.grantToAW(comand);
        return ResponseEntity.ok("ok");
    }

    @GetMapping
    ResponseEntity<List<UserDetails>> getUsers(){
        return ResponseEntity.ok(identityService.getUsers(new GetUsersCommand(20)));
    }

    @DeleteMapping("/{userId}")
    ResponseEntity<Void> deleteUser(@PathVariable UUID userId){
        identityService.delete(userId);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{userId}/toggle-status")
    ResponseEntity<UserDetails> toggleStatus(@PathVariable UUID userId){
        return ResponseEntity.ok(identityService.toggleStatus(userId));
    }


}
