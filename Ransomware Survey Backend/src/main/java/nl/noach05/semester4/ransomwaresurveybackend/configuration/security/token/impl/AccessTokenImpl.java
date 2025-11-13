package nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.impl;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.AccessToken;

import java.util.UUID;

@EqualsAndHashCode
@Getter
public class AccessTokenImpl implements AccessToken {
    private final String emailAdress;
    private final UUID userId;

    public AccessTokenImpl(String emailAdress, UUID userId) {
        this.emailAdress = emailAdress;
        this.userId = userId;
    }
}
