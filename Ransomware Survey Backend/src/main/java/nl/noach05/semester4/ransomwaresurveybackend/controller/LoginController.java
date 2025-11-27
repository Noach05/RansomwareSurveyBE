package nl.noach05.semester4.ransomwaresurveybackend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.service.LoginService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginRequest;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService login;
    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
    return ResponseEntity.status(HttpStatus.CREATED).body(login.login(loginRequest));
    }
}
