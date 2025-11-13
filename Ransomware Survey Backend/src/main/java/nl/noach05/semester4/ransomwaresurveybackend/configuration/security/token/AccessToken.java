package nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token;

import java.util.Set;
import java.util.UUID;

public interface AccessToken {
    String getEmailAdress();

    UUID getEmployeeId();
}
