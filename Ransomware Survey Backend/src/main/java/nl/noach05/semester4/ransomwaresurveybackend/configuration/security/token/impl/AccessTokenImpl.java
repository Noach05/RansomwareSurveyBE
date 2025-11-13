package nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.impl;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token.AccessToken;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.UUID;

@EqualsAndHashCode
@Getter
public class AccessTokenImpl implements AccessToken {
    private final String emailAdress;
    private final UUID employeeId;

    public AccessTokenImpl(String emailAdress, UUID employeeId) {
        this.emailAdress = emailAdress;
        this.employeeId = employeeId;
    }
}
