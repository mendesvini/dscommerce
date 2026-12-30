package com.devsuperior.dscommerce.services;


import com.devsuperior.dscommerce.entities.User;
import com.devsuperior.dscommerce.services.excepitons.ForbidenException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserService userService;
    public AuthService(UserService userService) {
        this.userService = userService;
    }

    public void validadeAdm(Long id){
        User user = userService.authenticate();
        if(!user.equals("ROLE_ADMIN") &&  user.getId()!=id){
            throw new ForbidenException("Acesso negado");
        }
    }
}
