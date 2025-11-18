package nl.noach05.semester4.ransomwaresurveybackend.service.domains;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "surveys")
public class Survey {
    @Id
    @Column(name = "id")
    public UUID id;

    @Column(name="q1")
    public Boolean q1;

    @Column(name="q2")
    public Boolean q2;

    @Column(name="q3")
    public String q3;

    @Column(name="q4")
    public String q4;
}
