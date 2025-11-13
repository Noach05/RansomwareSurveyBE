package nl.noach05.semester4.ransomwaresurveybackend.service.domains;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "userId")
    public UUID userId;

    @NotBlank
    @Length(min = 2, max = 50)
    @Column(name = "firstName")
    public String firstName;

    @NotBlank
    @Length(min = 2, max = 50)
    @Column(name = "lastName")
    public String lastName;

    @NotBlank
    @Column(name = "emailAdress")
    @Length(min = 5, max = 80)
    public String emailAdress;

    @Column(name = "password")
    @Length(max = 100)
    public String password;
}
