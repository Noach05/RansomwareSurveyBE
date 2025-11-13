package nl.noach05.semester4.ransomwaresurveybackend.controller.converter;

import lombok.RequiredArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.CreateUserRequest;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.UpdateUserRequest;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import org.springframework.stereotype.Component;

import java.util.UUID;

@RequiredArgsConstructor
@Component
public class UserConverter {
    public User convertFromCreateUserRequest(CreateUserRequest request) {

        return User.builder()
                .userId(UUID.randomUUID())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .emailAdress(request.getEmailAddress())
                .password(request.getPassword())
                .build();
    }
    public User convertFromUpdateUserRequest(UpdateUserRequest request) {

        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(request.getPassword())
                .build();
    }
}