package com.bharath.registerationlogin.loginController;

import com.bharath.registerationlogin.dto.UserRegisterationDTO;
import com.bharath.registerationlogin.loginService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/registration")
public class UserController {

    @Autowired
    private UserService userService;

//    @ModelAttribute("user")
//    public UserRegisterationDTO userRegisterationDTO(){
//        return new UserRegisterationDTO();
//    }

    @GetMapping
    public String ShowRegistrationForm(Model model){
        model.addAttribute("user", new UserRegisterationDTO());
        return "registration";
    }

    @PostMapping
    public String RegistrationUserAccount(@ModelAttribute("user") UserRegisterationDTO userRegisterationDTO) {
        userService.save(userRegisterationDTO);
        return "redirect:/registration?success";
    }

}
