package nl.noach05.semester4.ransomwaresurveybackend.persistency;

import nl.noach05.semester4.ransomwaresurveybackend.service.domains.Survey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SurveyRepository extends JpaRepository<Survey, UUID> {
}
