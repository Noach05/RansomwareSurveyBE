package nl.noach05.semester4.ransomwaresurveybackend.service;

import nl.noach05.semester4.ransomwaresurveybackend.service.domains.Survey;

public interface SurveyService {
    void saveSurvey(Survey survey);
    void updateSurvey(Survey survey);
    Survey getSurveyById(java.util.UUID id);
}
