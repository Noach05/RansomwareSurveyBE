package nl.noach05.semester4.ransomwaresurveybackend.persistency;

import nl.noach05.semester4.ransomwaresurveybackend.service.domains.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByUserId(UUID id);
    Optional<User> findByEmailAddress(String email);
    List<User> findByLastName(String lastName);
}
