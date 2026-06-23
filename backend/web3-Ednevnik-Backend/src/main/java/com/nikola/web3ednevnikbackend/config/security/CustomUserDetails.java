package com.nikola.web3ednevnikbackend.config.security;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.UUID;


public class CustomUserDetails implements UserDetails {
    private final UUID id;
    private final String e_posta;
    private final String lozinka;


    private final Collection<? extends GrantedAuthority> authorities;

    public CustomUserDetails(UUID id, String e_posta,
                             String lozinka,
                             Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.e_posta = e_posta;
        this.lozinka = lozinka;


        this.authorities = authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return lozinka;
    }

    @Override
    public String getUsername() {
        return e_posta;
    }

    public UUID getId() {
        return id;
    }

}
