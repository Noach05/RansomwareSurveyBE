package nl.noach05.semester4.ransomwaresurveybackend.controller.dto.user;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class CreateUserResponse {
    private UUID userId;
    private String emailAddress;
}
