package com.nikola.web3ednevnikbackend.controller;

import com.nikola.web3ednevnikbackend.config.security.CustomUserDetails;
import com.nikola.web3ednevnikbackend.dto.security.LoginRequest;
import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.service.users.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final RoditelService roditelService;
    private final BlagajnikService blagajnikService;
    private final Direktor_AdminService direktorAdminService;
    private final Klasen_RakovoditelService klasenRakovoditelService;
    private final Predmeten_NastavnikService predmetenNastavnikService;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request,
                                   HttpServletRequest httpRequest) {
        System.out.println("LOGIN HIT");
        System.out.println("Email: " + request.getEmail());
        System.out.println("password: " + request.getPassword()
        );
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        HttpSession session = httpRequest.getSession(true);
        session.setAttribute(
                "SPRING_SECURITY_CONTEXT",
                SecurityContextHolder.getContext()
        );
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        return ResponseEntity.ok().body(
                Map.of(
                        "id", userDetails.getId(),
                        "email", authentication.getName(),
                        "roles", authentication.getAuthorities()
                )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        request.getSession().invalidate();
        SecurityContextHolder.clearContext();
        System.out.println("LOGOUTTTTTTTTTTT");
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }

    @GetMapping("/me")
    public ResponseEntity<?> currentUser(Authentication authentication) {

        CustomUserDetails user =
                (CustomUserDetails) authentication.getPrincipal();
        String role = user.getAuthorities().iterator().next().getAuthority();
        String wallet = "Nema";


        switch (role) {
            case "ROLE_RODITEL" -> {
                RoditelResponseDTO roditel = roditelService.getRoditelById(user.getId());
                wallet = roditel.getMetamusk_adresa() != null ? roditel.getMetamusk_adresa() : "Nema";
            }
            case "ROLE_BLAGAJNIK" -> {
                BlagajnikResponseDTO blagajnik = blagajnikService.getBlagajnikById(user.getId());
                wallet = blagajnik.getMetamusk_adresa() != null ? blagajnik.getMetamusk_adresa() : "Nema";
            }
            // ROLE_DIREKTOR_ADMIN, ROLE_KLASEN_RAKOVODITEL, ROLE_PREDMETEN_NASTAVNIK
            default -> wallet = "Nema";
        }

        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "email", user.getUsername(),
                "roles", user.getAuthorities(),
                "saved_wallet", wallet
        ));
    }

}


