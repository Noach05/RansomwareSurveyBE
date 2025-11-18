package nl.noach05.semester4.ransomwaresurveybackend.controller.dto.survey;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SurveyRequest {
    public UUID id;

    public Boolean q1;

    public Boolean q2;

    public String q3;

    public String q4;
}
