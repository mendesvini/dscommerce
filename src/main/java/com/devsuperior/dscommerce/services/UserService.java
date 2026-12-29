package com.devsuperior.dscommerce.services;

import com.devsuperior.dscommerce.dto.UserDto;
import com.devsuperior.dscommerce.entities.Role;
import com.devsuperior.dscommerce.entities.User;
import com.devsuperior.dscommerce.projections.UserDetailsProjections;
import com.devsuperior.dscommerce.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        List<UserDetailsProjections> users = userRepository.searchUserAndRolesByEmail(username);
        if(users.isEmpty()){
            throw new UsernameNotFoundException(username);
        }

        User user = new User();
        user.setEmail(username);
        user.setPassword(users.get(0).getPassword());
        for(UserDetailsProjections userDetailsProjections : users){
            user.addRole(new Role(userDetailsProjections.getRoleId(),userDetailsProjections.getAuthority()));
        }

        return user;
    }

    protected User authenticate() {
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Jwt jwtPrincipal = (Jwt) authentication.getPrincipal();
            String username = jwtPrincipal.getClaim("username");
            User user = userRepository.findByEmail(username).get();
            return user;
        }catch(Exception e){
            throw new UsernameNotFoundException("email not found");
        }
    }

    @Transactional(readOnly = true)
    public UserDto getMe(){
        User user = authenticate();
        return new UserDto(user);
    }
}
