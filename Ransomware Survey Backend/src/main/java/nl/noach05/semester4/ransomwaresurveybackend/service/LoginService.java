package nl.noach05.semester4.ransomwaresurveybackend.service;

import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginRequest;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginResponse;

public interface LoginService {
    LoginResponse login(LoginRequest loginRequest);
}
