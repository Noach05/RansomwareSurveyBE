package nl.noach05.semester4.ransomwaresurveybackend.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.persistency.SurveyRepository;
import nl.noach05.semester4.ransomwaresurveybackend.service.SurveyService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.Survey;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class SurveyServiceImpl implements SurveyService {

    private final SurveyRepository surveyRepository;

    @Override
    public void saveSurvey(Survey survey) {
        if (survey.id == null) {
            survey.id = UUID.randomUUID();
        }
        surveyRepository.save(survey);
    }

    @Override
    public void updateSurvey(Survey survey) {
        surveyRepository.save(survey);
    }

    @Override
    public Survey getSurveyById(UUID id) {
        return surveyRepository.findById(id).orElse(null);
    }
}
