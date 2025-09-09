package com.bharath.registerationlogin.loginService;

import com.bharath.registerationlogin.dto.UserRegisterationDTO;
import com.bharath.registerationlogin.loginModel.User;

public interface UserService {
    User save(UserRegisterationDTO userRegisterationDTO);

}
