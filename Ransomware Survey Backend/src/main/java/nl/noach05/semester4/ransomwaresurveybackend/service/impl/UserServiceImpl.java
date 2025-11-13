package nl.noach05.semester4.ransomwaresurveybackend.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.CreateUserResponse;
import nl.noach05.semester4.ransomwaresurveybackend.persistency.UserRepository;
import nl.noach05.semester4.ransomwaresurveybackend.service.UserService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import nl.noach05.semester4.ransomwaresurveybackend.service.exception.UserIdAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public boolean existsById(UUID id) throws IllegalArgumentException {
        if (id == null) throw new IllegalArgumentException("Id cannot be null");
        return userRepository.existsByUserId(id);
    }

    public CreateUserResponse createUser(User user) throws UserIdAlreadyExistsException, IllegalArgumentException {
        if (user == null) throw new IllegalArgumentException("Employee cannot be null");
        if(existsById(user.userId)) throw new UserIdAlreadyExistsException();

        String encodedPassword = passwordEncoder.encode(user.getPassword());

        user.setPassword(encodedPassword);

        User returnUser = userRepository.save(user);

        CreateUserResponse response = new CreateUserResponse();
        response.setUserId(returnUser.getUserId());
        response.setEmailAddress(returnUser.getEmailAdress());
        return response;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getById(UUID id) throws IllegalArgumentException {
        if (id == null) throw new IllegalArgumentException("Id cannot be null");
        return Optional.of(userRepository.getById(id));
    }

//    @Override
//    public void deleteById(UUID id) throws IllegalArgumentException {
//        if (id == null) throw new IllegalArgumentException("Id cannot be null");
//        userRepository.deleteById(id);
//    }

    @Override
    public List<User> getByLastName(String lastName)  throws IllegalArgumentException {
        if (lastName == null || lastName.isEmpty()) throw new IllegalArgumentException("Last name cannot be null");
        return userRepository.findByLastName(lastName).stream().toList();
    }

    @Override
    public void update(UUID id, User updatedUser) throws IllegalArgumentException {
        if (updatedUser == null) throw new IllegalArgumentException("Employee cannot be null");

        Optional<User> optionalEmployee = Optional.of(userRepository.getById(id));


        if (optionalEmployee.isPresent()) {
            User user = optionalEmployee.get();
            user.setFirstName(updatedUser.getFirstName());
            user.setLastName(updatedUser.getLastName());
            user.setPassword(updatedUser.getPassword());

            String encodedPassword = passwordEncoder.encode(updatedUser.getPassword());
            user.setPassword(encodedPassword);

            userRepository.save(user);
        } else {
            throw new IllegalArgumentException("Employee with id " + id + " not found");
        }
    }
}
