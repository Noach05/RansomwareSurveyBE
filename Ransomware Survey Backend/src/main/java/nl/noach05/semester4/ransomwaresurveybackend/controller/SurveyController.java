package nl.noach05.semester4.ransomwaresurveybackend.controller;

import lombok.AllArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.service.SurveyService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.Survey;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/survey")
@AllArgsConstructor
public class SurveyController {
    private final SurveyService surveyService;

    @PostMapping
    public ResponseEntity<Survey> createSurvey(@RequestBody Survey survey) {
        surveyService.saveSurvey(survey);
        return ResponseEntity.ok(survey);
    }

    @PutMapping
    public ResponseEntity<Survey> updateSurvey(@RequestBody Survey survey) {
        surveyService.updateSurvey(survey);
        return ResponseEntity.ok().build();
    }
}
