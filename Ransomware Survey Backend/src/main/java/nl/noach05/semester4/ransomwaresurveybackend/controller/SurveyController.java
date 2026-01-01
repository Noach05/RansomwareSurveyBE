package nl.noach05.semester4.ransomwaresurveybackend.controller;

import lombok.AllArgsConstructor;
import nl.noach05.semester4.ransomwaresurveybackend.service.SurveyService;
import nl.noach05.semester4.ransomwaresurveybackend.service.domains.Survey;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/survey")
@AllArgsConstructor
public class SurveyController {

    private final SurveyService surveyService;

    /**
     * Create a new survey response with an optional file upload (q4).
     * Expects multipart/form-data:
     *  - q1 (boolean)
     *  - q2 (boolean)
     *  - q3 (string)
     *  - q4 (file, optional)
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Survey> createSurvey(
            @RequestParam("q1") Boolean q1,
            @RequestParam("q2") Boolean q2,
            @RequestParam(value = "q3", required = false) String q3,
            @RequestPart(value = "q4", required = false) MultipartFile q4
    ) throws IOException {

        Survey survey = new Survey();
        survey.id = UUID.randomUUID();
        survey.q1 = q1;
        survey.q2 = q2;
        survey.q3 = q3;

        if (q4 != null && !q4.isEmpty()) {
            survey.q4Filename = q4.getOriginalFilename();
            survey.q4ContentType = q4.getContentType();
            survey.q4File = q4.getBytes();
        }

        surveyService.saveSurvey(survey);
        return ResponseEntity.ok(survey);
    }

    /**
     * Download the uploaded file (q4) for a given survey id.
     * Returns 404 if no survey or no file exists.
     */
    @GetMapping("/{id}/file")
    public ResponseEntity<byte[]> downloadFile(@PathVariable UUID id) {
        Survey survey = surveyService.getSurveyById(id);

        if (survey == null || survey.q4File == null || survey.q4File.length == 0) {
            return ResponseEntity.notFound().build();
        }

        String filename = (survey.q4Filename != null && !survey.q4Filename.isBlank())
                ? survey.q4Filename
                : "upload.bin";

        String contentType = (survey.q4ContentType != null && !survey.q4ContentType.isBlank())
                ? survey.q4ContentType
                : MediaType.APPLICATION_OCTET_STREAM_VALUE;

        // Prevent header injection via filename
        filename = filename.replace("\"", "");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .header("X-Content-Type-Options", "nosniff")
                .contentType(MediaType.parseMediaType(contentType))
                .body(survey.q4File);
    }

    /**
     * Keep your update endpoint (JSON) if you still use it elsewhere.
     * Note: this does NOT handle updating the file; it's only for q1/q2/q3 etc. as JSON.
     */
    @PutMapping
    public ResponseEntity<Survey> updateSurvey(@RequestBody Survey survey) {
        surveyService.updateSurvey(survey);
        return ResponseEntity.ok().build();
    }
}
