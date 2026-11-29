package com.example.production_ready_feature.entity;

import com.example.production_ready_feature.enums.Role;
import com.example.production_ready_feature.utils.PermissionMapping;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;
    private String password;
    private String email;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private  Set<Role> roles;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
         roles.forEach(role -> {
             Set<SimpleGrantedAuthority> permission = PermissionMapping.getGrantedAuthorityByRole(role);
             authorities.addAll(permission);
             authorities.add(new SimpleGrantedAuthority(role.name()));
         }
         );

         return authorities;


    }
}
