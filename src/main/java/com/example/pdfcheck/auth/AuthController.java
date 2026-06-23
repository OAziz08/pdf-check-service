package com.example.pdfcheck.auth;

import com.example.pdfcheck.security.JwtService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping(
"/auth"
)

@RequiredArgsConstructor

public class AuthController {

private final JwtService jwt;

@PostMapping(
"/login"
)

public LoginResponse login(

@RequestBody
LoginRequest req

){

if(
!req.username()
.equals("admin")

||

!req.password()
.equals("12345")

){

throw new RuntimeException(
"Bad credentials"
);

}

return new LoginResponse(

jwt.generate(
req.username()
)

);

}

}