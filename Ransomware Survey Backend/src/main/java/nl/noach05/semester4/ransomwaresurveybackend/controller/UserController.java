package nl.noach05.semester4.ransomwaresurveybackend.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.controller.converter.UserConverter;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.CreateUserRequest;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.CreateUserResponse;
import nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user.UpdateUserRequest;
import nl.noach05.semester4.ransomwaresurveybackend.service.UserService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import nl.noach05.semester4.ransomwaresurveybackend.service.exception.UserIdAlreadyExistsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserConverter userConverter;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping(value = "/byLastName")
    public ResponseEntity<List<User>> getByLastName(String lastName) {
        return ResponseEntity.ok(userService.getByLastName(lastName));
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(UUID id) {
        return ResponseEntity.ok(userService.getById(id).orElse(null));
    }
    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody @Valid CreateUserRequest request) {
        User user = userConverter.convertFromCreateUserRequest(request);
        try {
            return ResponseEntity.ok(userService.createUser(user));
        } catch (UserIdAlreadyExistsException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @PutMapping
    public ResponseEntity updateUser(@RequestBody @Valid UpdateUserRequest request, @PathVariable("id") UUID id) {
        User user = userConverter.convertFromUpdateUserRequest(request);
        user.userId = id;
        try {
            userService.update(id, user);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
