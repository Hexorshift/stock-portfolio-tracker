package com.example.stockportfoliotracker.controller;

import com.example.stockportfoliotracker.dto.APIResponseDTO;
import com.example.stockportfoliotracker.dto.LogInResponseDTO;
import com.example.stockportfoliotracker.dto.LogInDTO;
import com.example.stockportfoliotracker.dto.RegisterDTO;
import com.example.stockportfoliotracker.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/authentication")
class AuthenticationController {
    private final AuthenticationService authenticationService;

    AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public APIResponseDTO post(@RequestBody @Valid RegisterDTO dto) {
        return authenticationService.register(dto);
    }

    @PostMapping("/login")
    public LogInResponseDTO get(@RequestBody @Valid LogInDTO dto) {
        return authenticationService.login(dto);
    }
}
