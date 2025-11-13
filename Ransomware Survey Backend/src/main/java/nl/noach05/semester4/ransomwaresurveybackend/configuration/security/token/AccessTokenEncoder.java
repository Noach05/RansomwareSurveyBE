package nl.noach05.semester4.ransomwaresurveybackend.configuration.security.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}
