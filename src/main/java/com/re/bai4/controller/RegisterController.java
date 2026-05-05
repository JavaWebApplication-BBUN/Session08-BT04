package com.re.bai4.controller;

import com.re.bai4.dto.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @GetMapping
    public String showRegisterForm(Model model){
        model.addAttribute("registerDto", new RegisterDto());

        return "register";
    }

    @PostMapping
    public String processRegister(
            @Valid @ModelAttribute("registerDto") RegisterDto registerDto,
            BindingResult bindingResult,
            Model model
    ){
        if(bindingResult.hasErrors()){
            return "register";
        }

        model.addAttribute("successMsg", "Đăng ký thành công");
        model.addAttribute("registerDto", new RegisterDto());
        return "register";
    }
}
