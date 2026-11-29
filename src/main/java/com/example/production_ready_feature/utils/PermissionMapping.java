package com.example.production_ready_feature.utils;

import com.example.production_ready_feature.enums.Permission;
import com.example.production_ready_feature.enums.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.production_ready_feature.enums.Permission.*;
import static com.example.production_ready_feature.enums.Role.*;

public class PermissionMapping {

    private  static final Map< Role , Set<Permission>> map = Map.of(
            USER,Set.of(POST_VIEW,USER_VIEW),
            CREATOR, Set.of(POST_CREATE,POST_EDIT,USER_VIEW,USER_UPDATE),
            ADMIN,Set.of(POST_CREATE,POST_VIEW,POST_EDIT,USER_CREATE,USER_VIEW,USER_UPDATE,USER_DELETE)
            );

 public static Set<SimpleGrantedAuthority> getGrantedAuthorityByRole(Role role){
     return map.get(role).stream()
             .map(permission -> new SimpleGrantedAuthority(permission.name()))
             .collect(Collectors.toSet());

 }
}
