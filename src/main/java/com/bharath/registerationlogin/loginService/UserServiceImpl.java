package com.bharath.registerationlogin.loginService;

import com.bharath.registerationlogin.dto.UserRegisterationDTO;
import com.bharath.registerationlogin.loginModel.Role;
import com.bharath.registerationlogin.loginModel.User;
import com.bharath.registerationlogin.loginRepository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User save(UserRegisterationDTO userRegisterationDTO) {
        User user = new User(
                userRegisterationDTO.getFirstName(),
                userRegisterationDTO.getLastName(),
                userRegisterationDTO.getEmail(),
                passwordEncoder.encode(userRegisterationDTO.getPassword()), // encrypting password
                Collections.singletonList(new Role("ROLE_USER"))
        );
        return userRepository.save(user);
    }
}
