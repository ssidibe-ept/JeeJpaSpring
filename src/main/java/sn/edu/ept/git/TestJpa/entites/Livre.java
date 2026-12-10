package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor//pour le builder
@Builder
@Entity
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Version
    private Integer version;

    private String isbn;

    private String doi;

    private String codeQr;

    private String titre;

    private LocalDate datePublication;

    private LocalDateTime dateAcquisition;

    private LocalDateTime dateModification;

    @PrePersist
    @PreUpdate
    public void onCreate(){
        System.out.println("enregistrement de "+titre);
        dateModification=LocalDateTime.now();
        if(dateAcquisition==null){
            dateAcquisition=dateModification;
        }
    }


}
