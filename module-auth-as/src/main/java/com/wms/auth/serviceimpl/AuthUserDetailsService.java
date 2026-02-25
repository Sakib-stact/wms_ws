package com.wms.auth.serviceimpl;

import com.wms.auth.dto.UserDetailsImpl;
import com.wms.auth.entity.ScUsers;
import com.wms.auth.repo.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthUserDetailsService implements UserDetailsService {

    private @Autowired UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<ScUsers> optUser = repo.findByUserName(username);

        if(optUser.isPresent()){
            ScUsers user = optUser.get();
            log.info("User Id: {}", user.getUserId());
            List<String> userRoles = repo.getUserRoles(user.getUserId()).stream().filter(Objects::nonNull).toList();
            log.info("User roles: {}", userRoles);
            Optional<String> companyNo = repo.getCompanyNo(optUser.get().getCompanyId());

            Set<GrantedAuthority> authorities ;

            if(userRoles.isEmpty()){
                authorities = Set.of();
            }else{
                authorities =
                        userRoles.stream().map(r-> "ROLE_"+ r).map(String::toUpperCase)
                                .map(SimpleGrantedAuthority::new)
                                .collect(Collectors.toSet());
            }

            String roleAccess = "ROLE_ADMIN";
            if (companyNo.isPresent()) {
                String s = companyNo.get();
                if ("WMS01".equals(s)) {
                    roleAccess = "ROLE_SUPER_ADMIN";
                }
            }

            return UserDetailsImpl.builder()
                    .username(user.getUserName())
                    .accountNonExpired(true)
                    .accountNonLocked(true)
                    .credentialsNonExpired(true)
                    .enabled(true)
                    .password(user.getPassword())
                    .authorities(authorities)
                    .id(user.getUserId())
                    .companyId(user.getCompanyId())
                    .departmentId(1)
                    .appId(user.getAppId())
                    .roleAppAccess(roleAccess)
                    .build();

        }else{
            throw new UsernameNotFoundException(username);
        }
    }

}


