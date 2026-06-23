package com.nikola.web3ednevnikbackend.service.security.impl;

import com.nikola.web3ednevnikbackend.config.security.CustomUserDetails;
import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.service.users.*;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserDetailsServiceImpl implements org.springframework.security.core.userdetails.UserDetailsService {
    private final AdminUserService adminUserService;
    private final Direktor_AdminService direktorAdminService;
    private final Mon_AdminService monAdminService;
    private final KorisnikService korisnikService;
    private final NastavnikService nastavnikService;
    private final RoditelService roditelService;
    private final BlagajnikService blagajnikService;
    private final Klasen_RakovoditelService klasenRakovoditelService;
    private final Predmeten_NastavnikService predmetenNastavnikService;

    public UserDetailsServiceImpl(AdminUserService adminUserService, Direktor_AdminService direktorAdminService, Mon_AdminService monAdminService, KorisnikService korisnikService, NastavnikService nastavnikService, RoditelService roditelService, BlagajnikService blagajnikService, Klasen_RakovoditelService klasenRakovoditelService, Predmeten_NastavnikService predmetenNastavnikService) {
        this.adminUserService = adminUserService;
        this.direktorAdminService = direktorAdminService;
        this.monAdminService = monAdminService;
        this.korisnikService = korisnikService;
        this.nastavnikService = nastavnikService;
        this.roditelService = roditelService;
        this.blagajnikService = blagajnikService;
        this.klasenRakovoditelService = klasenRakovoditelService;
        this.predmetenNastavnikService = predmetenNastavnikService;
        System.out.println("USER DETAILS SERVICE CREATED");
    }

    public UserDetails loadUserByUsername(String e_posta) {
        System.out.println("CHECK ADMIN USER");

        AdminSecurityDTO admin = this.adminUserService.getAdminUserSecurityDTOByEmail(e_posta);
        System.out.println("ADMIN RETURNED -> " + admin);
        System.out.println("ADMIN ID -> " + (admin != null ? admin.getId() : "NULL"));

        if (admin != null) {

            if (!admin.getActive()) {
                throw new DisabledException("Account disabled");
            }

            UUID id = admin.getId();
            List<GrantedAuthority> authorities = new ArrayList<>();

            MonAdminResponseDTO mon = this.monAdminService.getAdminById(id);
            if (mon != null && mon.getActive()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_MON_ADMIN"));
            }

            DirektorAdminResponseDTO direktor = this.direktorAdminService.getDirektorAdminById(id);
            if (direktor != null && direktor.getActive()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_DIREKTOR_ADMIN"));
            }
            if (authorities.isEmpty()) {
                throw new DisabledException("No active roles assigned");
            }
            System.out.println("HElloooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooo");
            System.out.println("Authorities: " + authorities);

            return new CustomUserDetails(admin.getId(), admin.getE_posta(), admin.getLozinka(), authorities);
        }
        System.out.println("2️⃣ CHECK KORISNIK");

        KorisnikSecurityDTO korisnik = null;

        try {
            korisnik = korisnikService.getKorisnikSecurityDTOByEmail(e_posta);
            System.out.println("KORISNIK RESULT -> " + korisnik);
        } catch (Exception ex) {
            System.out.println(" EXCEPTION IN KORISNIK LOOKUP: " + ex.getClass().getName());
            ex.printStackTrace();
        }

        if (korisnik == null) {
            System.out.println(" KORISNIK = NULL");
        } else {
            System.out.println("KORISNIK ID -> " + korisnik.getId());
        }
        if (korisnik != null) {

            if (!korisnik.getActive()) {
                throw new DisabledException("Account disabled");
            }

            UUID id = korisnik.getId();
            List<GrantedAuthority> authorities = new ArrayList<>();

            NastavnikResponseDTO nastavnik =
                    this.nastavnikService.getNastavnikById(id);

            //proveri dali e nastavnik
            if (nastavnik != null && nastavnik.getActive()) {

                KlasenRakovoditelResponseDTO kr =
                        this.klasenRakovoditelService.findKlasen_RakovoditelById(id);
                if (kr != null && kr.getActive()) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_KLASEN_RAKOVODITEL"));
                }

                PredmetenNastavnikResponseDTO pn =
                        this.predmetenNastavnikService.getPredmeten_NastavnikById(id);
                if (pn != null && pn.getActive()) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_PREDMETEN_NASTAVNIK"));
                }
            }

            RoditelResponseDTO roditel =
                    this.roditelService.getRoditelById(id);
            if (roditel != null && roditel.getActive()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_RODITEL"));
            }

            BlagajnikResponseDTO blagajnik =
                    this.blagajnikService.getBlagajnikById(id);
            if (blagajnik != null && blagajnik.getActive()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_BLAGAJNIK"));
            }
            if (authorities.isEmpty()) {
                throw new DisabledException("No active roles assigned");
            }

            return new CustomUserDetails(korisnik.getId(), korisnik.getE_posta(),
                    korisnik.getLozinka(),
                    authorities);
        }

        throw new UsernameNotFoundException("User not found");
    }

}
