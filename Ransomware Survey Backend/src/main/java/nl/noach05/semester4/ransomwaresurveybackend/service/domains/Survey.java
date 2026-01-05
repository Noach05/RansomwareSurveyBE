package nl.noach05.semester4.ransomwaresurveybackend.service.domains;

import jakarta.persistence.*;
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

    @Column(name = "q1")
    public Boolean q1;

    @Column(name = "q2")
    public Boolean q2;

    @Column(name = "q3")
    public String q3;

    // File upload (question 4)
    @Column(name = "q4_filename")
    public String q4Filename;

    @Column(name = "q4_content_type")
    public String q4ContentType;

    @Lob
    @Column(name = "q4_file")
    public byte[] q4File;
}
