package nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token;

public interface AccessTokenDecoder {
    AccessToken decode(String accessTokenEncoded);
}
