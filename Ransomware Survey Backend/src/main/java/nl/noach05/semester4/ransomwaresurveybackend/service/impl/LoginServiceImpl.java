package nl.noach05.semester4.ransomwaresurveybackend.service.impl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.AccessTokenEncoder;
import nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.impl.AccessTokenImpl;
import nl.noach05.semester4.ransomwaresurveybackend.persistency.UserRepository;
import nl.noach05.semester4.ransomwaresurveybackend.service.LoginService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginRequest;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.LoginResponse;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenEncoder accessTokenEncoder;
    public LoginResponse login(LoginRequest loginRequest) {
        Optional<User> repositoryUser = userRepository.findByEmailAddress(loginRequest.getUsername());
        if (repositoryUser.isEmpty()) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        User tokenUser = repositoryUser.get();
        if (!matchesPassword(loginRequest.getPassword(), tokenUser.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String accessToken = generateAccessToken(tokenUser);
        return LoginResponse.builder().accessToken(accessToken).build();
    }

    private boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    private String generateAccessToken(User user) {
        return accessTokenEncoder.encode(
                new AccessTokenImpl(user.getEmailAdress(), user.getUserId()));
    }
}
