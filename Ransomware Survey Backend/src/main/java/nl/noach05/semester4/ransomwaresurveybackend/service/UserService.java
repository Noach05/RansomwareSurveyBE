package nl.noach05.semester4.ransomwaresurveybackend.service;

import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.CreateUserResponse;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import nl.noach05.semester4.ransomwaresurveybackend.service.exception.UserIdAlreadyExistsException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    boolean existsById(UUID id) throws IllegalArgumentException;
    List<User> getAll();
    Optional<User> getById(UUID id) throws IllegalArgumentException;
    CreateUserResponse createUser(User user) throws UserIdAlreadyExistsException, IllegalArgumentException;
    List<User> getByLastName(String lastName) throws IllegalArgumentException;
    void update(UUID id, User user) throws IllegalArgumentException;

}
